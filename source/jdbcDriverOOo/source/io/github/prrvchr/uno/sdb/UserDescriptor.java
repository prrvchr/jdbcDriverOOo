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
package io.github.prrvchr.uno.sdb;

import java.util.HashMap;
import java.util.Map;

import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.sdbcx.Descriptor;


public final class UserDescriptor
    extends Descriptor {

    private static final String SERVICE = UserDescriptor.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.UserDescriptor"};

    private String mPassword = "";

    // The constructor method:
    public UserDescriptor(boolean sensitive) {
        super(SERVICE, SERVICES, sensitive);
        registerProperties();
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();

        properties.put(PropertyID.PASSWORD,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mPassword;
                },
                value -> {
                    mPassword = (String) value;
                }));

        super.registerProperties(properties);
    }

}
