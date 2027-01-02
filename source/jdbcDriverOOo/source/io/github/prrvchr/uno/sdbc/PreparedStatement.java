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

import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.XResultSet;

import io.github.prrvchr.uno.driver.config.ConfigSQL;
import io.github.prrvchr.uno.driver.helper.GeneratedKeys;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.driver.provider.Resources;


public final class PreparedStatement
    extends PreparedStatementMain {

    private static final String SERVICE = PreparedStatement.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbc.PreparedStatement"};

    // The constructor method:
    public PreparedStatement(Connection connection,
                             String sql)
        throws java.sql.SQLException {
        super(SERVICE, SERVICES, connection, sql);
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
        System.out.println("sdbc.PreparedStatement() 1: '" + sql + "'");
    }

    @Override
    protected Connection getConnectionInternal() {
        return (Connection) mConnection;
    }

    @Override
    public XResultSet getResultSet()
        throws SQLException {
        java.sql.ResultSet rs = getJdbcResultSet();
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATE_RESULTSET);
        ResultSet result = new ResultSet(getConnectionInternal(), rs, this);
        String services = String.join(", ", result.getSupportedServiceNames());
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATED_RESULTSET_ID,
                           services, result.getLogger().getObjectId());
        return result;
    }

    protected java.sql.ResultSet getGeneratedValues(ConfigSQL config, java.sql.Statement statement)
        throws SQLException {
        return GeneratedKeys.getGeneratedResult(config, statement, mQuery);
    }

}
