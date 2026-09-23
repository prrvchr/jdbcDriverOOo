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


import com.sun.star.beans.XPropertySet;
import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;

import io.github.prrvchr.uno.driver.container.BiMap;
import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.logger.LoggerObjectType;
import io.github.prrvchr.uno.driver.provider.Provider;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.sdbcx.RoleContainer;


public final class Users
    extends RoleContainer<User> {

    private static final String SERVICE = Users.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.Users",
                                              "com.sun.star.sdbcx.Container"};

    // The constructor method:
    public Users(Connection connection,
                 Group group,
                 BiMap<User> bimap,
                 String[] names,
                 String role,
                 boolean sensitive) {
        // XXX: isrole lets you know the role that holds this class.
        // XXX: Currently it is a role since users can only be held by a role
        super(SERVICE, SERVICES, connection, group, bimap, names,
              role, sensitive, true, "USER", LoggerObjectType.USERS);
    }

    protected Connection getConnection() {
        return (Connection) mConnection;
    }

    protected ConnectionLog getLogger() {
        return mLogger;
    }

    protected Provider getProvider() {
        return mProvider;
    }

    @Override
    public XPropertySet createDataDescriptor() {
        return new UserDescriptor(isCaseSensitive());
    }

    @Override
    public void dispose() {
        getLogger().logprb(LogLevel.INFO, Resources.STR_LOG_USERROLES_DISPOSING);
        super.dispose();
    }

    @Override
    protected void refill(String[] roles) {
        super.refill(roles);
    }

    @Override
    protected void removeElement(String name) {
        super.removeElement(name);
    }

    protected User createRoleElement(String name) throws SQLException {
        if (!hasByName(name)) {
            throw new SQLException();
        }
        try {
            return getElementByName(name);
        } catch (java.sql.SQLException e) {
            throw new SQLException(e);
        }
    }

    protected void removeContainerElement(String name, boolean dispose) {
        super.removeContainerElement(name, dispose);
    }


}
