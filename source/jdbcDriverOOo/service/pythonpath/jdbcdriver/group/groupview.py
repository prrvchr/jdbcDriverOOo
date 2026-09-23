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


class GroupView(AdminView):
    def __init__(self, ctx, handler, parent):
        super(GroupView, self).__init__(ctx, 'GroupDialog', handler, parent)

    def _enableSetRole(self, enabled):
        self._getSetRole().Model.Enabled = enabled

    def _getSetRole(self):
        return self._dialog.getControl('CommandButton6')
