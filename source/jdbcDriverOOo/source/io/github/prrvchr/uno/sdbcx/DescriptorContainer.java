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


import io.github.prrvchr.uno.driver.helper.StandardSQLState;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.helper.SharedResources;


public abstract class DescriptorContainer<T extends Descriptor>
    extends ContainerMain<T> {
    private static final String SERVICE = DescriptorContainer.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.Container"};

    // The constructor method:
    public DescriptorContainer(Object lock,
                               boolean sensitive) {
        super(SERVICE, SERVICES, lock, sensitive);
    }

    @Override
    protected T createElement(String name)
        throws java.sql.SQLException {
        // This should never be called. DescriptorContainer always starts off empty,
        // and only grows as a result of appending.
        String error = SharedResources.getInstance().getResource(Resources.STR_CREATE_ELEMENT_ERROR);
        throw new java.sql.SQLException(error, StandardSQLState.SQL_FUNCTION_SEQUENCE_ERROR.text());
    }
    
    @Override
    protected void removeDataBaseElement(int index,
                                         String name)
        throws java.sql.SQLException {
    }
    
    @Override
    protected void refreshInternal() {
    }

}
