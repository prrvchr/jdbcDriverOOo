#!
# -*- coding: utf-8 -*-

"""
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-27 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   This Source Code Form is subject to the terms of the Mozilla Public              ║
║   License, v. 2.0. If a copy of the MPL was not distributed with this              ║
║   file, You can obtain one at https://mozilla.org/MPL/2.0/.                        ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
"""

import unohelper

from com.sun.star.awt import XDialogEventHandler

import traceback


class NewUserHandler(unohelper.Base,
                     XDialogEventHandler):
    def __init__(self, manager):
        self._manager = manager

    # com.sun.star.awt.XDialogEventHandler
    def callHandlerMethod(self, _dialog, event, method):
        try:
            handled = False
            if method == 'SetName':
                self._manager.setUserName(event.Source.Text)
                handled = True
            elif method == 'SetPassword':
                self._manager.setUserPassword(event.Source.Text)
                handled = True
            elif method == 'SetConfirmation':
                self._manager.setUserPasswordConfirmation(event.Source.Text)
                handled = True
            return handled
        except Exception:
            print("NewUserHandler.callHandlerMethod() ERROR: %s" % traceback.format_exc())

    def getSupportedMethodNames(self):
        return ('SetName',
                'SetPassword',
                'SetConfirmation')


class PasswordHandler(unohelper.Base,
                      XDialogEventHandler):
    def __init__(self, manager):
        self._manager = manager

    # com.sun.star.awt.XDialogEventHandler
    def callHandlerMethod(self, _dialog, event, method):
        try:
            handled = False
            if method == 'SetPassword':
                self._manager.setPassword(event.Source.Text)
                handled = True
            elif method == 'SetConfirmation':
                self._manager.setPasswordConfirmation(event.Source.Text)
                handled = True
            return handled
        except Exception:
            print("PasswordHandler.callHandlerMethod() ERROR: %s" % traceback.format_exc())

    def getSupportedMethodNames(self):
        return ('SetPassword',
                'SetConfirmation')


class UsersHandler(unohelper.Base,
                   XDialogEventHandler):
    def __init__(self, manager):
        self._manager = manager

    # com.sun.star.awt.XDialogEventHandler
    def callHandlerMethod(self, _dialog, event, method):
        try:
            handled = False
            if method == 'ToogleRemove':
                enabled = event.Source.getSelectedItemPos() != -1
                self._manager.toogleRemove(enabled)
                handled = True
            elif method == 'RemoveMember':
                self._manager.removeUser()
                handled = True
            elif method == 'ToogleAdd':
                enabled = event.Source.getSelectedItemPos() != -1
                self._manager.toogleAdd(enabled)
                handled = True
            elif method == 'AddMember':
                self._manager.addUser()
                handled = True
            return handled
        except Exception:
            print("UsersHandler.callHandlerMethod() ERROR: %s" % traceback.format_exc())

    def getSupportedMethodNames(self):
        return ('ToogleRemove',
                'RemoveMember',
                'ToogleAdd',
                'AddMember')


class NewGroupHandler(unohelper.Base,
                      XDialogEventHandler):
    def __init__(self, manager):
        self._manager = manager

    # com.sun.star.awt.XDialogEventHandler
    def callHandlerMethod(self, _dialog, event, method):
        try:
            handled = False
            if method == 'SetName':
                self._manager.setGroupName(event.Source.Text)
                handled = True
            return handled
        except Exception:
            print("NewGroupHandler.callHandlerMethod() ERROR: %s" % traceback.format_exc())

    def getSupportedMethodNames(self):
        return ('SetName', )


class GroupsHandler(unohelper.Base,
                    XDialogEventHandler):
    def __init__(self, manager):
        self._manager = manager

    # com.sun.star.awt.XDialogEventHandler
    def callHandlerMethod(self, _dialog, event, method):
        try:
            handled = False
            if method == 'ToogleRemove':
                enabled = event.Source.getSelectedItemPos() != -1
                self._manager.toogleRemove(enabled)
                handled = True
            elif method == 'RemoveMember':
                self._manager.removeGroup()
                handled = True
            elif method == 'ToogleAdd':
                enabled = event.Source.getSelectedItemPos() != -1
                self._manager.toogleAdd(enabled)
                handled = True
            elif method == 'AddMember':
                self._manager.addGroup()
                handled = True
            return handled
        except Exception:
            print("GroupsHandler.callHandlerMethod() ERROR: %s" % traceback.format_exc())

    def getSupportedMethodNames(self):
        return ('ToogleRemove',
                'RemoveMember',
                'ToogleAdd',
                'AddMember')
