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

from ...unotool.layout import Layout

from ...unotool.sublayout import SubLayout

from ...unotool.helper import getContainerWindow

from ...configuration import g_identifier


class TabWindow():
    def __init__(self, ctx, window, handler):
        self._window = getContainerWindow(ctx, window.getPeer(), handler, g_identifier, 'Option1Dialog')
        self._layout = SubLayout(Layout(self._window, **self._getLayouts()))
        self._window.setVisible(True)

# TabWindow getter methods
    def getLayout(self):
        return self._layout

    def getFrame(self):
        return self._getFrame()

    def getSetup(self):
        return self._getSetup()

    def getAllJavaLogger(self):
        return self._getAllJavaLogger().State

# TabWindow setter methods
    def enableAllJavaLogger(self, enabled):
        self._getAllJavaLogger().Model.Enabled = bool(enabled)

    def initView(self, log, cls, state):
        self._setControl(self._getEnableJavaLogger(), log > 0, state.java)
        self._setControl(self._getAllJavaLogger(), log == 2, state.java and log > 0)
        self._setControl(self._getClassPath(), cls, state.java)

    def dispose(self):
        if self._layout:
            self._layout.dispose()
            self._layout = None
        if self._window:
            self._window.dispose()
            self._window = None

# TabWindow private getter methods
    def _getLayouts(self):
        return {'horizontals': self._getHorizontals(),
                'rows': self._getRows(),
                'tops': self._getTops()}

    def _getHorizontals(self):
        yield self._getFrame()
        yield self._getSetup()

    def _getRows(self):
        yield self._getAllJavaLogger(), self._getClassPath()

    def _getTops(self):
        yield self._getClassPath()

    def _setControl(self, control, state, java):
        control.State = int(state and java)
        control.Model.Enabled = java

# TabWindow private control methods
    def _getFrame(self):
        return self._window.getControl('FrameControl1')

    def _getSetup(self):
        return self._window.getControl('FrameControl2')

    def _getEnableJavaLogger(self):
        return self._window.getControl('CheckBox1')

    def _getAllJavaLogger(self):
        return self._window.getControl('CheckBox2')

    def _getClassPath(self):
        return self._window.getControl('CheckBox3')
