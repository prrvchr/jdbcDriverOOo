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

from ..admin.adminmanager import AdminManager

from .groupview import GroupView

from .grouphandler import DialogHandler


class GroupManager(AdminManager):
    def __init__(self, ctx, connection, groups, parent=None):
        view = GroupView(ctx, DialogHandler(self), parent)
        super(GroupManager, self).__init__(ctx, view, connection, groups, False)
