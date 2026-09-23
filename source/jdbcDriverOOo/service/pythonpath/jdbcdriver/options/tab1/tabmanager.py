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

from .tabmodel import TabModel

from .tabview import TabWindow

from .tabhandler import TabHandler

from ..setup.setupmanager import SetupManager

from ..option.optionmanager import OptionManager


class TabManager():
    def __init__(self, ctx, window, handler, restart):
        self._ctx = ctx
        self._model = TabModel(ctx, restart)
        self._view = TabWindow(ctx, window, TabHandler(self))
        self._manager = OptionManager(ctx, self._view.getFrame(), restart, *self._model.getConfigData())
        self._setup = SetupManager(ctx, self._view.getSetup(), handler, self._model.getConfig())
        self._view.getLayout().addLayout(self._manager.getLayout()).addLayout(self._setup.getLayout())

# TabManager setter methods
    def init(self, state):
        self._manager.init(state)
        self._setup.init()
        self._view.initView(*self._model.getInitData(state))
        self._manager.setJavaLogger(self._model.getJavaLogger())

    def refresh(self, state):
        self._manager.refresh(state)
        self._view.initView(*self._model.getRefreshData(state))

    def dispose(self):
        self._setup.dispose()
        self._manager.dispose()
        self._view.dispose()

# TabManager getter methods
    def getLayout(self):
        return self._view.getLayout()

    def getConfigApiLevel(self):
        return self._manager.getConfigApiLevel()

    def getSetupMode(self):
        return self._setup.getSetupMode()

    # Option1Dialog.xdl handler entry
    def setJavaLogger(self, state):
        mode = state * (1 + self._view.getAllJavaLogger())
        self._model.setJavaLogger(mode)
        self._view.enableAllJavaLogger(state)
        self._manager.setJavaLogger(mode)

    def setAllJavaLogger(self, state):
        mode = 1 + state
        self._model.setJavaLogger(mode)
        self._manager.setJavaLogger(mode)

    def setClassPath(self, enabled):
        self._model.setClassPath(enabled)

    def saveSetting(self):
        changed = self._setup.saveSetting()
        changed |= self._model.saveSetting()
        changed |= self._manager.saveSetting()
        return changed
