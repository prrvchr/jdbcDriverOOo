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

import java.util.Map;

import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;


public abstract class ColumnDescriptorBase
    extends Descriptor {

    protected String mDefaultValue = "";
    protected String mDescription = "";
    protected boolean mIsAutoIncrement;
    protected boolean mIsCurrency;
    protected int mIsNullable;
    protected boolean mIsRowVersion;
    protected int mPrecision;
    protected int mScale;
    protected int mType;
    protected String mTypeName = "";

    // The constructor method:
    public ColumnDescriptorBase(String service,
                                String[] services,
                                boolean sensitive) {
        super(service, services, sensitive);
    }

    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {

        properties.put(PropertyID.DEFAULTVALUE,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mDefaultValue;
                },
                value -> {
                    mDefaultValue = (String) value;
                }));

        properties.put(PropertyID.DESCRIPTION,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mDescription;
                },
                value -> {
                    mDescription = (String) value;
                }));

        properties.put(PropertyID.ISAUTOINCREMENT,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    return mIsAutoIncrement;
                },
                value -> {
                    mIsAutoIncrement = (boolean) value;
                }));

        properties.put(PropertyID.ISCURRENCY,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    return mIsCurrency;
                },
                value -> {
                    mIsCurrency = (boolean) value;
                }));

        properties.put(PropertyID.ISNULLABLE,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mIsNullable;
                },
                value -> {
                    mIsNullable = (int) value;
                }));

        registerProperties2(properties);
    }

    private void registerProperties2(Map<PropertyID, PropertyWrapper> properties) {


        properties.put(PropertyID.ISROWVERSION,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    return mIsRowVersion;
                },
                value -> {
                    mIsRowVersion = (boolean) value;
                }));

        properties.put(PropertyID.PRECISION,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mPrecision;
                },
                value -> {
                    mPrecision = (int) value;
                }));

        properties.put(PropertyID.SCALE,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mScale;
                },
                value -> {
                    mScale = (int) value;
                }));

        properties.put(PropertyID.TYPE,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mType;
                },
                value -> {
                    mType = (int) value;
                }));

        properties.put(PropertyID.TYPENAME,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mTypeName;
                },
                value -> {
                    mTypeName = (String) value;
                }));

        super.registerProperties(properties);
    }

}
