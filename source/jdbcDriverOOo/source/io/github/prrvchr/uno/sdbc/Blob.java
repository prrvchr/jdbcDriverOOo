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

import com.sun.star.io.XInputStream;
import com.sun.star.lib.uno.adapter.InputStreamToXInputStreamAdapter;
import com.sun.star.lib.uno.helper.ComponentBase;
import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.XBlob;

import io.github.prrvchr.uno.helper.UnoHelper;


public final class Blob
    extends ComponentBase
    implements XBlob {

    private final ConnectionBase mConnection;
    private java.sql.Blob mBlob;

    // The constructor method:
    public Blob(ConnectionBase connection,
                java.sql.Blob blob) {
        mConnection = connection;
        mBlob = blob;
    }

    // com.sun.star.lang.XComponent
    @Override
    public void dispose() {
        try {
            mBlob.free();
        } catch (java.sql.SQLException e) {
            mConnection.getLogger().log(LogLevel.WARNING, e.getMessage());
        }
    }

    // com.sun.star.sdbc.XBlob:
    @Override
    public XInputStream getBinaryStream()
        throws SQLException {
        try {
            return new InputStreamToXInputStreamAdapter(mBlob.getBinaryStream());
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public byte[] getBytes(long position, int length)
        throws SQLException {
        try {
            return mBlob.getBytes(position, length);
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public long length()
        throws SQLException {
        try {
            return mBlob.length();
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public long position(byte[] pattern, long start)
        throws SQLException {
        try {
            return mBlob.position(pattern, start);
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    public long positionOfBlob(XBlob blob, long start)
        throws SQLException {
        long position = 0;
        int lenght = (int) blob.length();
        return position(blob.getBytes(position, lenght), start);
    }


}
