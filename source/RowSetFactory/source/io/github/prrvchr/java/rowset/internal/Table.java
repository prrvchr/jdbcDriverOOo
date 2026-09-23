/*
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-25 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   Permission is hereby granted, free of charge, to any person obtaining            ║
║   a copy of this software and associated documentation files (the "Software"),     ║
║   to deal in the Software without restriction, including without limitation        ║
║   the rights to use, copy, modify, merge, publish, distribute, sublicense,         ║
║   and/or sell copies of the Software, and to permit persons to whom the Software   ║
║   is furnished to do so, subject to the following conditions:                      ║
║                                                                                    ║
║   The above copyright notice and this permission notice shall be included in       ║
║   all copies or substantial portions of the Software.                              ║
║                                                                                    ║
║   THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND,                  ║
║   EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES                  ║
║   OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT.        ║
║   IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY             ║
║   CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT,             ║
║   TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE       ║
║   OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.                                    ║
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
