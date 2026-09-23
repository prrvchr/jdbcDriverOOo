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

import com.sun.star.sdbcx.XColumnsSupplier;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;


public final class IndexDescriptor
    extends Descriptor
    implements XColumnsSupplier {

    private static final String SERVICE = IndexDescriptor.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.IndexDescriptor"};

    private IndexColumnDescriptorContainer mColumns;

    private String mCatalog = "";
    private boolean mIsUnique;
    private boolean mIsClustered;

    // The constructor method:
    public IndexDescriptor(boolean sensitive) {
        super(SERVICE, SERVICES, sensitive);
        mColumns = new IndexColumnDescriptorContainer(this, isCaseSensitive());
        registerProperties();
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();

        properties.put(PropertyID.CATALOG,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mCatalog;
                },
                value -> {
                    mCatalog = (String) value;
                }));

        properties.put(PropertyID.ISCLUSTERED,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    return mIsClustered;
                },
                value -> {
                    mIsClustered = (boolean) value;
                }));

        properties.put(PropertyID.ISUNIQUE,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    return mIsUnique;
                },
                value -> {
                    mIsUnique = (boolean) value;
                }));

        super.registerProperties(properties);
    }

    // com.sun.star.sdbcx.XColumnsSupplier:
    @Override
    public IndexColumnDescriptorContainer getColumns() {
        return mColumns;
    }

}
