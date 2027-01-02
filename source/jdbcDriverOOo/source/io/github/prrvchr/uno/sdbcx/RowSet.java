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

import java.util.HashMap;

import javax.sql.rowset.CachedRowSet;

import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.sdbc.StatementBase;


public final class RowSet
    extends RowSetSuper {
    private static final String SERVICE = RowSet.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbc.ResultSet", 
                                              "com.sun.star.sdbcx.ResultSet"};

    // The constructor method:
    protected RowSet(Connection connection,
                     CachedRowSet rowset,
                     StatementBase statement) {
        super(SERVICE, SERVICES, connection, rowset, statement);
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
    }

    @Override
    protected ConnectionLog getLogger() {
        return super.getLogger();
    }

    @Override
    protected Connection getConnection() {
        return (Connection) mConnection;
    }

}
