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

from com.sun.star.sdbcx import XDataDefinitionSupplier
from com.sun.star.sdbcx import XCreateCatalog
from com.sun.star.sdbcx import XDropCatalog

from ..driver import Driver as DriverBase


class Driver(DriverBase,
             XDataDefinitionSupplier,
             XCreateCatalog,
             XDropCatalog):

    def __init__(self, ctx, logger, service, implementation):
        services = ('com.sun.star.sdbc.Driver', 'com.sun.star.sdbcx.Driver')
        super().__init__(ctx, logger, service, implementation, services)

    # XDataDefinitionSupplier
    def getDataDefinitionByConnection(self, connection):
        data = None
        if connection.supportsService("com.sun.star.sdbcx.DatabaseDefinition"):
            data = connection
        return data

    def getDataDefinitionByURL(self, url, infos):
        data = None
        if self.acceptsURL(url):
            data = self.getDataDefinitionByConnection(self.connect(url, infos))
        return data

    # XCreateCatalog
    def createCatalog(self, _info):
        pass

    # XDropCatalog
    def dropCatalog(self, name, _info):
        pass
