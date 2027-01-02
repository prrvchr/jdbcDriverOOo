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
package io.github.prrvchr.java.rowset.internal;

import java.sql.DatabaseMetaData;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Optional;


public record Table(Optional<String> catalog, Optional<String> schema, String name) {

    public Table(ResultSetMetaData md, int index)
        throws SQLException {
        this(Optional.ofNullable(md.getCatalogName(index)).filter(s -> !s.isBlank()),
             Optional.ofNullable(md.getSchemaName(index)).filter(s -> !s.isBlank()),
             md.getTableName(index));
    }

    public static Table of(DatabaseMetaData dbmd, String tablename)
        throws SQLException {
        String catalog = null;
        String schema = null;
        String sep = dbmd.supportsCatalogsInDataManipulation() ? dbmd.getCatalogSeparator() : null;
        if (sep != null && !sep.isBlank()) {
            String[] parts = extractCatalog(tablename, sep, dbmd.isCatalogAtStart());
            catalog = parts[0];
            tablename = parts[1];
        }
        if (dbmd.supportsSchemasInDataManipulation()) {
            int index = tablename.indexOf('.');
            if (index != -1) {
                schema = tablename.substring(0, index);
                tablename = tablename.substring(index + 1);
            }
        }
        return new Table(Optional.ofNullable(catalog).filter(s -> !s.isBlank()),
                         Optional.ofNullable(schema).filter(s -> !s.isBlank()),
                         tablename);
    }

    private static String[] extractCatalog(String tablename, String sep, boolean atStart) {
        int index = atStart ? tablename.indexOf(sep) : tablename.lastIndexOf(sep);
        if (index == -1) {
            return new String[] { null, tablename };
        }
        return atStart ? new String[] { tablename.substring(0, index), tablename.substring(index + sep.length()) }
                       : new String[] { tablename.substring(index + sep.length()), tablename.substring(0, index) };
    }
}
