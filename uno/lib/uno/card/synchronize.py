#!
# -*- coding: utf-8 -*-

"""
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-25 https://github.io                                  ║
║                                                                                    ║
║   Permission is hereby granted, free of charge, to any person obtaining            ║
║   a copy of this software and associated documentation files (the "Software"),     ║
║   to deal in the Software without restriction, including without limitation        ║
║   the rights to use, copy, modify, merge, publish, distribute, sublicense,         ║
║   and/or sell copies of the Software, and to permit persons to whom the Software   ║
║   is furnished to do so, subject to the following conditions:                      ║
║                                                                                    ║
║   The above copyright notice and this permission notice shall be included in       ║
║   all copies or substantial portions of the Software.                              ║
║                                                                                    ║
║   THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,                  ║
║   EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES                  ║
║   OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.        ║
║   IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY             ║
║   CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT,             ║
║   TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE       ║
║   OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.                                    ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
"""

from com.sun.star.uno import Exception as UnoException

from .database import DataBase

from .provider import Provider

from .runner.task import Task

from .unotool.resource import Resource

from .lib.users import Users

from time import sleep


class Synchronize(Task):
    def __init__(self, ctx, callback):
        super().__init__(ctx, 'Synchronize', callback)
        self._users = Users()
        self._snapshot = []
        self._database = None
        self._provider = None
        self.total = 3
        self._card = {'users': 0, 'pages': 0, 'count': 0}
        self._group = {'users': 0, 'pages': 0, 'count': 0}
        self._resources = {1: Resource(10101),
                           2: Resource(10102),
                           4: Resource(10204),
                           5: Resource(10103),
                           6: Resource(10206)}
        self.steps = self._getSteps(ctx)

    def _getSteps(self, ctx):
        size = len(self._users)
        yield self._getStepGetStepCount(ctx, size)
        yield from self._getSubSteps()
        yield self.getStepFinalize()

    def stepGetStepCount(self, ctx):
        if self._database is None:
            self._database = DataBase(ctx)
        if self._provider is None:
            self._provider = Provider(ctx, self._database)
        self._snapshot = [(user, user.hasSession(), user.isOffLine(), list(user.getBooks())) for user in self._users.getUsers()]
        self.total += sum(1 for _ in self._getSubSteps()) - 1

    def stepFinalize(self):
        if self._database:
            self._database.dispose()
        self._database = None
        self._snapshot.clear()

    def _getStepGetStepCount(self, ctx, size):
        return 10201, (size, ), self.stepGetStepCount, ctx

    def getStepFinalize(self):
        return 10204, (), self.stepFinalize

    def _getSubSteps(self):
        if not self._hasConnectedUser():
            yield 10203, (), self._noop
        else:
            # --- PHASE 1 ---
            yield 10301, (), self._noop
            for user, _, is_offline, books in self._snapshot:
                if is_offline:
                    yield 10302, (user.Name,), self._noop
                    continue

                if not books:
                    yield 10303, (user.Name,), self._startUserCard
                else:
                    for i, book in enumerate(books):
                        inc_user = (i == 0)
                        if book.isNew():
                            yield 10303, (user.Name, ), self._execFirstPull, user, book, inc_user
                        else:
                            yield 10303, (user.Name, ), self._execPull, user, book, inc_user

                yield 10304, (user.Name, ), self._noop

            yield 10301, (), self._execParseCard
            yield 10307, (self._card['users'], self._card['pages'], self._card['count']), self._noop

            # --- PHASE 2 ---
            if self._provider.supportGroup():
                yield 10401, (), self._noop
                for user, _, is_offline, books in self._snapshot:
                    if is_offline:
                        yield 10402, (user.Name, ), self._noop
                        continue

                    if not books:
                        yield 10403, (user.Name, ), self._startUserGroup
                    else:
                        for i, book in enumerate(books):
                            inc_user = (i == 0)
                            yield 10403, (user.Name, ), self._execSyncGroup, user, book, inc_user
                            yield 10404, (user.Name, ), self._execDbSyncGroup, user

                yield 10407, (self._group['users'], self._group['pages'], self._group['count']), self._noop

    def _hasConnectedUser(self):
        return any(session for _, session, _, _ in self._snapshot)

    def _noop(self):
        sleep(0.05)

    def _startUserCard(self):
        self._card['users'] += 1

    def _startUserGroup(self):
        self._group['users'] += 1

    def _execFirstPull(self, user, book, inc_user):
        if user.isDisposed():
            return
        if inc_user:
            self._card['users'] += 1
        p, c, args = self._provider.firstPullCard(
            self._database, user, book, self._card['pages'], self._card['count']
        )
        if args:
            raise UnoException(f'Erreur FirstPull : {args}')
        self._card['pages'] = p
        self._card['count'] = c
        book.resetNew()

    def _execPull(self, user, book, inc_user):
        if user.isDisposed():
            return
        if inc_user:
            self._card['users'] += 1
        p, c, args = self._provider.pullCard(
            self._database, user, book, self._card['pages'], self._card['count']
        )
        if args:
            raise UnoException(f'Erreur Pull : {args}')
        self._card['pages'] = p
        self._card['count'] = c
        book.resetNew()

    def _execParseCard(self):
        if self._card['count'] > 0:
            self._provider.parseCard(self._database)

    def _execSyncGroup(self, user, book, inc_user):
        if user.isDisposed():
            return
        if inc_user:
            self._group['users'] += 1
        p, c, args = self._provider.syncGroups(
            self._database, user, book, self._group['pages'], self._group['count']
        )
        if args:
            raise UnoException(f'Erreur SyncGroup : {args}')
        self._group['pages'] = p
        self._group['count'] = c

    def _execDbSyncGroup(self, user):
        if user.isDisposed():
            return
        self._database.syncGroups(user)
