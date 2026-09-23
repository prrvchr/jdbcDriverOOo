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

public final class IndexColumnDescriptorContainer
    extends DescriptorContainer<IndexColumnDescriptor> {

    // The constructor method:
    public IndexColumnDescriptorContainer(Object lock,
                                          boolean sensitive) {
        super(lock, sensitive);
    }

    @Override
    protected XPropertySet createDescriptor() {
        return new IndexColumnDescriptor(isCaseSensitive());
    }

    @Override
    protected IndexColumnDescriptor appendElement(XPropertySet descriptor)
        throws java.sql.SQLException {
        return (IndexColumnDescriptor) cloneDescriptor(descriptor);
    }


}
