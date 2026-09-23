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

import com.sun.star.sdbc.SQLException;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.sdbc.StatementBase;


public final class ResultSet
    extends ResultSetSuper {
    private static final String SERVICE = ResultSet.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbc.ResultSet",
                                              "com.sun.star.sdbcx.ResultSet"};

    // The constructor method:
    public ResultSet(ConnectionSuper connection,
                     java.sql.ResultSet result)
        throws SQLException {
        this(connection, result, null);
    }

    public ResultSet(ConnectionSuper connection,
                     java.sql.ResultSet result,
                     StatementBase statement)
        throws SQLException {
        super(SERVICE, SERVICES, connection, result, statement, false, false);
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
    }

    @Override
    protected Connection getConnection() {
        return (Connection) mConnection;
    }

}
