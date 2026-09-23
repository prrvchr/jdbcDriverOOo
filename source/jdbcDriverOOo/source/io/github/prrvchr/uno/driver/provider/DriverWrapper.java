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
package io.github.prrvchr.uno.driver.provider;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverPropertyInfo;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Properties;
import java.util.logging.Logger;


public class DriverWrapper implements Driver {
    private final Driver mDriver;

    // The constructor method:
    public DriverWrapper(Driver driver) {
        mDriver = driver;
    }

    // java.sql.Driver:
    @Override
    public boolean acceptsURL(String url)
        throws SQLException {
        Thread thread = Thread.currentThread();
        ClassLoader previous = thread.getContextClassLoader();
        try {
            thread.setContextClassLoader(mDriver.getClass().getClassLoader());
            return mDriver.acceptsURL(url);
        } finally {
            thread.setContextClassLoader(previous);
        }
    }

    @Override
    public Connection connect(String url, Properties properties)
        throws SQLException {
        Thread thread = Thread.currentThread();
        ClassLoader previous = thread.getContextClassLoader();
        try {
            thread.setContextClassLoader(mDriver.getClass().getClassLoader());
            return mDriver.connect(url, properties);
        } finally {
            thread.setContextClassLoader(previous);
        }
    }

    @Override
    public int getMajorVersion() {
        return mDriver.getMajorVersion();
    }

    @Override
    public int getMinorVersion() {
        return mDriver.getMinorVersion();
    }

    @Override
    public Logger getParentLogger()
        throws SQLFeatureNotSupportedException {
        return mDriver.getParentLogger();
    }

    @Override
    public DriverPropertyInfo[] getPropertyInfo(String url, Properties properties)
        throws SQLException {
        Thread thread = Thread.currentThread();
        ClassLoader previous = thread.getContextClassLoader();
        try {
            thread.setContextClassLoader(mDriver.getClass().getClassLoader());
            return mDriver.getPropertyInfo(url, properties);
        } finally {
            thread.setContextClassLoader(previous);
        }
    }

    @Override
    public boolean jdbcCompliant() {
        return mDriver.jdbcCompliant();
    }

}
