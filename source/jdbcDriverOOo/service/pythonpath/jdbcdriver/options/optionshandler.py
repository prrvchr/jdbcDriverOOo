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

from com.sun.star.awt.tab import XTabPageContainerListener

from com.sun.star.lang import XEventListener

import traceback


class OptionsListener(unohelper.Base,
                      XEventListener):
    def __init__(self, manager):
        self._manager = manager

# com.sun.star.lang.XEventListener
    def disposing(self, event):
        try:
            self._manager.dispose(event.Source)
        except Exception:
            print("EventListener.disposing() ERROR: %s" % traceback.format_exc())


class TabListener(unohelper.Base,
                  XTabPageContainerListener):
    def __init__(self, manager):
        self._manager = manager

# com.sun.star.awt.tab.XTabPageContainerListener
    def tabPageActivated(self, event):
        if event.TabPageID == 2:
            self._manager.activateTab2()

# com.sun.star.lang.XEventListener
    def disposing(self, source):
        pass
