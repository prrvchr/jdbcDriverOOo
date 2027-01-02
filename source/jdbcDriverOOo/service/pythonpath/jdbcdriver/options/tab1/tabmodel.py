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

from ...unotool.helper import getConfiguration

from ...configuration import g_identifier


class TabModel():
    def __init__(self, ctx, restart):
        self._key1 = 'JavaSystemLogger'
        self._key2 = 'AddDriverToClassPath'
        self._config = getConfiguration(ctx, g_identifier, True)
        self._initData()
        restart.register('javalogger', self._javalogger > 0)
        restart.register('classpath', self._classpath)
        self._restart = restart

# TabModel getter methods
    def getConfig(self):
        return self._config

    def getConfigData(self):
        return self._config, self.getJavaLogger()

    def getInitData(self, state):
        self._initData()
        return self.getRefreshData(state)

    def getRefreshData(self, state):
        return self._javalogger, self._classpath, state

    def getJavaLogger(self):
        return self._config.getByName(self._key1)

    def saveSetting(self):
        if self._javalogger != self.getJavaLogger():
            self._config.replaceByName(self._key1, self._javalogger)
        if self._classpath != self._getClassPath():
            self._config.replaceByName(self._key2, self._classpath)
        if self._config.hasPendingChanges():
            self._config.commitChanges()
            return True
        return False

# TabModel setter methods
    def setJavaLogger(self, mode):
        self._javalogger = mode
        self._restart.update('javalogger', mode > 0)

    def setClassPath(self, enabled):
        self._classpath = enabled
        self._restart.update('classpath', enabled)

# TabModel private methods
    def _initData(self):
        self._javalogger = self.getJavaLogger()
        self._classpath = self._getClassPath()

    def _getClassPath(self):
        return self._config.getByName(self._key2)
