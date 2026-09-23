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

public final class TableDescriptor
    extends TableDescriptorSuper {
    private static final String SERVICE = TableDescriptor.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.TableDescriptor",
                                              "com.sun.star.sdbcx.Descriptor"};

    // The constructor method:
    public TableDescriptor(boolean sensitive) {
        super(SERVICE, SERVICES, sensitive);
        mColumns = new ColumnDescriptorContainer(this, sensitive);
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
        System.out.println("sdbcx.TableDescriptor()");
    }

}
