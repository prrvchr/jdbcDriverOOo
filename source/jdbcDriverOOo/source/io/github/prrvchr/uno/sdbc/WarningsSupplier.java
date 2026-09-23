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

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.Wrapper;

import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.SQLWarning;
import com.sun.star.uno.Any;
import com.sun.star.uno.XInterface;

import io.github.prrvchr.uno.helper.UnoHelper;


public final class WarningsSupplier {

    public static void clearWarnings(final Wrapper wrapper,
                                     final XInterface component)
        throws SQLException {
        // XXX: Statement performs lazy loading and the wrapper can be null!!!
        if (wrapper != null) {
            try {
                if (wrapper.isWrapperFor(ResultSet.class)) {
                    wrapper.unwrap(ResultSet.class).clearWarnings();
                } else if (wrapper.isWrapperFor(CallableStatement.class)) {
                    wrapper.unwrap(CallableStatement.class).clearWarnings();
                } else if (wrapper.isWrapperFor(PreparedStatement.class)) {
                    wrapper.unwrap(PreparedStatement.class).clearWarnings();
                } else if (wrapper.isWrapperFor(Statement.class)) {
                    wrapper.unwrap(Statement.class).clearWarnings();
                } else if (wrapper.isWrapperFor(Connection.class)) {
                    wrapper.unwrap(Connection.class).clearWarnings();
                }
            } catch (java.sql.SQLException e) {
                throw UnoHelper.getSQLException(e, component);
            }
        }
    }

    public static Object getWarnings(final Wrapper wrapper,
                                     final java.sql.SQLWarning w,
                                     final XInterface component)
        throws SQLException {
        Object warning = Any.VOID;
        try {
            java.sql.SQLWarning w1 = getWrappedWarnings(wrapper);
            if (w1 != null) {
                w.setNextWarning(w1);
            }
            warning = getWarnings(w, component);
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, component);
        }
        return warning;
    }

    public static Object getWarnings(final Wrapper wrapper,
                                     final XInterface component)
        throws SQLException {
        Object warning = Any.VOID;
        try {
            java.sql.SQLWarning w = getWrappedWarnings(wrapper);
            if (w != null) {
                warning = getWarnings(w, component);
            }
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, component);
        }
        return warning;
    }

    private static SQLWarning getWarnings(final java.sql.SQLWarning w,
                                          final XInterface component) {
        SQLWarning warning;
        String msg = w.getLocalizedMessage();
        if (msg != null) {
            warning = new SQLWarning(msg);
        } else {
            warning = new SQLWarning();
        }
        if (component != null) {
            warning.Context = component;
        }
        String state = w.getSQLState();
        if (state != null) {
            warning.SQLState = w.getSQLState();
        }
        warning.ErrorCode = w.getErrorCode();
        if (w.getNextWarning() != null) {
            warning.NextException = getWarnings(w.getNextWarning(), component);
        }
        return warning;
    }

    private static java.sql.SQLWarning getWrappedWarnings(final Wrapper wrapper)
        throws java.sql.SQLException {
        java.sql.SQLWarning warning = null;
        // XXX: Statement performs lazy loading and the wrapper can be null!!!
        if (wrapper != null) {
            if (wrapper.isWrapperFor(ResultSet.class)) {
                warning = wrapper.unwrap(ResultSet.class).getWarnings();
            } else if (wrapper.isWrapperFor(CallableStatement.class)) {
                warning = wrapper.unwrap(CallableStatement.class).getWarnings();
            } else if (wrapper.isWrapperFor(PreparedStatement.class)) {
                warning = wrapper.unwrap(PreparedStatement.class).getWarnings();
            } else if (wrapper.isWrapperFor(Statement.class)) {
                warning = wrapper.unwrap(Statement.class).getWarnings();
            } else if (wrapper.isWrapperFor(Connection.class)) {
                warning = wrapper.unwrap(Connection.class).getWarnings();
            }
        }
        return warning;
    }

}
