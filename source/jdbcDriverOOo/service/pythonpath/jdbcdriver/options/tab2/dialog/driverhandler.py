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

    # XDialogEventHandler
    def callHandlerMethod(self, _dialog, event, method):
        try:
            handled = False
            if method == 'SetSubProtocol':
                self._manager.setSubProtocol(event.Source.getText())
                handled = True
            elif method == 'SetDriverName':
                self._manager.setDriverName(event.Source.getText())
                handled = True
            elif method == 'SetJavaClass':
                self._manager.setJavaClass(event.Source.getText())
                handled = True
            elif method == 'SetArchive':
                self._manager.setArchive()
                handled = True
            return handled
        except Exception:
            msg = "WindowHandler.callHandlerMethod() Error: %s" % traceback.format_exc()
            print(msg)

    def getSupportedMethodNames(self):
        return ('SetSubProtocol',
                'SetDriverName',
                'SetJavaClass',
                'SetArchive')
