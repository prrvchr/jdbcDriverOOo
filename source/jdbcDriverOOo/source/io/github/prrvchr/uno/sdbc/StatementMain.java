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

import java.util.Map;

import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.XBatchExecution;
import com.sun.star.sdbc.XConnection;
import com.sun.star.sdbc.XResultSet;
import com.sun.star.sdbc.XStatement;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.helper.QueryHelper;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.helper.UnoHelper;


public abstract class StatementMain
    extends StatementBase
    implements XBatchExecution,
               XStatement {

    private boolean mEscapeProcessing = true;

    // The constructor method:
    public StatementMain(String service,
                        String[] services,
                        ConnectionBase connection) {
        super(service, services, connection);
    }

    @Override
    protected java.sql.ResultSet getJdbcResultSet()
        throws SQLException {
        try {
            mParsed = false;
            return getJdbcStatement().executeQuery(mQuery.getQuery());
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {

        properties.put(PropertyID.ESCAPEPROCESSING,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    return getEscapeProcessing();
                },
                value -> {
                    setEscapeProcessing((boolean) value);
                }));

        super.registerProperties(properties);
    }

    @Override
    protected java.sql.Statement setStatement(java.sql.Statement statement)
        throws java.sql.SQLException {
        statement.setEscapeProcessing(mEscapeProcessing);
        return super.setStatement(statement);
    }

    @Override
    protected java.sql.Statement getJdbcStatement()
        throws java.sql.SQLException {
        checkDisposed();
        if (mStatement == null) {
            java.sql.Statement statement;
            if (mResultSetType != java.sql.ResultSet.TYPE_FORWARD_ONLY ||
                mResultSetConcurrency != java.sql.ResultSet.CONCUR_READ_ONLY) {
                statement = mConnection.getProvider().getConnection().createStatement(mResultSetType,
                                                                                      mResultSetConcurrency);
            } else {
                statement = mConnection.getProvider().getConnection().createStatement();
            }
            mStatement = setStatement(statement);
        }
        return mStatement;
    }

    // com.sun.star.sdbc.XBatchExecution
    @Override
    public void addBatch(String sql)
        throws SQLException {
        try {
            mQuery = new QueryHelper(mConnection.getProvider(), sql);
            getJdbcStatement().addBatch(sql);
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public void clearBatch()
        throws SQLException {
        if (mQuery != null) {
            try {
                getJdbcStatement().clearBatch();
            } catch (java.sql.SQLException e) {
                throw UnoHelper.getSQLException(e, this);
            }
        }
    }

    @Override
    public int[] executeBatch()
        throws SQLException {
        int[] batch = new int[0];
        if (mQuery != null) {
            try {
                batch = getJdbcStatement().executeBatch();
            } catch (java.sql.SQLException e) {
                throw UnoHelper.getSQLException(e, this);
            }
        }
        return batch;
    }


    // com.sun.star.sdbc.XStatement:
    @Override
    public boolean execute(String sql)
        throws SQLException {
        try {
            getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_STATEMENT_EXECUTE, sql);
            mQuery = new QueryHelper(mConnection.getProvider(), sql);
            return getJdbcStatement().execute(sql);
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public XResultSet executeQuery(String sql)
        throws SQLException {
        try {
            getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_STATEMENT_EXECUTE_QUERY, sql);
            mQuery = new QueryHelper(mConnection.getProvider(), sql);
            return getResultSet();
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public int executeUpdate(String sql)
        throws SQLException {
        try {
            getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_STATEMENT_EXECUTE_UPDATE, sql);
            mQuery = new QueryHelper(mConnection.getProvider(), sql);
            return getJdbcStatement().executeUpdate(sql);
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public XConnection getConnection()
        throws SQLException {
        return mConnection;
    }

    private synchronized void setEscapeProcessing(boolean value) {
        mEscapeProcessing = value;
        if (mStatement != null) {
            try {
                mStatement.setEscapeProcessing(value);
            } catch (java.sql.SQLException e) {
                // XXX Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
    private boolean getEscapeProcessing() {
        return mEscapeProcessing;
    }

}
