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


public final class KeyColumn
    extends ColumnBase 
    implements XDataDescriptorFactory {

    private static final String SERVICE = KeyColumn.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.KeyColumn"};

    protected ColumnBase mRelatedColumn;

    // The constructor method:
    public KeyColumn(final ColumnBase column, final ColumnBase refColumn) {
        super(SERVICE, SERVICES, column);
        mRelatedColumn = refColumn;
        registerProperties();
    }


    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();
        short readonly = PropertyAttribute.READONLY;

        properties.put(PropertyID.RELATEDCOLUMN,
            new PropertyWrapper(Type.STRING, readonly,
                () -> {
                    return getRelatedColumn();
                },
                null));

        super.registerProperties(properties);
    }


    @Override
    public XPropertySet createDataDescriptor() {
        KeyColumnDescriptor descriptor = new KeyColumnDescriptor(isCaseSensitive());
        synchronized (this) {
            UnoHelper.copyProperties(this, descriptor);
        }
        return descriptor;
    }

    private String getRelatedColumn() {
        String relatedColumn = "";
        if (mRelatedColumn != null) {
            relatedColumn = mRelatedColumn.getName();
        }
        return relatedColumn;
    }

}
