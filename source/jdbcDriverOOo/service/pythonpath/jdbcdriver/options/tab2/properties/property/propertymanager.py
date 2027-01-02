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

from .propertyhandler import WindowHandler

from .propertyview import PropertyView


class PropertyManager():
    def __init__(self, ctx, window, manager):
        self._view = PropertyView(ctx, window, WindowHandler(manager))

# PropertyManager getter methods
    def getLayout(self):
        return self._view.getLayout()

    def getPropertyValue(self):
        return self._view.getValue()

    def getValuesIndex(self):
        return self._view.getValuesIndex()

    def getTypesIndex(self):
        return self._view.getTypesIndex()

    def getCheckBoxValue(self):
        return self._view.getCheckBoxValue()

    def getNumFieldValue(self):
        return self._view.getNumFieldValue()

    def getListBoxValue(self):
        return self._view.getListBoxValue()

    def getTextFieldValue(self):
        return self._view.getTextFieldValue()

# PropertyManager setter methods
    def dispose(self):
        self._view.dispose()

    def selectType(self, index):
        self._view.selectType(index)

    def enableTypes(self, enabled):
        self._view.enableTypes(enabled)

    def initAddValues(self):
        self._view.initAddValues()

    def selectPropertyValue(self, index):
        self._view.selectPropertyValue(index)

    def setCheckBoxValue(self, value, updatable):
        self._view.setCheckBoxValue(value, updatable)

    def setNumFieldValue(self, value, updatable):
        self._view.setNumFieldValue(value, updatable)

    def setListBoxValue(self, value, updatable):
        self._view.setListBoxValue(value, updatable)

    def setTextFieldValue(self, value, updatable):
        self._view.setTextFieldValue(value, updatable)

    def setDefaultFocus(self):
        self._view.setDefaultFocus()

# PropertyWindow.xdl handler entries
    def setType(self, index):
        self._view.setType(index)

    def editValue(self):
        self._view.setValue(self._view.getValuesItem())
        self._view.setStep(5)

    def addValue(self):
        self._view.clearValue()
        self._view.setStep(5)

    def cancelValue(self):
        self._view.setStep(4)
