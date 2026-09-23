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


public final class KeyColumnDescriptorContainer
    extends DescriptorContainer<KeyColumnDescriptor> {

    // The constructor method:
    public KeyColumnDescriptorContainer(Object lock,
                                        boolean sensitive) {
        super(lock, sensitive);
    }

    @Override
    protected XPropertySet createDescriptor() {
        return new KeyColumnDescriptor(isCaseSensitive());
    }

    @Override
    protected KeyColumnDescriptor appendElement(XPropertySet descriptor)
        throws java.sql.SQLException {
        return (KeyColumnDescriptor) cloneDescriptor(descriptor);
    }


}
