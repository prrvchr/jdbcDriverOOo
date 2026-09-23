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

from com.sun.star.sdbc.DataType import VARCHAR

from com.sun.star.style.HorizontalAlignment import CENTER

from .grid.gridmanager import GridManager as GridManagerBase

from ..unotool.helper import getNamedValue

from collections import OrderedDict


class GridManager(GridManagerBase):
    def __init__(self, ctx, datasource, listener, columns, url, model, window, size, setting, selection, resources, maxi=None, multi=False, factor=4):
        GridManagerBase.__init__(self, ctx, url, model, window, size, setting, selection, resources, maxi, multi, factor)
        self._datasource = datasource
        self._indexes = {'0': 0}
        self._types = {'0': VARCHAR}
        self._view.showGridColumnHeader(False)
        self._properties, self._headers = self._getGridInfos(columns)
        identifiers = self._initColumnModel(datasource)
        self._view.initColumns(self._url, self._headers, identifiers)
        index, ascending = self._getSavedOrders(datasource)
        if index != -1:
            self.Model.sortByColumn(index, ascending)
        self._view.showGridColumnHeader(True)
        self._view.addSelectionListener(listener)

# GridManager getter methods
    def getGrantee(self):
        return self._model.getGrantee()

    def getGrantees(self):
        return self._model.getGrantees()

    def getGranteePrivileges(self, table):
        return self._model.getGranteePrivileges(table)

    def isGroup(self):
        return self._model.isGroup()

# GridManager setter methods
    def refresh(self, identifier=None):
        # FIXME: Since using the 'com.sun.star.awt.grid.SortableGridDataModel' service,
        # FIXME: the only way to refresh the grid display is to toggle its visibility
        notified = self._model.hasGridDataListener()
        if not notified:
            self.setGridVisible(False)
        self._model.refresh(identifier)
        if not notified:
            self.setGridVisible(True)

    def setGrantee(self, grantee):
        self._model.setGrantee(grantee)

# GridManagerBase overloaded setter methods
    def _setDefaultWidths(self):
        count = self.Column.getColumnCount() + 1
        width = self._view.getGrid().Model.Width // count
        index = 0
        for column in self.Column.getColumns():
            column.ColumnWidth = width if index != 0 else 2 * width
            column.MinWidth = column.ColumnWidth
            column.Flexibility = 0
            index += 1

# GridManager private getter methods
    def _getGridInfos(self, columns):
        properties = {}
        headers = OrderedDict()
        prop = getNamedValue('HorizontalAlign', CENTER)
        # FIXME: The key must be a String to be able to save in json format.
        headers['0'] = self._getColumnTitle(0)
        index = 1
        for column in columns:
            identifier = '%s' % index
            properties[identifier] = (prop, )
            headers[identifier] = column
            index += 1
        return properties, headers
