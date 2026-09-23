#!
# -*- coding: utf-8 -*-

"""
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-25 https://prrvchr.github.io                                  ║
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

from ...unotool.helper import getConfiguration

from ...configuration import g_identifier


class TabModel():
    def __init__(self, ctx, restart):
        self._key1 = 'JavaSystemLogger'
        self._key2 = 'AddDriverToClassPath'
        self._config = getConfiguration(ctx, g_identifier, True)
        self._initData()
        restart.register('javalogger', self._javalogger > 0)
        restart.register('classpath', self._classpath)
        self._restart = restart

# TabModel getter methods
    def getConfig(self):
        return self._config

    def getConfigData(self):
        return self._config, self.getJavaLogger()

    def getInitData(self, state):
        self._initData()
        return self.getRefreshData(state)

    def getRefreshData(self, state):
        return self._javalogger, self._classpath, state

    def getJavaLogger(self):
        return self._config.getByName(self._key1)

    def saveSetting(self):
        if self._javalogger != self.getJavaLogger():
            self._config.replaceByName(self._key1, self._javalogger)
        if self._classpath != self._getClassPath():
            self._config.replaceByName(self._key2, self._classpath)
        if self._config.hasPendingChanges():
            self._config.commitChanges()
            return True
        return False

# TabModel setter methods
    def setJavaLogger(self, mode):
        self._javalogger = mode
        self._restart.update('javalogger', mode > 0)

    def setClassPath(self, enabled):
        self._classpath = enabled
        self._restart.update('classpath', enabled)

# TabModel private methods
    def _initData(self):
        self._javalogger = self.getJavaLogger()
        self._classpath = self._getClassPath()

    def _getClassPath(self):
        return self._config.getByName(self._key2)
