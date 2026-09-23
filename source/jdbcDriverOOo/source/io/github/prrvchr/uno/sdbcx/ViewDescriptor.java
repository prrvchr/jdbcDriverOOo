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

public final class ViewDescriptor
    extends Descriptor {

    private static final String SERVICE = ViewDescriptor.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.ViewDescriptor"};

    protected String mCatalogName = "";
    protected String mSchemaName = "";
    protected String mCommand = "";
    protected int mCheckOption;

    // The constructor method:
    public ViewDescriptor(boolean sensitive) {
        super(SERVICE, SERVICES, sensitive);
        registerProperties();
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();

        properties.put(PropertyID.CATALOGNAME,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mCatalogName;
                },
                value -> {
                    mCatalogName = (String) value;
                }));

        properties.put(PropertyID.SCHEMANAME,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mSchemaName;
                },
                value -> {
                    mSchemaName = (String) value;
                }));

        properties.put(PropertyID.CHECKOPTION,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mCheckOption;
                },
                value -> {
                    mCheckOption = (int) value;
                }));

        properties.put(PropertyID.COMMAND,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mCommand;
                },
                value -> {
                    mCommand = (String) value;
                }));

        super.registerProperties(properties);
    }

}
