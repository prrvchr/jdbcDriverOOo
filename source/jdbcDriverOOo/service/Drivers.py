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

from jdbcdriver.sdbc.driver import Driver as SdbcDriver
from jdbcdriver.sdbcx.driver import Driver as SdbcxDriver

from jdbcdriver.logger.helper import getLogger

from jdbcdriver.configuration import g_services

# pythonloader looks for a static g_ImplementationHelper variable
g_ImplementationHelper = unohelper.ImplementationHelper()
g_ImplementationName = 'io.github.prrvchr.jdbcDriverOOo.Drivers'
g_ServiceNames = ('io.github.prrvchr.jdbcDriverOOo.Drivers', )


class Drivers():
    def __new__(cls, ctx, level=2, logger=None):
        log = getLogger(ctx, logger=logger)
        instance = SdbcDriver if level == 0 else SdbcxDriver
        return instance(ctx, log, g_services[level], g_ImplementationName)


g_ImplementationHelper.addImplementation(Drivers,                         # UNO object class
                                         g_ImplementationName,            # Implementation name
                                         g_ServiceNames)                  # List of implemented services
