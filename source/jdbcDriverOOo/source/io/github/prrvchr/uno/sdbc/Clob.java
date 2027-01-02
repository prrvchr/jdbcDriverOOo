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

import java.io.Reader;

import com.sun.star.io.XInputStream;
import com.sun.star.lib.uno.adapter.InputStreamToXInputStreamAdapter;
import com.sun.star.lib.uno.helper.ComponentBase;
import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.XClob;

import io.github.prrvchr.uno.driver.provider.ReaderInputStream;
import io.github.prrvchr.uno.helper.UnoHelper;


public final class Clob
    extends ComponentBase
    implements XClob {

    private final ConnectionBase mConnection;
    private java.sql.Clob mClob;

    // The constructor method:
    public Clob(ConnectionBase connection,
                java.sql.Clob clob) {
        mConnection = connection;
        mClob = clob;
    }

    // com.sun.star.lang.XComponent
    @Override
    public void dispose() {
        try {
            mClob.free();
        } catch (java.sql.SQLException e) {
            mConnection.getLogger().log(LogLevel.WARNING, e.getMessage());
        }
    }

    // com.sun.star.sdbc.XClob:
    @Override
    public XInputStream getCharacterStream()
        throws SQLException {
        try {
            XInputStream input = null;
            Reader reader = mClob.getCharacterStream();
            if (reader != null) {
                input = new InputStreamToXInputStreamAdapter(new ReaderInputStream(reader));
            }
            return input;
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e);
        }
    }

    @Override
    public String getSubString(long position, int lenght)
        throws SQLException {
        try {
            return mClob.getSubString(position, lenght);
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e);
        }
    }

    @Override
    public long length()
        throws SQLException {
        try {
            return mClob.length();
        } catch (java.sql.SQLException e) {
            throw new SQLException(e.getMessage());
        }
    }

    @Override
    public long position(String str, int start)
        throws SQLException {
        try {
            return mClob.position(str, start);
        } catch (java.sql.SQLException e) {
            throw new SQLException(e.getMessage());
        }
    }

    @Override
    public long positionOfClob(XClob clob, long start)
        throws SQLException {
        long position = 0;
        int lenght = (int) clob.length();
        return position(getSubString(position, lenght), (int) start);
    }


}
