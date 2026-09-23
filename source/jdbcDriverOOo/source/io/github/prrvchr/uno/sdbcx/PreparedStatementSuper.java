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

import com.sun.star.sdbc.SQLException;

import io.github.prrvchr.uno.driver.config.ConfigSQL;
import io.github.prrvchr.uno.driver.helper.GeneratedKeys;
import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.sdbc.PreparedStatementMain;


public abstract class PreparedStatementSuper
    extends PreparedStatementMain {

    // The constructor method:
    // XXX: Constructor called from methods:
    // XXX: - io.github.prrvchr.uno.sdb.PreparedStatement()
    // XXX: - io.github.prrvchr.uno.sdbcx.PreparedStatement()
    public PreparedStatementSuper(String service,
                                  String[] services,
                                  ConnectionSuper connection,
                                  String sql)
        throws java.sql.SQLException {
        super(service, services, connection, sql);
    }

    @Override
    protected java.sql.ResultSet getJdbcResultSet()
        throws SQLException {
        return super.getJdbcResultSet();
    }

    @Override
    protected ConnectionLog getLogger() {
        return super.getLogger();
    }

    @Override
    protected ConnectionSuper getConnectionInternal() {
        return (ConnectionSuper) mConnection;
    }

    @Override
    protected java.sql.ResultSet getGeneratedValues(ConfigSQL config, java.sql.Statement statement)
        throws SQLException {
        return GeneratedKeys.getGeneratedResult(config, getConnectionInternal(), statement, mQuery);
    }

}
