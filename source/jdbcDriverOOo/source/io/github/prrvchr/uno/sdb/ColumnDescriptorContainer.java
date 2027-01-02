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

import com.sun.star.beans.XPropertySet;

import io.github.prrvchr.uno.sdbcx.ColumnDescriptorContainerSuper;
import io.github.prrvchr.uno.sdbcx.TableDescriptorSuper;


public final class ColumnDescriptorContainer
    extends ColumnDescriptorContainerSuper<ColumnDescriptor> {

    // The constructor method:
    public ColumnDescriptorContainer(TableDescriptorSuper table,
                                     boolean sensitive) {
        super(table, sensitive);
    }

    @Override
    protected ColumnDescriptor appendElement(XPropertySet descriptor)
        throws java.sql.SQLException {
        return (ColumnDescriptor) cloneDescriptor(descriptor);
    }

    @Override
    protected XPropertySet createDescriptor() {
        return new ColumnDescriptor(getTable(), isCaseSensitive());
    }

    private TableDescriptor getTable() {
        return (TableDescriptor) mTable;
    }
    
}
