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

import com.sun.star.beans.XPropertySet;

import io.github.prrvchr.uno.driver.provider.DBTools;


public final class KeyDescriptorContainer
    extends DescriptorContainer<KeyDescriptor> {

    // The constructor method:
    public KeyDescriptorContainer(Object lock,
                                  boolean sensitive) {
        super(lock, sensitive);
    }

    @Override
    protected XPropertySet createDescriptor() {
        return new KeyDescriptor(isCaseSensitive());
    }

    @Override
    protected KeyDescriptor appendElement(XPropertySet descriptor)
        throws java.sql.SQLException {
        XPropertySet newDescriptor = cloneDescriptor(descriptor);
        DBTools.cloneDescriptorColumns(descriptor, newDescriptor);
        return (KeyDescriptor) newDescriptor;
    }


}
