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

from com.sun.star.awt import Size

from ..unotool.helper import getDialog

from ..configuration import g_identifier


class AdminView(unohelper.Base):
    def __init__(self, ctx, xdl, handler, parent):
        self._dialog = getDialog(ctx, g_identifier, xdl, handler, parent)

    def initGrantees(self, grantees, grantee=None):
        control = self._getGrantees()
        control.Model.StringItemList = grantees
        if grantee is not None:
            control.selectItem(grantee, True)
        elif control.ItemCount > 0:
            control.selectItemPos(0, True)
        else:
            self.enableButton(False, False, False, False)

    def execute(self):
        return self._dialog.execute()

    def dispose(self):
        self._dialog.dispose()

    def getGridWindow(self):
        return self._getGridWindow()

    def getGridSize(self):
        model = self._getGridWindow().Model
        return Size(model.Width, model.Height)

    def enableButton(self, enabled, _user, role, removable):
        self._getSetGrantee().Model.Enabled = enabled
        self._getDropGrantee().Model.Enabled = enabled and removable
        self._enableSetRole(role)

    def enableSetPrivileges(self, enabled):
        self._getSetPrivileges().Model.Enabled = enabled

    def enableRoleCreation(self, enabled):
        self._getAddGrantee().Model.Enabled = enabled
        self._getDropGrantee().Model.Enabled = enabled

    def getPeer(self):
        return self._dialog.getPeer()

    def _getGrantees(self):
        return self._dialog.getControl('ListBox1')

    def _getAddGrantee(self):
        return self._dialog.getControl('CommandButton1')

    def _getSetGrantee(self):
        return self._dialog.getControl('CommandButton2')

    def _getDropGrantee(self):
        return self._dialog.getControl('CommandButton3')

    def _getGridWindow(self):
        return self._dialog.getControl('FrameControl1')

    def _getSetPrivileges(self):
        return self._dialog.getControl('CommandButton4')
