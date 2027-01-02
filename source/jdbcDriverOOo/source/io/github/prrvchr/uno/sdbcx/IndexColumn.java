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
import java.util.Map;

import com.sun.star.beans.PropertyAttribute;
import com.sun.star.beans.XPropertySet;
import com.sun.star.sdbcx.XDataDescriptorFactory;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.helper.UnoHelper;


public final class IndexColumn
    extends ColumnBase 
    implements XDataDescriptorFactory {

    private static final String SERVICE = IndexColumn.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.IndexColumn"};

    private boolean mIsAscending = false;


    // The constructor method:
    public IndexColumn(final boolean sensitive,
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
                       final boolean currency,
                       final boolean ascending) {
        super(SERVICE, SERVICES, sensitive, name, typename, defaultvalue,
              description, nullable, precision, scale, type, autoincrement, rowversion, currency);
        mIsAscending = ascending;
        registerProperties();
    }

    public IndexColumn(final ColumnBase column,
                       final boolean ascending) {
        super(SERVICE, SERVICES, column);
        mIsAscending = ascending;
        registerProperties();
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();
        short readonly = PropertyAttribute.READONLY;

        properties.put(PropertyID.ISASCENDING,
            new PropertyWrapper(Type.BOOLEAN, readonly,
                () -> {
                    return mIsAscending;
                },
                null));

        super.registerProperties(properties);
    }


    // com.sun.star.sdbcx.XDataDescriptorFactory
    @Override
    public XPropertySet createDataDescriptor() {
        IndexColumnDescriptor descriptor = new IndexColumnDescriptor(isCaseSensitive());
        synchronized (this) {
            UnoHelper.copyProperties(this, descriptor);
        }
        return descriptor;
    }

}
