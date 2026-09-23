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
package io.github.prrvchr.uno.helper;

import java.util.Arrays;

import com.sun.star.container.XNameAccess;
import com.sun.star.lib.uno.helper.WeakBase;
import com.sun.star.sdbc.DataType;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.XArray;
import com.sun.star.sdbc.XResultSet;


public class Array
    extends WeakBase
    implements XArray {

    private Object[] mArray = null;
    private String mType = null;

    // The constructor method:
    public Array(java.sql.Array array)
        throws SQLException {
        try {
            mArray = (Object[]) array.getArray();
            mType = array.getBaseTypeName();
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
        
    }
    public Array(Object[] array,
                 String type) {
        mArray = array;
        mType = type;
    }

    @Override
    public Object[] getArray(XNameAccess map)
        throws SQLException {
        return mArray;
    }

    @Override
    public Object[] getArrayAtIndex(int index, int count, XNameAccess map)
        throws SQLException {
        return Arrays.copyOfRange(mArray, index, index + count);
    }

    @Override
    public int getBaseType()
        throws SQLException {
        try {
            return UnoHelper.getConstantValue(DataType.class, mType);
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public String getBaseTypeName()
        throws SQLException {
        return mType;
    }

    @Override
    public XResultSet getResultSet(XNameAccess map)
        throws SQLException {
        return null;
    }

    @Override
    public XResultSet getResultSetAtIndex(int index, int count, XNameAccess map)
        throws SQLException {
        return null;
    }

}