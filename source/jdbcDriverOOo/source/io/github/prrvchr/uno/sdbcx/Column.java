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

import com.sun.star.beans.XPropertySet;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.helper.UnoHelper;

public final class Column
    extends ColumnSuper {
    private static final String SERVICE = Column.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.Column"};

    // The constructor method:
    public Column(final ConnectionSuper connection,
                  final TableSuper table,
                  final boolean sensitive,
                  final String name,
                  final String typename,
                  final String defaultvalue,
                  final String description,
                  final int nullable,
                  final int precision,
                  final int scale,
                  final int type,
                  final boolean autoincrement,
                  final boolean rowversion,
                  final boolean currency) {
        super(SERVICE, SERVICES, connection, table, sensitive, name, typename, defaultvalue,
              description, nullable, precision, scale, type, autoincrement, rowversion, currency);
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
    }

    // XDataDescriptorFactory
    @Override
    public XPropertySet createDataDescriptor() {
        ColumnDescriptor descriptor = new ColumnDescriptor(mTable, isCaseSensitive());
        synchronized (this) {
            UnoHelper.copyProperties(this, descriptor);
        }
        return descriptor;
    }


}
