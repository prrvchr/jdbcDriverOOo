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
package io.github.prrvchr.uno.sdbcx;

import java.util.Map;

import com.sun.star.sdbc.SQLException;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.config.ConfigSQL;
import io.github.prrvchr.uno.driver.helper.GeneratedKeys;
import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.sdbc.StatementMain;


public abstract class StatementSuper
    extends StatementMain {

    protected boolean mUseBookmarks = false;

    // The constructor method:
    public StatementSuper(String service,
                          String[] services,
                          ConnectionSuper connection) {
        super(service, services, connection);
    }

    @Override
    public java.sql.ResultSet getJdbcResultSet()
        throws SQLException {
        return super.getJdbcResultSet();
    }

    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {

        properties.put(PropertyID.USEBOOKMARKS,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    System.out.println("sdbcx.Statement._getUseBookmarks():" + mUseBookmarks);
                    return mUseBookmarks;
                },
                value -> {
                    System.out.println("sdbcx.Statement._setUseBookmarks():" + (boolean) value);
                    mUseBookmarks = (boolean) value;
                }));

        super.registerProperties(properties);
    }

    @Override
    protected ConnectionSuper getConnectionInternal() {
        return (ConnectionSuper) mConnection;
    }

    @Override
    protected ConnectionLog getLogger() {
        return super.getLogger();
    }

    @Override
    protected java.sql.ResultSet getGeneratedValues(ConfigSQL config, java.sql.Statement statement)
        throws SQLException {
        return GeneratedKeys.getGeneratedResult(config, getConnectionInternal(), statement, mQuery);
    }

}
