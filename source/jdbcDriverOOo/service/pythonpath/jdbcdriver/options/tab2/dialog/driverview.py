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

from ....unotool.helper import getDialog

from ....configuration import g_identifier


class DriverView(unohelper.Base):
    def __init__(self, ctx, window, handler, xdl):
        self._dialog = getDialog(ctx, g_identifier, xdl, handler, window.getPeer())

    def execute(self):
        return self._dialog.execute()

    def dispose(self):
        return self._dialog.dispose()

    def getDriver(self):
        return self._getDriver().Text

    def getProtocol(self):
        return self._getProtocol().Text

    def getJavaClass(self):
        return self._getJavaClass().Text

    def enableConfirm(self, enable):
        self._getConfirm().Model.Enabled = enable

# DriverView private control methods
    def _getProtocol(self):
        return self._dialog.getControl('TextField1')

    def _getDriver(self):
        return self._dialog.getControl('TextField2')

    def _getJavaClass(self):
        return self._dialog.getControl('TextField3')

    def _getConfirm(self):
        return self._dialog.getControl('CommandButton3')
