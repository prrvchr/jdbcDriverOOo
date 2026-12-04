#!
# -*- coding: utf-8 -*-

"""
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-25 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   Permission is hereby granted, free of charge, to any person obtaining            ║
║   a copy of this software and associated documentation files (the "Software"),     ║
║   to deal in the Software without restriction, including without limitation        ║
║   the rights to use, copy, modify, merge, publish, distribute, sublicense,         ║
║   and/or sell copies of the Software, and to permit persons to whom the Software   ║
║   is furnished to do so, subject to the following conditions:                      ║
║                                                                                    ║
║   The above copyright notice and this permission notice shall be included in       ║
║   all copies or substantial portions of the Software.                              ║
║                                                                                    ║
║   THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,                  ║
║   EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES                  ║
║   OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.        ║
║   IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY             ║
║   CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT,             ║
║   TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE       ║
║   OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.                                    ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
"""

from com.sun.star.logging.LogLevel import OFF

from com.sun.star.lang import XServiceInfo
from com.sun.star.lang import XInitialization

from com.sun.star.util import XChangesListener

from .loghandler import BaseHandler

from ..unotool.helper import createService
from ..unotool.helper import getConfiguration
from ..unotool.helper import getLastNamedParts
from ..unotool.helper import getResourceLocation
from ..unotool.helper import getSimpleFile

from ..config.configuration import g_folderlog
from ..config.configuration import g_sep

from ..configuration import g_identifier

from threading import Lock


class RollerHandler(BaseHandler,
                    XServiceInfo,
                    XInitialization,
                    XChangesListener):
    def __init__(self, ctx, args=()):
        super().__init__(ctx)
        self._ctx = ctx
        self._url = None
        self._maxsize = 0
        self._config = None
        self._initlevel = None
        self._lock = Lock()
        self._sf = getSimpleFile(ctx)
        self._out = createService(ctx, 'com.sun.star.io.TextOutputStream')
        self._out.setEncoding(self._encoding)
        if args:
            self.initialize(args)

    # XInitialization
    def initialize(self, args):
        url = None
        level = None
        for arg in args:
            print("RollerHandler.initialize() arg.Name: %s" % arg.Name)
            if arg.Name == 'FileURL':
                url = arg.Value
                print("RollerHandler.initialize() url: %s" % url)
            elif arg.Name == 'Encoding' and arg.Value:
                self.Encoding = arg.Value
            elif arg.Name == 'Level' and arg.Value is not None:
                level = arg.Value
                print("RollerHandler.initialize() level: %s" % level)
            elif arg.Name == 'Formatter' and arg.Value is not None:
                self.Formatter = arg.Value
            elif arg.Name == 'MaxSize' and arg.Value is not None:
                self._maxsize = max(0, int(arg.Value)) * 1024 * 1024
        if url:
            path = getResourceLocation(self._ctx, g_identifier, g_folderlog)
            self._url = url.replace('$(userurl)', path)
            self._initLog()
            _path, filename = getLastNamedParts(url, g_sep)
            name, _ext = getLastNamedParts(filename)
            node = f'/org.openoffice.Office.Logging/Settings/{name}/HandlerSettings'
            self._config = getConfiguration(self._ctx, node)
            self._config.addChangesListener(self)
        self._initlevel = level
        if level:
            self._level = level

    # XLogHandler
    @BaseHandler.Encoding.setter  # noqa
    def Encoding(self, value):
        self._encoding = value
        self._out.setEncoding(value)

    @BaseHandler.Level.setter  # noqa
    def Level(self, value):
        print("RollerHandler.Level() 1 value: %s" % value)
        # FIXME: We must prevent LibreOffice from forcing us to use the logger's LogLevel.
        if self._initlevel is not None:
            print("RollerHandler.Level() 2 _initlevel: %s" % self._initlevel)
            self._level = self._initlevel
            self._initlevel = None
        else:
            self._level = value

    def publish(self, record):
        if self._url and self._level <= record.Level < OFF:
            with self._lock:
                self._publishRecord(record)
            return True
        return False

    # XComponent
    def dispose(self):
        if self._config:
            self._config.removeChangesListener(self)
            self._config = None
        super().dispose()

    # XServiceInfo
    def supportsService(self, service):
        return service in self.getSupportedServiceNames()

    def getImplementationName(self):
        raise NotImplementedError

    def getSupportedServiceNames(self):
        raise NotImplementedError

    # XChangesListener
    def changesOccurred(self, event):
        for change in event.Changes:
            if change.Accessor == 'MaxSize':
                with self._lock:
                    self._maxsize = max(0, int(change.Element)) * 1024 * 1024
            elif change.Accessor == 'Level':
                self._level = int(change.Element)

    def disposing(self, _event):
        self._config = None

    # Private methods
    def _initLog(self):
        if self._url and not self._sf.exists(self._url):
            self._publishMessage(self._formatter.getHead())

    def _publishRecord(self, record):
        if self._maxsize > 0 and self._sf.exists(self._url):
            if self._sf.getSize(self._url) >= self._maxsize:
                self._rotateLog()
        self._initLog()
        self._publishMessage(self._formatter.format(record))

    def _publishMessage(self, msg):
        output = self._sf.openFileWrite(self._url)
        output.seek(output.getLength())
        self._out.setOutputStream(output)
        self._out.writeString(msg)
        self._out.getOutputStream().flush()
        self._out.getOutputStream().closeOutput()

    def _rotateLog(self):
        backup = self._url + '.1'
        if self._sf.exists(backup):
            self._sf.kill(backup)
        self._sf.move(self._url, backup)
