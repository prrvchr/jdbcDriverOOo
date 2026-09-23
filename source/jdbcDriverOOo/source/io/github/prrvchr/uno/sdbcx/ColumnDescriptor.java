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

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;

public final class ColumnDescriptor
    extends ColumnDescriptorSuper {
    private static final String SERVICE = ColumnDescriptor.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.ColumnDescriptor"};

    // The constructor method:
    public ColumnDescriptor(final TableBase table,
                            final boolean sensitive) {
        super(SERVICE, SERVICES, table, sensitive);
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
    }

}
