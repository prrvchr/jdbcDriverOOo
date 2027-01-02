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


import java.sql.SQLException;
import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.XPreparedStatement;
import com.sun.star.sdbc.XStatement;
import com.sun.star.uno.XComponentContext;

import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.provider.Provider;
import io.github.prrvchr.uno.driver.provider.Resources;


public final class Connection
    extends ConnectionBase {

    private static final String SERVICE = Connection.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbc.Connection"};

    // The constructor method:
    protected Connection(XComponentContext ctx,
                         Provider provider,
                         String url) {
        super(ctx, SERVICE, SERVICES, provider, url);
    }

    protected Provider getProvider() {
        return super.getProvider();
    }
    protected ConnectionLog getLogger() {
        return super.getLogger();
    }

    protected XStatement getStatement() {
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATE_STATEMENT);
        Statement statement = new Statement(this);
        getStatements().put(statement, statement);
        String services = String.join(", ", statement.getSupportedServiceNames());
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATED_STATEMENT_ID,
                           services, statement.getLogger().getObjectId());
        return statement;
    }

    protected XPreparedStatement getPreparedStatement(String sql) throws SQLException {
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_PREPARE_STATEMENT, sql);
        PreparedStatement statement = new PreparedStatement(this, sql);
        getStatements().put(statement, statement);
        String services = String.join(", ", statement.getSupportedServiceNames());
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_PREPARED_STATEMENT_ID,
                           services, statement.getLogger().getObjectId());
        return statement;
    }

    protected XPreparedStatement getCallableStatement(String sql) throws SQLException {
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_PREPARE_CALL, sql);
        CallableStatement statement = new CallableStatement(this, sql);
        getStatements().put(statement, statement);
        String services = String.join(", ", statement.getSupportedServiceNames());
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_PREPARED_CALL_ID,
                           services, statement.getLogger().getObjectId());
        return statement;
    }

}