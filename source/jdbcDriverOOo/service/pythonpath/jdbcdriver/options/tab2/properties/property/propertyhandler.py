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
            if method == 'SetType':
                self._manager.setType(event.Source.getSelectedItemPos())
                handled = True
            elif method == 'SetStringValue':
                self._manager.setPropertyValue(event.Source.Text)
                handled = True
            elif method == 'SetBooleanValue':
                self._manager.setPropertyValue(bool(event.Source.State))
                handled = True
            elif method == 'SetIntValue':
                self._manager.setPropertyValue(int(event.Source.Value))
                handled = True
            elif method == 'EditValue':
                self._manager.editValue()
                handled = True
            elif method == 'AddValue':
                self._manager.addValue()
                handled = True
            elif method == 'RemoveValue':
                self._manager.removeValue()
                handled = True
            elif method == 'Confirm':
                self._manager.confirmValue()
                handled = True
            elif method == 'Cancel':
                self._manager.cancelValue()
                handled = True
            return handled
        except Exception:
            msg = "TabHandler.callHandlerMethod() Error: %s" % traceback.format_exc()
            print(msg)

    def getSupportedMethodNames(self):
        return ('SetType',
                'SetBooleanValue',
                'SetIntValue',
                'SetStringValue',
                'EditValue',
                'AddValue',
                'RemoveValue',
                'Confirm',
                'Cancel')
