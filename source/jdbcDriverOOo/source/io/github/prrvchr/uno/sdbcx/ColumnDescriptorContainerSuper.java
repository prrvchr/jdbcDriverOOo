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


public abstract class ColumnDescriptorContainerSuper<T extends ColumnDescriptorSuper>
    extends DescriptorContainer<T> {

    protected TableBase mTable;

    // The constructor method:
    public ColumnDescriptorContainerSuper(TableBase table,
                                          boolean sensitive) {
        super(table, sensitive);
        mTable = table;
    }

}
