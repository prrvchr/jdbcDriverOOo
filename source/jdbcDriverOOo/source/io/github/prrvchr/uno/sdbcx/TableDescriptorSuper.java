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

import com.sun.star.container.XIndexAccess;
import com.sun.star.container.XNameAccess;
import com.sun.star.sdbcx.XKeysSupplier;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;

import com.sun.star.sdbcx.XColumnsSupplier;


public abstract class TableDescriptorSuper
    extends TableBase
    implements XColumnsSupplier,
               XKeysSupplier {

    protected ColumnDescriptorContainerSuper<?> mColumns;
    private KeyDescriptorContainer mKeys;
    private String mDescription = "";
    private String mType = "TABLE";

    // The constructor method:
    public TableDescriptorSuper(String service,
                                String[] services,
                                boolean sensitive) {
        super(service, services, sensitive);
        mKeys = new KeyDescriptorContainer(this, sensitive);
    }

    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {

        properties.put(PropertyID.DESCRIPTION,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mDescription;
                },
                value -> {
                    mDescription = (String) value;
                }));

        properties.put(PropertyID.TYPE,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mType;
                },
                value -> {
                    mType = (String) value;
                }));

        super.registerProperties(properties);
    }


    // com.sun.star.sdbcx.XColumnsSupplier:
    @Override
    public XNameAccess getColumns() {
        return mColumns;
    }


    // com.sun.star.sdbcx.XKeysSupplier:
    @Override
    public XIndexAccess getKeys() {
        return mKeys;
    }

}
