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

import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;


public final class IndexColumnDescriptor
    extends Descriptor {

    private static final String SERVICE = IndexColumnDescriptor.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.IndexColumnDescriptor"};

    private boolean mIsAscending = true;


    // The constructor method:
    public IndexColumnDescriptor(boolean sensitive) {
        super(SERVICE, SERVICES, sensitive);
        registerProperties();
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();

        properties.put(PropertyID.ISASCENDING,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    return mIsAscending;
                },
                value -> {
                    mIsAscending = (boolean) value;
                }));

        super.registerProperties(properties);
    }

}
