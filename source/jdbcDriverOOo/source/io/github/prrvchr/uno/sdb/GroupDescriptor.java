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

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.sdbcx.Descriptor;


public final class GroupDescriptor
    extends Descriptor {

    private static final String SERVICE = GroupDescriptor.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.GroupDescriptor"};

    // The constructor method:
    public GroupDescriptor(boolean sensitive) {
        super(SERVICE, SERVICES, sensitive);
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
    }

}
