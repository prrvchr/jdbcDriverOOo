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


public final class IndexDescriptorContainer
    extends DescriptorContainer<IndexDescriptor> {

    // The constructor method:
    public IndexDescriptorContainer(Object lock,
                                    boolean sensitive) {
        super(lock, sensitive);
    }

    @Override
    protected XPropertySet createDescriptor() {
        return new IndexDescriptor(isCaseSensitive());
    }

    @Override
    protected IndexDescriptor appendElement(XPropertySet descriptor)
        throws java.sql.SQLException {
        XPropertySet newDescriptor = cloneDescriptor(descriptor);
        DBTools.cloneDescriptorColumns(descriptor, newDescriptor);
        return (IndexDescriptor) newDescriptor;
    }


}
