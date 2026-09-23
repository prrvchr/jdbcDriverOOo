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

from com.sun.star.awt import XContainerWindowEventHandler

import traceback


class TabHandler(unohelper.Base,
                 XContainerWindowEventHandler):
    def __init__(self, manager):
        self._manager = manager

    # XContainerWindowEventHandler
    def callHandlerMethod(self, _window, event, method):
        try:
            handled = False
            if method == 'SetDriver':
                self._manager.setDriver(event.Source.getSelectedItem())
                handled = True
            elif method == 'EditDriver':
                self._manager.editDriver()
                handled = True
            elif method == 'AddDriver':
                self._manager.addDriver()
                handled = True
            elif method == 'RemoveDriver':
                self._manager.removeDriver()
                handled = True
            elif method == 'Confirm':
                self._manager.confirmDriver()
                handled = True
            elif method == 'Cancel':
                self._manager.cancelDriver()
                handled = True
            elif method == 'UpdateDriverName':
                self._manager.updateDriverName(event.Source.Text)
                handled = True
            elif method == 'UpdateArchive':
                self._manager.updateArchive()
                handled = True
            elif method == 'ViewArchive':
                self._manager.viewArchive()
                handled = True
            elif method == 'SetGroup':
                self._manager.setGroup(event.Source.getSelectedItem())
                handled = True
            return handled
        except Exception:
            msg = "TabHandler.callHandlerMethod() Error: %s" % traceback.format_exc()
            print(msg)

    def getSupportedMethodNames(self):
        return ('SetDriver',
                'EditDriver'
                'AddDriver',
                'RemoveDriver',
                'Confirm',
                'Cancel',
                'UpdateDriverName',
                'UpdateArchive',
                'ViewArchive',
                'SetGroup')
