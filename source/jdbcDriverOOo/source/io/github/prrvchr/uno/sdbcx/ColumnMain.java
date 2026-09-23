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
package io.github.prrvchr.uno.sdbcx;

import java.util.Map;

import com.sun.star.beans.PropertyAttribute;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;


public abstract class ColumnMain
    extends ColumnBase {

    protected String mCatalogName;
    protected String mSchemaName;
    protected String mTableName;
    protected TableSuper mTable;

    // The constructor method:
    public ColumnMain(final String service,
                      final String[] services,
                      final String catalog,
                      final String schema,
                      final String table,
                      final boolean sensitive,
                      final String name,
                      final String typename,
                      final String defaultvalue,
                      final String description,
                      final int nullable,
                      final int precision,
                      final int scale,
                      final int type,
                      final boolean autoincrement,
                      final boolean rowversion,
                      final boolean currency) {
        this(service, services, sensitive, name, typename, defaultvalue, description,
             nullable, precision, scale, type, autoincrement, rowversion, currency);
        mCatalogName = catalog;
        mSchemaName = schema;
        mTableName = table;
    }

    public ColumnMain(final String service,
                      final String[] services,
                      final TableSuper table,
                      final boolean sensitive,
                      final String name,
                      final String typename,
                      final String defaultvalue,
                      final String description,
                      final int nullable,
                      final int precision,
                      final int scale,
                      final int type,
                      final boolean autoincrement,
                      final boolean rowversion,
                      final boolean currency) {
        this(service, services, sensitive, name, typename, defaultvalue, description,
             nullable, precision, scale, type, autoincrement, rowversion, currency);
        mTable = table;
    }

    private ColumnMain(final String service,
                       final String[] services,
                       final boolean sensitive,
                       final String name,
                       final String typename,
                       final String defaultvalue,
                       final String description,
                       final int nullable,
                       final int precision,
                       final int scale,
                       final int type,
                       final boolean autoincrement,
                       final boolean rowversion,
                       final boolean currency) {
        super(service, services, sensitive, name, typename, defaultvalue, description,
              nullable, precision, scale, type, autoincrement, rowversion, currency);
    }


    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {
        short readonly = PropertyAttribute.READONLY;

        // FIXME: Although these properties are not in the UNO API, they are claimed by
        // FIXME: LibreOffice/Base and necessary to obtain tables whose contents can be edited in Base
        properties.put(PropertyID.CATALOGNAME,
            new PropertyWrapper(Type.STRING, readonly,
                () -> {
                    String catalog;
                    if (mTable != null) {
                        catalog = mTable.getCatalogName();
                    } else {
                        catalog = mCatalogName;
                    }
                    return catalog;
                },
                null));

        properties.put(PropertyID.SCHEMANAME,
            new PropertyWrapper(Type.STRING, readonly,
                () -> {
                    String schema;
                    if (mTable != null) {
                        schema = mTable.getSchemaName();
                    } else {
                        schema = mSchemaName;
                    }
                    return schema;
                },
                null));

        properties.put(PropertyID.TABLENAME,
            new PropertyWrapper(Type.STRING, readonly,
                () -> {
                    String table;
                    if (mTable != null) {
                        table = mTable.getName();
                    } else {
                        table = mTableName;
                    }
                    return table;
                },
                null));

        super.registerProperties(properties);
    }

    protected TableSuper getTableInternal() {
        return mTable;
    }

}
