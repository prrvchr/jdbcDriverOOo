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

from .propertiesview import PropertiesView

from .propertieshandler import WindowHandler

from .property.propertymanager import PropertyManager


class PropertiesManager():
    def __init__(self, ctx, window, manager):
        self._view = PropertiesView(ctx, window, WindowHandler(manager))
        self._property = PropertyManager(ctx, self._view.getFrame(), manager)
        self._view.getLayout().addLayout(self._property.getLayout())

# PropertiesManager getter methods
    def getLayout(self):
        return self._view.getLayout()

    def getPropertiesItem(self):
        return self._view.getPropertiesItem()

    def getPropertyName(self):
        return self._view.getPropertyName()

    def getPropertyValue(self):
        return self._property.getPropertyValue()

    def getValuesIndex(self):
        return self._property.getValuesIndex()

    def getTypesIndex(self):
        return self._property.getTypesIndex()

    def getCheckBoxValue(self):
        return self._property.getCheckBoxValue()

    def getNumFieldValue(self):
        return self._property.getNumFieldValue()

    def getListBoxValue(self):
        return self._property.getListBoxValue()

    def getTextFieldValue(self):
        return self._property.getTextFieldValue()

# PropertiesManager setter methods
    def dispose(self):
        self._property.dispose()
        self._view.dispose()

    def setProperties(self, properties, updatable=True):
        self._view.setProperties(properties, updatable)

    def selectProperty(self, index):
        self._view.selectProperty(index)

    def editProperty(self):
        self._view.setPropertyName(self._view.getPropertiesItem())
        self._view.enableConfirm(False)
        self._view.setStep(2)

    def addProperty(self):
        self._view.clearPropertyName()
        self._view.enableConfirm(False)
        self._view.setStep(2)
        self._property.initAddValues()
        self._property.enableTypes(True)

    def enableConfirm(self, enable):
        self._view.enableConfirm(enable)

    def exitEditProperty(self):
        self._view.setStep(1)

    def setPropertyFocus(self):
        self._view.setDefaultFocus()

    def setValueFocus(self):
        self._property.setDefaultFocus()

    # PropertyManager entries
    def selectType(self, index):
        self._property.selectType(index)

    def enableTypes(self, enabled):
        self._property.enableTypes(enabled)

    def selectPropertyValue(self, index):
        self._property.selectPropertyValue(index)

    def setCheckBoxValue(self, value, updatable):
        self._property.setCheckBoxValue(value, updatable)

    def setNumFieldValue(self, value, updatable):
        self._property.setNumFieldValue(value, updatable)

    def setListBoxValue(self, value, updatable):
        self._property.setListBoxValue(value, updatable)

    def setTextFieldValue(self, value, updatable):
        self._property.setTextFieldValue(value, updatable)

    # PropertyWindow.xdl handler entries
    def setType(self, index):
        self._property.setType(index)

    def editValue(self):
        self._property.editValue()

    def addValue(self):
        self._property.addValue()

    def cancelValue(self):
        self._property.cancelValue()
