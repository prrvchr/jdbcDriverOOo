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


class DialogHandler(unohelper.Base,
                    XDialogEventHandler):
    def __init__(self, manager):
        self._manager = manager

    # com.sun.star.awt.XDialogEventHandler
    def callHandlerMethod(self, _dialog, event, method):
        try:
            handled = False
            if method == 'SetGrantee':
                if self._manager.isHandlerEnabled():
                    self._manager.setGrantee(event.Source.getSelectedItem())
                handled = True
            elif method == 'NewGroup':
                self._manager.createGroup()
                handled = True
            elif method == 'SetUsers':
                self._manager.setUsers()
                handled = True
            elif method == 'SetRoles':
                self._manager.setRoles()
                handled = True
            elif method == 'DropGroup':
                self._manager.dropGroup()
                handled = True
            elif method == 'SetPrivileges':
                self._manager.setPrivileges()
                handled = True
            return handled
        except Exception:
            print("DialogHandler.callHandlerMethod() ERROR: %s" % traceback.format_exc())

    def getSupportedMethodNames(self):
        return ('SetGrantee',
                'NewGroup',
                'SetUsers',
                'SetRoles',
                'DropGroup',
                'SetPrivileges')
