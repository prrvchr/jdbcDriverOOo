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
package io.github.prrvchr.uno.sdbc;

import java.util.HashMap;

import com.sun.star.sdbc.SQLException;

import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;


public final class ResultSet
    extends ResultSetBase {
    private static final String SERVICE = ResultSet.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbc.ResultSet"};


    // The constructor method:
    public ResultSet(Connection connection,
                     java.sql.ResultSet result)
        throws SQLException {
        this(connection, result, null, "");
    }

    public ResultSet(ConnectionBase connection,
                     java.sql.ResultSet result)
        throws SQLException {
        this(connection, result, null, "");
    }

    public ResultSet(Connection connection,
                     java.sql.ResultSet result,
                     StatementBase statement)
        throws SQLException {
        this(connection, result, statement, "");
    }

    public ResultSet(ConnectionBase connection,
                     java.sql.ResultSet result,
                     StatementBase statement,
                     String method)
        throws SQLException {
        super(SERVICE, SERVICES, connection, result, statement, false, method);
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
    }

    @Override
    protected Connection getConnection() {
        return (Connection) mConnection;
    }

    @Override
    protected ConnectionLog getLogger() {
        return mLogger;
    }

    // com.sun.star.sdbc.XCloseable
    @Override
    public synchronized void close() throws SQLException {
        mConnection.closeResultSet(getMethod());
        super.close();
    }

}
