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

from ..admin.adminview import AdminView


class UserView(AdminView):
    def __init__(self, ctx, handler, parent):
        super(UserView, self).__init__(ctx, 'UserDialog', handler, parent)

    def enableButton(self, enabled, user, role, removable):
        self._getSetPassword().Model.Enabled = user
        super(UserView, self).enableButton(enabled, user, role, removable)

    def enableRoleCreation(self, enabled):
        self._getSetPassword().Model.Enabled = enabled
        super(UserView, self).enableRoleCreation(enabled)

    def _enableSetRole(self, enabled):
        self._getSetGrantee().Model.Enabled = enabled

    def _getSetPassword(self):
        return self._dialog.getControl('CommandButton6')
