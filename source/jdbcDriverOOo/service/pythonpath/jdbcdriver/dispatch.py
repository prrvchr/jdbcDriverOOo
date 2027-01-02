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

import uno
import unohelper

from com.sun.star.awt.MessageBoxType import ERRORBOX

from com.sun.star.frame import FeatureStateEvent

from com.sun.star.frame import XNotifyingDispatch

from com.sun.star.frame.DispatchResultState import SUCCESS
from com.sun.star.frame.DispatchResultState import FAILURE

from .user.usermanager import UserManager

from .group.groupmanager import GroupManager

from .unotool.helper import createMessageBox
from .unotool.helper import getInteractionHandler
from .unotool.helper import getPropertyValueSet
from .unotool.helper import getStringResource
from .unotool.helper import hasInterface

from .configuration import g_identifier

import traceback


class Dispatch(unohelper.Base,
               XNotifyingDispatch):
    def __init__(self, ctx, frame):
        self._ctx = ctx
        self._frame = frame
        self._listeners = []

# XNotifyingDispatch
    def dispatchWithNotification(self, url, arguments, listener):
        state, result = self.dispatch(url, arguments)
        struct = 'com.sun.star.frame.DispatchResultEvent'
        notification = uno.createUnoStruct(struct, self, state, result)
        listener.dispatchFinished(notification)

    def dispatch(self, url, _arguments):
        state = FAILURE
        result = None
        close, connection = self._getConnection(url.Path)
        if connection is None:
            self._showDialog('MessageBox.Connection')
        elif url.Path == 'ShowUsers':
            if self._supportAdministration(connection):
                state, result = self._showUsers(connection, connection.getGroups())
            elif self._supportXUsers(connection) and self._supportXGroups(connection):
                self._showDialog('MessageBox.AdminError')
            else:
                self._showDialog('MessageBox.AdminSupport')
        elif url.Path == 'ShowGroups':
            if self._supportAdministration(connection):
                state, result = self._showGroups(connection, connection.getGroups())
            elif self._supportXGroups(connection) and self._supportXUsers(connection):
                self._showDialog('MessageBox.AdminError')
            else:
                self._showDialog('MessageBox.AdminSupport')
        if close and connection is not None:
            connection.close()
        return state, result

    def addStatusListener(self, listener, url):
        state = FeatureStateEvent()
        state.FeatureURL = url
        state.IsEnabled = True
        # state.State = True
        listener.statusChanged(state)
        self._listeners.append(listener)

    def removeStatusListener(self, listener, _url):
        if listener in self._listeners:
            self._listeners.remove(listener)

# AdminDispatch private methods
    def _supportAdministration(self, connection):
        return self._supportUsers(connection) and self._supportGroups(connection)

    def _supportUsers(self, connection):
        return self._supportXUsers(connection) and connection.getUsers().hasElements()

    def _supportXUsers(self, connection):
        xusers = 'com.sun.star.sdbcx.XUsersSupplier'
        return hasInterface(connection, xusers) and connection.getUsers() is not None

    def _supportGroups(self, connection):
        return self._supportXGroups(connection) and connection.getGroups().hasElements()

    def _supportXGroups(self, connection):
        xgroups = 'com.sun.star.sdbcx.XGroupsSupplier'
        return hasInterface(connection, xgroups) and connection.getGroups() is not None

    def _showUsers(self, connection, groups, parent=None):
        state = FAILURE
        try:
            manager = UserManager(self._ctx, connection, groups, parent)
            manager.execute()
            state = SUCCESS
            manager.dispose()
        except Exception:
            msg = "Error: %s" % traceback.format_exc()
            print(msg)
        return state, None

    def _showGroups(self, connection, groups, parent=None):
        state = FAILURE
        try:
            manager = GroupManager(self._ctx, connection, groups, parent)
            manager.execute()
            state = SUCCESS
            manager.dispose()
        except Exception:
            msg = "Error: %s" % traceback.format_exc()
            print(msg)
        return state, None

    def _getConnection(self, url):
        close = False
        connection = self._frame.Controller.ActiveConnection
        # FIXME: In Base the connection to the database is not necessarily open, if this is
        # FIXME: the case we open an isolated connection in order to be able to close it.
        if connection is None:
            datasource = self._frame.Controller.DataSource
            # FIXME: If password is required then we need an InteractionHandler to get it...
            if datasource.IsPasswordRequired:
                handler = getInteractionHandler(self._ctx)
                parent = self._frame.getContainerWindow().getPeer()
                handler.initialize(getPropertyValueSet(Parent=parent, Context=url))
                connection = datasource.getIsolatedConnectionWithCompletion(handler)
            else:
                connection = datasource.getIsolatedConnection(datasource.User, datasource.Password)
            close = True
        return close, connection

    def _showDialog(self, template):
        dialog = createMessageBox(self._ctx, *self._getDialogData(template))
        dialog.execute()
        dialog.dispose()

    def _getDialogData(self, template):
        resolver = getStringResource(self._ctx, g_identifier, 'dialogs', 'MessageBox')
        title = resolver.resolveString(template + '.Title')
        message = resolver.resolveString(template + '.Message')
        return title, message, ERRORBOX
