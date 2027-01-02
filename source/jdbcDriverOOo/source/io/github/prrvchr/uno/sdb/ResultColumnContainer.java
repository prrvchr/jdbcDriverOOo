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
package io.github.prrvchr.uno.sdb;


import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import io.github.prrvchr.uno.sdbcx.ContainerBase;


public final class ResultColumnContainer
    extends ContainerBase<ResultColumn> {
    private static final String SERVICE = ResultColumnContainer.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.Container"};

    private static final int COLUMN_NAME = 2;
    private static final int REMARKS = 12;
    private static final int COLUMN_DEF = 13;

    private DatabaseMetaData mDbMetaData;
    private ResultSetMetaData mRsMetaData;

    // The constructor method:
    protected ResultColumnContainer(Object lock,
                                    DatabaseMetaData dbMetadata,
                                    ResultSetMetaData rsMetadata,
                                    boolean sensitive) {
        super(SERVICE, SERVICES, lock, sensitive, getColumnNames(rsMetadata));
        mDbMetaData = dbMetadata;
        mRsMetaData = rsMetadata;
    }

    private static String[] getColumnNames(ResultSetMetaData metadata) {
        List<String> names = new ArrayList<>();
        try {
            int count = metadata.getColumnCount();
            for (int i = 1; i <= count; i++) {
                names.add(metadata.getColumnName(i));
            }
        } catch (SQLException e) { }
        return names.toArray(new String[0]);
    }

    @Override
    protected ResultColumn createElement(int index)
        throws SQLException {
        int i = index + 1;
        String catalog = mRsMetaData.getCatalogName(i);
        String schema = mRsMetaData.getSchemaName(i);
        String table = mRsMetaData.getTableName(i);
        String name = mRsMetaData.getColumnName(i);
        String typeName = mRsMetaData.getColumnTypeName(i);
        boolean autoincrement = mRsMetaData.isAutoIncrement(i);
        boolean currency = mRsMetaData.isCurrency(i);
        int type = mRsMetaData.getColumnType(i);
        int precision = mRsMetaData.getPrecision(i);
        int scale = mRsMetaData.getScale(i);
        int nullable = mRsMetaData.isNullable(i);
        String description = "";
        String defaultValue = "";
        try (ResultSet rs = mDbMetaData.getColumns(catalog, schema, table, name)) {
            if (rs.next()) {
                description = rs.getString(REMARKS);
                if (rs.wasNull()) {
                    description = "";
                }
                defaultValue = rs.getString(COLUMN_DEF);
                if (rs.wasNull()) {
                    defaultValue = "";
                }
            }
        }
        boolean rowversion = false;
        try (ResultSet rs = mDbMetaData.getVersionColumns(catalog, schema, table)) {
            while (rs.next()) {
                if (name.equals(rs.getString(COLUMN_NAME))) {
                    rowversion = true;
                    break;
                }
            }
        }
        return new ResultColumn(mRsMetaData, i, catalog, schema, table,
                                isCaseSensitive(), name, typeName, defaultValue,
                                description, nullable, precision, scale, type,
                                autoincrement, rowversion, currency);
    }

    @Override
    protected void broadcastRefreshed() {
        // no ops for a read only container
    }

}
