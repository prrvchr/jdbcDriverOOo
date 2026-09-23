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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.sun.star.container.XNameAccess;
import com.sun.star.logging.LogLevel;
import com.sun.star.sdbcx.XUsersSupplier;

import io.github.prrvchr.uno.driver.logger.LoggerObjectType;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.sdbcx.RoleListener;


public final class Group
    extends Role
    implements XUsersSupplier {

    private static final String SERVICE = Group.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.Group"};
    private Users mUsers;
    private UserContainer mUserContainer;
    private RoleListener<User> mListener;

    // The constructor method:
    public Group(Connection connection,
                 GroupContainer groups,
                 UserContainer users,
                 String name,
                 boolean sensitive) {
        super(SERVICE, SERVICES, connection, groups, name, sensitive, LoggerObjectType.GROUP, true);
        mUserContainer = users;
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
    }

    // com.sun.star.lang.XComponent
    @Override
    public void dispose() {
        if (mUsers != null) {
            synchronized (mUsers) {
                if (mListener != null) {
                    mUserContainer.removeContainerListener(mListener);
                }
                mUsers.dispose();
            }
        }
        super.dispose();
    }

    // com.sun.star.sdbcx.XUsersSupplier:
    @Override
    public XNameAccess getUsers() {
        return getUsersInternal();
    }

    protected Users getUsersInternal() {
        checkDisposed();
        if (mUsers == null) {
            refreshUsers();
        }
        return mUsers;
    }

    protected void refreshUsers() {
        String[] users;
        if (mUsers == null) {
            mLogger.logprb(LogLevel.FINE, Resources.STR_LOG_CREATE_USERROLES);
        }
        List<Object> values = new ArrayList<>();
        String query = mConnection.getProvider().getConfigDCL().getGroupUsersQuery(getName(), values);
        if (query != null) {
            int resource = Resources.STR_LOG_CREATE_USERROLES_ERROR;
            users = mConnection.getRoleNames(mLogger, values, query, resource);
        } else {
            users = new String[0];
            getLogger().logprb(LogLevel.SEVERE, Resources.STR_LOG_CREATE_USERROLES_NOT_SUPPORTED);
        }
        if (mUsers == null) {
            mUsers = new Users(mConnection, this, mUserContainer.getBiMap(), users, getName(), isCaseSensitive());
            mLogger.logprb(LogLevel.FINE, Resources.STR_LOG_CREATED_USERROLES_ID,
                           mUsers.getLogger().getObjectId());
            mListener = new RoleListener<User>(mUsers);
            mUserContainer.addContainerListener(mListener);
        } else {
            mUsers.refill(users);
        }
    }
}
