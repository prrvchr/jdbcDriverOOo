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

public abstract class ColumnDescriptorSuper
    extends ColumnDescriptorBase {

    protected String mAutoIncrementCreation = "";
    private TableBase mTable;

    // The constructor method:
    public ColumnDescriptorSuper(final String service,
                                 final String[] services,
                                 final TableBase table,
                                 final boolean sensitive) {
        super(service, services, sensitive);
        mTable = table;
    }

    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {
        short readonly = PropertyAttribute.READONLY;

        // FIXME: Although these properties are not in the UNO API, they are claimed by
        // FIXME: LibreOffice/Base and necessary to obtain tables whose contents can be edited in Base
        properties.put(PropertyID.CATALOGNAME,
            new PropertyWrapper(Type.STRING, readonly,
                () -> {
                    return mTable.getCatalogName();
                },
                null));

        properties.put(PropertyID.SCHEMANAME,
            new PropertyWrapper(Type.STRING, readonly,
                () -> {
                    return mTable.getSchemaName();
                },
                null));

        properties.put(PropertyID.TABLENAME,
            new PropertyWrapper(Type.STRING, readonly,
                () -> {
                    return mTable.getName();
                },
                null));

        properties.put(PropertyID.AUTOINCREMENTCREATION,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mAutoIncrementCreation;
                },
                value -> {
                    mAutoIncrementCreation = (String) value;
                }));

        super.registerProperties(properties);
    }

}
