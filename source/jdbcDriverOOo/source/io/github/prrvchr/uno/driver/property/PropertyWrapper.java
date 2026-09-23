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
package io.github.prrvchr.uno.driver.property;

import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertySetAdapter.PropertyGetter;
import io.github.prrvchr.uno.driver.property.PropertySetAdapter.PropertySetter;


public class PropertyWrapper {

    private final Type mType;
    private final short mAttributes;
    private final PropertyGetter mGetter;
    private final PropertySetter mSetter;

    // The constructor method:
    public PropertyWrapper(Type type,
                           PropertyGetter getter,
                           PropertySetter setter) {
        this(type, (short) 0, getter, setter);
    }

    public PropertyWrapper(Type type,
                           short attributes,
                           PropertyGetter getter,
                           PropertySetter setter) {
        mType = type;
        mAttributes = attributes;
        mGetter = getter;
        mSetter = setter;
    }

    public Type getType() {
        return mType;
    }

    public short getAttribute() {
        return mAttributes;
    }

    public PropertyGetter getGetter() {
        return mGetter;
    }

    public PropertySetter getSetter() {
        return mSetter;
    }
}
