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

from com.sun.star.awt import XCallback

from ....unotool.helper import createService
from ....unotool.helper import getCallBack

from ....jdbcdriver.configuration import g_service

from threading import Timer
import traceback


class DriverVersion(unohelper.Base,
                    XCallback):
    def __init__(self, ctx, callback, config, protocol):
        self._ctx = ctx
        self._config = config
        self._protocol = protocol
        self._driver = None
        self._versions = {}
        self._callback = callback
        self._asyncCall = getCallBack(ctx)
        self._steps = self._getCheckStep(ctx)

    def start(self):
        Timer(0.1, self._call).start()

    def notify(self, _data):
        try:
            call, *args = next(self._steps)
            call(*args)
            Timer(0.1, self._call).start()
        except StopIteration:
            self._callback(self._versions)
        except Exception:
            print("DriverVersion.notify() ERROR: %s" % traceback.format_exc())
            self._callback(None)

    def stepInitDriver(self, ctx):
        self._driver = createService(ctx, g_service)

    def stepGetDriverVersion(self, protocol, url):
        print("DriverVersion.stepGetDriverVersion() protocol: %s - url: %s" % (protocol, self._protocol + url))
        connection = self._driver.connect(self._protocol + url, ())
        self._versions[protocol] = connection.getMetaData().getDriverVersion()
        connection.close()

    def _getCheckStep(self, ctx):
        yield self._getStepInitDriver(ctx)
        name = 'Properties/InMemoryDataBase/Value'
        if self._driver:
            config = self._config.getByName('Installed')
            for protocol in config.getElementNames():
                setting = config.getByName(protocol)
                if setting.hasByHierarchicalName(name):
                    url = setting.getByHierarchicalName(name)
                    if url:
                        yield self._getStepGetDriverVersion(protocol, url)

    def _call(self):
        self._asyncCall.addCallback(self, None)

    def _getStepInitDriver(self, ctx):
        return self.stepInitDriver, ctx

    def _getStepGetDriverVersion(self, protocol, url):
        return self.stepGetDriverVersion, protocol, url
