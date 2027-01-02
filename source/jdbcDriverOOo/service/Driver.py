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

from jdbcdriver.unotool.helper import getConfiguration

from jdbcdriver.logger.helper import getLogger

from jdbcdriver.configuration import g_basename
from jdbcdriver.configuration import g_defaultlog
from jdbcdriver.configuration import g_identifier
from jdbcdriver.configuration import g_services

from threading import Lock

# pythonloader looks for a static g_ImplementationHelper variable
g_ImplementationHelper = unohelper.ImplementationHelper()
g_ImplementationName = 'io.github.prrvchr.jdbcDriverOOo.Driver'
g_ServiceNames = ('io.github.prrvchr.jdbcDriverOOo.Driver',
                  'com.sun.star.sdbc.Driver')


class Driver():
    def __new__(cls, ctx):
        if cls._instance is None:
            with cls._lock:
                if cls._instance is None:
                    logger = getLogger(ctx, g_defaultlog, g_basename)
                    level = getConfiguration(ctx, g_identifier).getByName('ApiLevel')
                    service = g_services[level]
                    instance = SdbcDriver if level == 0 else SdbcxDriver
                    cls._instance = instance(ctx, logger, service, g_ImplementationName)
        return cls._instance

    _instance = None
    _lock = Lock()


g_ImplementationHelper.addImplementation(Driver,                          # UNO object class
                                         g_ImplementationName,            # Implementation name
                                         g_ServiceNames)                  # List of implemented services
