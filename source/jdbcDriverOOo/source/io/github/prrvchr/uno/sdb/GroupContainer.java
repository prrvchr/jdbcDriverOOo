/*
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-27 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   This Source Code Form is subject to the terms of the Mozilla Public              ║
║   License, v. 2.0. If a copy of the MPL was not distributed with this              ║
║   file, You can obtain one at https://mozilla.org/MPL/2.0/.                        ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
*/
package io.github.prrvchr.uno.sdb;

import java.sql.SQLException;
import java.util.Iterator;

import com.sun.star.beans.XPropertySet;
import com.sun.star.logging.LogLevel;

import io.github.prrvchr.uno.driver.config.ConfigDCL;
import io.github.prrvchr.uno.driver.container.BiMap;
import io.github.prrvchr.uno.driver.helper.RoleHelper;
import io.github.prrvchr.uno.driver.helper.StandardSQLState;
import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedSupport;
import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.logger.LoggerObjectType;
import io.github.prrvchr.uno.driver.provider.DBTools;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.helper.SharedResources;
import io.github.prrvchr.uno.sdbcx.ContainerSuper;


public class GroupContainer
    extends ContainerSuper<Group> {
    private static final String SERVICE = GroupContainer.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.Container"};

    protected final Connection mConnection;
    private final ConnectionLog mLogger;

    // The constructor method:
    public GroupContainer(Connection connection,
                          String[] names,
                          boolean sensitive) {
        this(connection, names, sensitive, LoggerObjectType.GROUPCONTAINER);
    }

    protected GroupContainer(Connection connection,
                             String[] names,
                             boolean sensitive,
                             LoggerObjectType type) {
        super(SERVICE, SERVICES, connection, sensitive, names);
        mConnection = connection;
        mLogger = new ConnectionLog(connection.getProvider().getLogger(), type);
    }

    protected BiMap<Group> getBiMap() {
        return mBimap;
    }

    protected ConnectionLog getLogger() {
        return mLogger;
    }

    @Override
    public void dispose() {
        getLogger().logprb(LogLevel.INFO, Resources.STR_LOG_GROUPS_DISPOSING);
        super.dispose();
    }


    @Override
    protected Group appendElement(XPropertySet descriptor)
        throws SQLException {
        Group group = null;
        String name = getElementName(descriptor);
        if (createGroup(descriptor, name)) {
            group = createElement(name);
        }
        return group;
    }

    protected boolean createGroup(XPropertySet descriptor,
                                  String name)
        throws SQLException {
        String query = null;
        try {
            ConfigDCL config = mConnection.getProvider().getConfigDCL();
            NamedSupport support = mConnection.getProvider().getNamedSupport();
            query = RoleHelper.getCreateGroupCommand(config, support, descriptor, name, isCaseSensitive());
            System.out.println("sdbcx.GroupContainer._createGroup() SQL: " + query);
            getLogger().logprb(LogLevel.INFO, Resources.STR_LOG_GROUPS_CREATE_GROUP_QUERY, name, query);
            return DBTools.executeSQLQuery(mConnection.getProvider(), query);
        } catch (SQLException e) {
            int resource = Resources.STR_LOG_GROUPS_CREATE_GROUP_QUERY_ERROR;
            String msg = SharedResources.getInstance().getResourceWithSubstitution(resource, name, query);
            getLogger().logp(LogLevel.SEVERE, msg);
            throw new SQLException(msg, StandardSQLState.SQL_GENERAL_ERROR.text(), e);
        }
    }

    @Override
    protected Group createElement(String name)
        throws SQLException {
        getLogger().logprb(LogLevel.INFO, Resources.STR_LOG_CREATE_GROUP);
        Group group = new Group(mConnection, this, mConnection.getUsersInternal(), name, isCaseSensitive());
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATED_GROUP_ID, group.getLogger().getObjectId());
        return group;
    }

    @Override
    protected void removeDataBaseElement(int index,
                                         String name)
        throws SQLException {
        String query = null;
        try {
            ConfigDCL config = mConnection.getProvider().getConfigDCL();
            NamedSupport support = mConnection.getProvider().getNamedSupport();
            query = RoleHelper.getDropGroupCommand(config, support, name, isCaseSensitive());
            System.out.println("sdbcx.GroupContainer.removeDataBaseElement() SQL: " + query);
            getLogger().logprb(LogLevel.INFO, Resources.STR_LOG_GROUPS_REMOVE_GROUP_QUERY, name, query);
            if (DBTools.executeSQLQuery(mConnection.getProvider(), query)) {
                // XXX: A role has just been deleted, it should also be deleted from any member user...
                mConnection.getUsersInternal().removeRole(name);
            }
        } catch (SQLException e) {
            int resource = Resources.STR_LOG_GROUPS_REMOVE_GROUP_QUERY_ERROR;
            String msg = SharedResources.getInstance().getResourceWithSubstitution(resource, name, query);
            getLogger().logp(LogLevel.SEVERE, msg, e);
            throw new SQLException(msg, e.getSQLState(), e.getErrorCode(), e);
        }

    }

    @Override
    protected void refreshInternal() {
        mConnection.refresh();
    }

    @Override
    protected void refill(String[] names) {
        super.refill(names);
    }

    @Override
    protected XPropertySet createDescriptor() {
        return new GroupDescriptor(isCaseSensitive());
    }

    protected void removeRole(String name) {
        Iterator<Group> groups = getActiveElements();
        while (groups.hasNext()) {
            Users users = groups.next().getUsersInternal();
            if (users.hasByName(name)) {
                System.out.println("sdb.GroupContainer.removeRole() Role: " + name);
                users.removeContainerElement(name, false);
            }
        }
    }

}
