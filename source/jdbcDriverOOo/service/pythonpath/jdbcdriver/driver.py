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

from com.sun.star.logging.LogLevel import INFO
from com.sun.star.logging.LogLevel import SEVERE

from com.sun.star.lang import XServiceInfo

from com.sun.star.sdbc import SQLException

from com.sun.star.sdbc import XDriver

from .helper import getSetupState

from .unotool.helper import createService

from .config.configuration import State

from .configuration import g_url
from .configuration import g_version


class Driver(unohelper.Base,
             XServiceInfo,
             XDriver):
    def __init__(self, ctx, logger, service, implementation, services):
        self._ctx = ctx
        self._cls = 'Driver'
        self._services = services
        self._implementation = implementation
        state = getSetupState(ctx)
        if state.valid:
            self._driver = createService(ctx, service)
            logger.logr(INFO, 10101, implementation, service)
        else:
            self._driver = None
            State.restart = True
            logger.logr(SEVERE, 10102, state.getMessage(ctx))
        self._logger = logger
        self._version = [int(x) for x in g_version.split('.')] + [0, 0]

    # XDriver
    def connect(self, url, infos):
        return self._getDriver(10201).connect(url, infos)

    def acceptsURL(self, url):
        return url.startswith(g_url)

    def getPropertyInfo(self, url, infos):
        if not self.acceptsURL(url) or self._driver is None:
            if self._driver is None:
                state = getSetupState(self._ctx)
                self._logger.logr(SEVERE, 10301, state.getMessage(self._ctx))
            return ()
        return self._getDriver(10301).getPropertyInfo(url, infos)

    def getMajorVersion(self):
        return self._version[0]

    def getMinorVersion(self):
        return self._version[1]

    # XServiceInfo
    def supportsService(self, service):
        return service in self._services

    def getImplementationName(self):
        return self._implementation

    def getSupportedServiceNames(self):
        return self._services

# Private getter methods
    def _getDriver(self, code):
        if self._driver is None:
            state = getSetupState(self._ctx)
            msg = state.getMessage(self._ctx)
            self._logger.logr(SEVERE, code, msg)
            raise SQLException(msg, self, '08001', state.code, None)
        return self._driver
