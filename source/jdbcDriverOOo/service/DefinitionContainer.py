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

from com.sun.star.lang import XComponent
from com.sun.star.lang import XServiceInfo
from com.sun.star.lang import XInitialization

from jdbcdriver.unotool.helper import createService

# pythonloader looks for a static g_ImplementationHelper variable
g_ImplementationHelper = unohelper.ImplementationHelper()
g_ImplementationName1 = 'io.github.prrvchr.jdbcDriverOOo.DefinitionContainer'
g_ServiceNames1 = ('com.sun.star.sdb.DefinitionContainer', )


class DefinitionContainer(unohelper.Base,
                          XComponent,
                          XInitialization,
                          XServiceInfo):

    def __init__(self, ctx, *args):
        print("DefinitionContainer.__init__() 1")
        self._ctx = ctx
        self._listeners = []
        if args:
            print("DefinitionContainer.__init__() 2")
            if not DefinitionContainer._init:
                DefinitionContainer._init = True
                print("DefinitionContainer.__init__() 3 *************************************")
                # self.initialize(args)

    _init = False

# XComponent
    def dispose(self):
        pass

    def addEventListener(self, listener):
        self._listeners.append(listener)

    def removeEventListener(self, listener):
        if listener in self._listeners:
            self._listeners.remove(listener)

# XServiceInfo
    def supportsService(self, service):
        return g_ImplementationHelper.supportsService(g_ServiceNames1, service)

    def getImplementationName(self):
        return g_ServiceNames1

    def getSupportedServiceNames(self):
        return g_ImplementationHelper.getSupportedServiceNames(g_ServiceNames1)

# XInitialization
    def initialize(self, arguments):
        print("DefinitionContainer.initialize() 1")
        mri = createService(self._ctx, 'mytools.Mri')
        for argument in arguments:
            if argument.Name == 'DatabaseDocument':
                print("DefinitionContainer.initialize() 2")
                database = argument.Value
                mri.inspect(database)
            elif argument.Name == 'DataSource':
                print("DefinitionContainer.initialize() 3 ********************************************************")
                datasource = argument.Value
                mri.inspect(datasource)


g_ImplementationHelper.addImplementation(DefinitionContainer,             # UNO object class
                                         g_ImplementationName1,           # Implementation name
                                         g_ServiceNames1)                 # List of implemented services
