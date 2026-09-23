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

import java.util.HashMap;
import java.util.Map;

import com.sun.star.container.XNameAccess;
import com.sun.star.sdbcx.XColumnsSupplier;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;


public final class KeyDescriptor
    extends Descriptor
    implements XColumnsSupplier {

    private static final String SERVICE = KeyDescriptor.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.KeyDescriptor"};

    private KeyColumnDescriptorContainer mColumns = null;

    private int mType;
    private String mReferencedTable = "";
    private int mUpdateRule;
    private int mDeleteRule;


    // The constructor method:
    public KeyDescriptor(boolean sensitive) {
        super(SERVICE, SERVICES, sensitive);
        mColumns = new KeyColumnDescriptorContainer(this, isCaseSensitive());
        registerProperties();
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();

        properties.put(PropertyID.DELETERULE,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mDeleteRule;
                },
                value -> {
                    mDeleteRule = (int) value;
                }));

        properties.put(PropertyID.REFERENCEDTABLE,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mReferencedTable;
                },
                value -> {
                    mReferencedTable = (String) value;
                }));

        properties.put(PropertyID.TYPE,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mType;
                },
                value -> {
                    mType = (int) value;
                }));

        properties.put(PropertyID.UPDATERULE,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mUpdateRule;
                },
                value -> {
                    mUpdateRule = (int) value;
                }));

        super.registerProperties(properties);
    }


    // com.sun.star.sdbcx.XColumnsSupplier:
    @Override
    public XNameAccess getColumns() {
        return mColumns;
    }


}
