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
            if method == 'JavaLogger':
                self._manager.setJavaLogger(event.Source.State)
                handled = True
            if method == 'AllJavaLogger':
                self._manager.setAllJavaLogger(event.Source.State)
                handled = True
            elif method == 'ClassPath':
                self._manager.setClassPath(bool(event.Source.State))
                handled = True
            return handled
        except Exception:
            print("TabHandler.callHandlerMethod() ERROR: %s" % traceback.format_exc())

    def getSupportedMethodNames(self):
        return ('JavaLogger',
                'AllJavaLogger',
                'ClassPath')
