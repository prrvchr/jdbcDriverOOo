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

import java.util.HashMap;
import java.util.Map;

import com.sun.star.beans.PropertyAttribute;
import com.sun.star.beans.XPropertySet;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.helper.UnoHelper;
import io.github.prrvchr.uno.sdbcx.ColumnDescriptor;
import io.github.prrvchr.uno.sdbcx.ColumnSuper;


public final class Column
    extends ColumnSuper {
    private static final String SERVICE = Column.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdb.Column",
                                              "com.sun.star.sdbcx.Column",
                                              "com.sun.star.sdb.ColumnSettings"};
    private static final int FORMAT_KEY = 256;
    private static final int WIDTH = 100;

    private Integer mAlign = 0;
    private String mControlDefault = "";
    private XPropertySet mControlModel = null;
    private Integer mFormatKey = FORMAT_KEY;
    private String mHelpText = "";
    private boolean mHidden = false;
    private Integer mPosition;
    private Integer mRelativePosition;
    private Integer mWidth = WIDTH;

    // The constructor method:
    public Column(final Table table,
                  final boolean sensitive,
                  final String name,
                  final String typeName,
                  final String defaultValue,
                  final String description,
                  final int nullable,
                  final int precision,
                  final int scale,
                  final int type,
                  final boolean autoincrement,
                  final boolean rowversion,
                  final boolean currency) {
        super(SERVICE, SERVICES, table.getConnection(), table, sensitive,
              name, typeName, defaultValue, description, nullable,
              precision, scale, type, autoincrement, rowversion, currency);
        registerProperties();
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();
        short maybevoid = PropertyAttribute.MAYBEVOID;

        properties.put(PropertyID.ALIGN,
            new PropertyWrapper(Type.LONG, maybevoid,
                () -> {
                    return mAlign;
                },
                value -> {
                    mAlign = (Integer) value;
                }));

        properties.put(PropertyID.CONTROLDEFAULT,
            new PropertyWrapper(Type.STRING, maybevoid,
                () -> {
                    return mControlDefault;
                },
                value -> {
                    mControlDefault = (String) value;
                }));

        properties.put(PropertyID.CONTROLMODEL,
            new PropertyWrapper(Type.ANY, maybevoid,
                () -> {
                    return mControlModel;
                },
                value -> {
                    mControlModel = (XPropertySet) value;
                }));

        properties.put(PropertyID.FORMATKEY,
            new PropertyWrapper(Type.LONG, maybevoid,
                () -> {
                    return mFormatKey;
                },
                value -> {
                    mFormatKey = (Integer) value;
                }));

        properties.put(PropertyID.HELPTEXT,
            new PropertyWrapper(Type.STRING, maybevoid,
                () -> {
                    return mHelpText;
                },
                value -> {
                    mHelpText = (String) value;
                }));

        properties.put(PropertyID.HIDDEN,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    return mHidden;
                },
                value -> {
                    mHidden = (boolean) value;
                }));

        properties.put(PropertyID.POSITION,
            new PropertyWrapper(Type.LONG, maybevoid,
                () -> {
                    return mPosition;
                },
                value -> {
                    mPosition = (Integer) value;
                }));

        properties.put(PropertyID.RELATIVEPOSITION,
            new PropertyWrapper(Type.LONG, maybevoid,
                () -> {
                    return mRelativePosition;
                },
                value -> {
                    mRelativePosition = (Integer) value;
                }));

        properties.put(PropertyID.WIDTH,
            new PropertyWrapper(Type.LONG, maybevoid,
                () -> {
                    return mWidth;
                },
                value -> {
                    mWidth = (Integer) value;
                }));

        super.registerProperties(properties);
    }


    // XDataDescriptorFactory
    
    @Override
    public XPropertySet createDataDescriptor() {
        System.out.println("sdb.Column.createDataDescriptor() 1");

        ColumnDescriptor descriptor = new ColumnDescriptor(mTable, isCaseSensitive());
        synchronized (this) {
            UnoHelper.copyProperties(this, descriptor);
        }
        return descriptor;
    }


}
