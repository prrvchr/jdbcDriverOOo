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


class WindowHandler(unohelper.Base,
                    XContainerWindowEventHandler):
    def __init__(self, manager):
        self._manager = manager

    # XContainerWindowEventHandler
    def callHandlerMethod(self, _window, event, method):
        try:
            handled = False
            if method == 'SetProperty':
                self._manager.setProperty(event.Source.getSelectedItem())
                handled = True
            elif method == 'EditProperty':
                self._manager.editProperty()
                handled = True
            elif method == 'AddProperty':
                self._manager.addProperty()
                handled = True
            elif method == 'RemoveProperty':
                self._manager.removeProperty()
                handled = True
            elif method == 'SetPropertyName':
                self._manager.setPropertyName(event.Source.getText())
                handled = True
            elif method == 'Confirm':
                self._manager.confirmProperty()
                handled = True
            elif method == 'Cancel':
                self._manager.cancelProperty()
                handled = True
            return handled
        except Exception:
            msg = "WindowHandler.callHandlerMethod() Error: %s" % traceback.format_exc()
            print(msg)

    def getSupportedMethodNames(self):
        return ('SetProperty',
                'EditProperty',
                'AddProperty',
                'RemoveProperty',
                'SetPropertyName',
                'Confirm',
                'Cancel')
