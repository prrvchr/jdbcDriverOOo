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

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Map;

import com.sun.star.logging.LogLevel;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.helper.QueryHelper;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.driver.provider.Resources;

public abstract class PreparedStatementMain
    extends PreparedStatementBase {

    protected boolean mUseBookmarks = false;

    // The constructor method:
    // XXX: Constructor called from methods:
    // XXX: - io.github.prrvchr.uno.sdbc.PreparedStatement()
    // XXX: - io.github.prrvchr.uno.sdbc.PreparedStatementSuper()
    public PreparedStatementMain(String service,
                                 String[] services,
                                 ConnectionBase connection,
                                 String sql)
        throws SQLException {
        super(service, services, connection);
        mQuery = new QueryHelper(connection.getProvider(), sql);
    }

    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {

        properties.put(PropertyID.USEBOOKMARKS,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_STATEMENT_USEBOOKMARKS,
                                       Boolean.toString(mUseBookmarks));
                    return mUseBookmarks;
                },
                value -> {
                    getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_STATEMENT_SET_USEBOOKMARKS,
                                       value.toString());
                    mUseBookmarks = (boolean) value;
                }));

        super.registerProperties(properties);
    }

    @Override
    protected PreparedStatement getJdbcStatement()
        throws SQLException {
        checkDisposed();
        if (mStatement == null) {
            PreparedStatement statement;
            String sql = mQuery.getQuery();
            if (mQuery.isInsertCommand()) {
                int option = mConnection.getProvider().getGeneratedKeysOption();
                statement = mConnection.getProvider().getConnection().prepareStatement(sql, option);
            } else if (mResultSetType != java.sql.ResultSet.TYPE_FORWARD_ONLY ||
                       mResultSetConcurrency != java.sql.ResultSet.CONCUR_READ_ONLY) {
                int holdability = java.sql.ResultSet.HOLD_CURSORS_OVER_COMMIT;
                //int holdability = java.sql.ResultSet.CLOSE_CURSORS_AT_COMMIT;
                statement = mConnection.getProvider().getConnection().prepareStatement(sql,
                                                                                        mResultSetType,
                                                                                        mResultSetConcurrency,
                                                                                        holdability);
            } else {
                statement = mConnection.getProvider().getConnection().prepareStatement(sql);
            }
            mStatement = setStatement(statement);
        }
        return (PreparedStatement) mStatement;
    }

}
