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
/**************************************************************
 * 
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 * 
 *   http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 * 
 *************************************************************/
package io.github.prrvchr.uno.driver.helper;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import io.github.prrvchr.uno.driver.config.ParameterDDL;
import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedComponent;
import io.github.prrvchr.uno.driver.provider.DBTools;
import io.github.prrvchr.uno.driver.provider.Provider;
import io.github.prrvchr.uno.helper.UnoHelper;
import io.github.prrvchr.uno.sdbcx.ColumnContainerBase.ExtraColumnInfo;


public class ColumnHelper {

    public static class ColumnDescription {
        public String mColumnName;
        public int mType;
        public String mTypeName;
        public int mColumnSize;
        public int mDecimalDigits;
        public int mNullable;
        public String mRemarks;
        public String mDefaultValue;
        public int mOrdinalPosition;
    }

    public static List<ColumnDescription> readColumns(final Provider provider,
                                                      final NamedComponent table,
                                                      final boolean sensitive)
        throws java.sql.SQLException {
        List<ColumnDescription> descriptions = collectColumnDescriptions(provider, table, sensitive);
        sanitizeColumnDescriptions(provider, descriptions);
        List<ColumnDescription> columns = new ArrayList<>(descriptions);
        for (ColumnDescription description : descriptions) {
            columns.set(description.mOrdinalPosition - 1, description);
        }
        return columns;
    }

    private static List<ColumnDescription> collectColumnDescriptions(final Provider provider,
                                                                     final NamedComponent table,
                                                                     final boolean sensitive)
        throws java.sql.SQLException {
        List<ColumnDescription> columns = new ArrayList<>();

        try (java.sql.ResultSet result = provider.getConnection().getMetaData().getColumns(table.getCatalog(),
                                                                                           table.getSchema(),
                                                                                           table.getTable(),
                                                                                           "%")) {
            while (result.next()) {
                columns.add(getColumnDescription(provider, table, result, sensitive));
            }
        }
        return columns;
    }

    private static ColumnDescription getColumnDescription(final Provider provider,
                                                          final NamedComponent table,
                                                          final java.sql.ResultSet result,
                                                          final boolean sensitive)
        throws SQLException {

        ColumnDescription description = new ColumnDescription();
        setColumnDescription(provider, result, description);

        if (provider.getConfigDDL().hasColumnDescriptionQuery()) {
            setColumnDescription(provider, table, description, sensitive);
        }
        return description;
    }

    private static void setColumnDescription(final Provider provider,
                                             final java.sql.ResultSet result,
                                             final ColumnDescription description)
        throws SQLException {

        final int COLUMN_NAME = 4;
        final int DATA_TYPE = 5;
        final int TYPE_NAME = 6;
        final int COLUMN_SIZE = 7;
        final int DECIMAL_DIGITS = 9;
        final int NULLABLE = 11;
        final int REMARKS = 12;
        final int COLUMN_DEF = 13;
        final int ORDINAL_POSITION = 17;

        String svalue = result.getString(COLUMN_NAME);
        if (result.wasNull()) {
            description.mColumnName = "";
        } else {
            description.mColumnName = svalue;
        }

        int ivalue = result.getInt(DATA_TYPE);
        if (result.wasNull()) {
            description.mType = provider.getDataType(0);
        } else {
            description.mType = provider.getDataType(ivalue);
        }

        svalue = result.getString(TYPE_NAME);
        if (result.wasNull()) {
            description.mTypeName = "";
        } else {
            description.mTypeName = svalue;
        }

        ivalue = result.getInt(COLUMN_SIZE);
        if (result.wasNull()) {
            description.mColumnSize = 0;
        } else {
            description.mColumnSize = ivalue;
        }

        ivalue = result.getInt(DECIMAL_DIGITS);
        if (result.wasNull()) {
            description.mDecimalDigits = 0;
        } else {
            description.mDecimalDigits = ivalue;
        }

        description.mNullable = result.getInt(NULLABLE);

        svalue = result.getString(REMARKS);
        if (result.wasNull()) {
            description.mRemarks = "";
        } else {
            description.mRemarks = svalue;
        }

        svalue = result.getString(COLUMN_DEF);
        if (result.wasNull()) {
            description.mDefaultValue = "";
        } else {
            description.mDefaultValue = svalue;
        }

        description.mOrdinalPosition = result.getInt(ORDINAL_POSITION);
    }

    private static void setColumnDescription(final Provider provider,
                                             final NamedComponent table,
                                             final ColumnDescription description,
                                             final boolean sensitive)
        throws SQLException {
        String remark = null;
        ComposeRule rule = ComposeRule.InTableDefinitions;
        Map<String, Object> arguments = ParameterDDL.getColumnDescription(provider.getNamedSupport(rule),
                                                                          table, description.mColumnName, sensitive);
        String query = provider.getConfigDDL().getColumnDescriptionQuery(arguments);
        try (PreparedStatement stmt = provider.getConnection().prepareStatement(query);
             ResultSet result = stmt.executeQuery()) {
            if (result.next()) {
                remark = result.getString(1);
                if (!result.wasNull()) {
                    description.mRemarks = remark;
                }
            }
        }
    }

    private static void sanitizeColumnDescriptions(Provider provider,
                                                   List<ColumnDescription> descriptions) {
        if (descriptions.isEmpty()) {
            return;
        }
        Set<Integer> ordinals = new TreeSet<Integer>();
        int max = Integer.MIN_VALUE;
        for (ColumnDescription description : descriptions) {
            ordinals.add(description.mOrdinalPosition);
            if (max < description.mOrdinalPosition) {
                max = description.mOrdinalPosition;
            }
        }
        // we need to have as many different ordinals as we have different columns
        boolean hasduplicates = ordinals.size() != descriptions.size();
        // and it needs to be a continuous range
        boolean hasgaps = (max - ordinals.iterator().next() + 1) != descriptions.size();
        // if that's not the case, normalize it
        UnoHelper.ensure(!hasduplicates && !hasgaps, "database provided invalid ORDINAL_POSITION values!",
                         provider.getLogger());
        // what's left is that the range might not be from 1 to <column count>, but for instance
        // 0 to <column count>-1.
        int offset = ordinals.iterator().next() - 1;
        for (ColumnDescription description : descriptions) {
            description.mOrdinalPosition -= offset;
        }
    }


    /** collects the information about auto increment, currency and data type for the given column name.
     * The column must be quoted, * is also valid.
     * @param provider
     *     The connection.
     * @param composedName
     *    The quoted table name. ccc.sss.ttt
     * @param columnName
     *    The name of the column, or *
     * @return
     *    The information about the column(s).
     */
    public static Map<String, ExtraColumnInfo> collectColumnInformation(Provider provider,
                                                                        String composedName,
                                                                        String columnName)
        throws java.sql.SQLException {
        Map<String, ExtraColumnInfo> columns = new TreeMap<>();
        String command = provider.getConfigSQL().getResultSetMetaDataQuery();
        String sql = DBTools.formatSQLQuery(command, columnName, composedName);
        try (java.sql.Statement statement = provider.getConnection().createStatement()) {
            statement.setEscapeProcessing(false);
            try (java.sql.ResultSet result = statement.executeQuery(sql)) {
                java.sql.ResultSetMetaData metadata = result.getMetaData();
                int count = metadata.getColumnCount();
                UnoHelper.ensure(count > 0, "resultset has empty metadata", provider.getLogger());
                for (int i = 1; i <= count; i++) {
                    String newColumnName = metadata.getColumnName(i);
                    ExtraColumnInfo columnInfo = new ExtraColumnInfo();
                    columnInfo.mIsAutoIncrement = metadata.isAutoIncrement(i);
                    boolean iscurrency = metadata.isCurrency(i);
                    if (provider.getConfigSQL().isIgnoreCurrencyEnabled()) {
                        iscurrency = false;
                    }
                    columnInfo.mIsCurrency = iscurrency;
                    columnInfo.mDataType = provider.getDataType(metadata.getColumnType(i));
                    columns.put(newColumnName, columnInfo);
                }
            }
        }
        return columns;
    }

}
