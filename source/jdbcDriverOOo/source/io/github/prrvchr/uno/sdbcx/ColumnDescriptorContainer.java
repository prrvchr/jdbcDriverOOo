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


public final class ColumnDescriptorContainer
    extends ColumnDescriptorContainerSuper<ColumnDescriptor> {

    // The constructor method:
    public ColumnDescriptorContainer(TableDescriptorSuper table,
                                     boolean sensitive) {
        super(table, sensitive);
        System.out.println("sdbcx.ColumnDescriptorContainer() ***************************************************");
    }

    @Override
    protected ColumnDescriptor appendElement(XPropertySet descriptor)
        throws java.sql.SQLException {
        return (ColumnDescriptor) cloneDescriptor(descriptor);
    }

    @Override
    protected XPropertySet createDescriptor() {
        System.out.println("sdbcx.ColumnDescriptorContainer._createDescriptor()");
        return new ColumnDescriptor(mTable, isCaseSensitive());
    }


}
