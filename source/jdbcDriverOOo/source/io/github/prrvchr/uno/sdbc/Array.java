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

import com.sun.star.container.XNameAccess;
import com.sun.star.lib.uno.helper.ComponentBase;
import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.XArray;
import com.sun.star.sdbc.XResultSet;

import io.github.prrvchr.uno.helper.UnoHelper;

public final class Array
    extends ComponentBase
    implements XArray {

    private final ConnectionBase mConnection;
    private final java.sql.Array mArray;

    // The constructor method:
    public Array(ConnectionBase connection,
                 java.sql.Array array) {
        mConnection = connection;
        mArray = array;
    }

    // com.sun.star.lang.XComponent
    @Override
    public void dispose() {
        try {
            mArray.free();
        } catch (java.sql.SQLException e) {
            mConnection.getLogger().log(LogLevel.WARNING, e.getMessage());
        }
    }


    // com.sun.star.sdbc.XArray
    @Override
    public Object[] getArray(XNameAccess map)
        throws SQLException {
        try {
            return (Object[]) mArray.getArray();
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public Object[] getArrayAtIndex(int index, int count, XNameAccess map)
        throws SQLException {
        try {
            return (Object[]) mArray.getArray(index, count);
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public int getBaseType()
        throws SQLException {
        try {
            return mConnection.getProvider().getDataType(mArray.getBaseType());
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public String getBaseTypeName()
        throws SQLException {
        try {
            return mArray.getBaseTypeName();
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public XResultSet getResultSet(XNameAccess map)
        throws SQLException {
        try {
            XResultSet resultset = null;
            java.sql.ResultSet result = mArray.getResultSet();
            if (result != null) {
                resultset = new ResultSet(mConnection, result);
            }
            return resultset;
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public XResultSet getResultSetAtIndex(int index, int count, XNameAccess map)
        throws SQLException {
        try {
            XResultSet resultset = null;
            java.sql.ResultSet result = mArray.getResultSet(index, count);
            if (result != null) {
                resultset = new ResultSet(mConnection, result);
            }
            return resultset;
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }


}
