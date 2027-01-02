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

from ...unotool.helper import getDialog

from ...configuration import g_identifier


class GranteeView(unohelper.Base):
    def __init__(self, ctx, xdl, handler, parent):
        self._dialog = getDialog(ctx, g_identifier, xdl, handler, parent)
        self._background = {True: 16777215, False: 15790320}

    def execute(self):
        return self._dialog.execute()

    def dispose(self):
        return self._dialog.dispose()

    def getGrantee(self):
        return self._getName().Text

    def getPassword(self):
        return self._getPassword().Text

    def getConfirmation(self):
        return self._getConfirmation().Text

    def enableOk(self, enabled):
        self._getOk().Model.Enabled = enabled

    def enableConfirmation(self, enabled):
        control = self._getConfirmation()
        control.Model.Enabled = enabled
        if not enabled:
            control.Text = ""

    def setRoleBackground(self, enabled):
        self._getName().Model.BackgroundColor = self._background.get(enabled)

    def setConfirmationBackground(self, enabled):
        self._getConfirmation().Model.BackgroundColor = self._background.get(enabled)

    def _getName(self):
        return self._dialog.getControl('TextField1')

    def _getPassword(self):
        return self._dialog.getControl('TextField2')

    def _getConfirmation(self):
        return self._dialog.getControl('TextField3')

    def _getOk(self):
        return self._dialog.getControl('CommandButton2')
