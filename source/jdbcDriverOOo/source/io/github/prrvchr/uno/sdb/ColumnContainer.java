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

import java.util.List;

import com.sun.star.beans.XPropertySet;
import com.sun.star.container.ElementExistException;

import io.github.prrvchr.uno.driver.helper.ColumnHelper.ColumnDescription;
import io.github.prrvchr.uno.sdbcx.ColumnContainerBase;


public final class ColumnContainer
    extends ColumnContainerBase<Column> {
    private static final String SERVICE = ColumnContainer.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.Container"};

    // The constructor method:
    protected ColumnContainer(Table table,
                              boolean sensitive,
                              List<ColumnDescription> descriptions)
        throws ElementExistException {
        super(SERVICE, SERVICES, table, sensitive, descriptions);
    }

    @Override
    protected XPropertySet createDescriptor() {
        return new ColumnDescriptor(mTable, isCaseSensitive());
    }

    @Override
    protected Column getColumn(String name,
                               String typename,
                               String defaultvalue,
                               String description,
                               int nullable,
                               int precision,
                               int scale,
                               int type,
                               boolean autoincrement,
                               boolean rowversion,
                               boolean currency) {
        return new Column((Table) mTable, isCaseSensitive(), name, typename,
                           defaultvalue, description, nullable, precision, scale,
                           type, autoincrement, rowversion, currency);
    }

}
