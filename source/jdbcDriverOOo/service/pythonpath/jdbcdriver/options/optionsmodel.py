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

from ..config.configuration import State

from ..unotool.helper import createService
from ..unotool.helper import getStringResource

from ..configuration import g_identifier
from ..configuration import g_service


class OptionsModel():
    def __init__(self, ctx):
        self._ctx = ctx
        self._resolver = getStringResource(ctx, g_identifier, 'dialogs', 'OptionsDialog')
        self._resources = {'TabTitle': 'OptionsDialog.Tab%s.Title'}

# OptionsModel setter methods
    def loadDriver(self):
        try:
            _ = createService(self._ctx, g_service)
        except Exception:
            # Nothing to do the error is already logged
            pass

# OptionsModel getter methods
    def getViewData(self):
        return self._getTabTitle(1), self._getTabTitle(2)

    def getRefreshData(self, state, restart):
        code = State.RESTART if state.code == State.OK and restart else state.code
        return state.getMessageUrl(self._ctx, code)

# OptionsModel private getter methods
    def _getTabTitle(self, tab):
        resource = self._resources.get('TabTitle') % tab
        return self._resolver.resolveString(resource)
