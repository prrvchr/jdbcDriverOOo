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

import com.sun.star.beans.PropertyAttribute;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedComponent;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.driver.property.PropertySetAdapter.PropertySetter;


public abstract class TableBase
    extends Descriptor {

    protected String mCatalogName = "";
    protected String mSchemaName = "";

    // The constructor method:
    protected TableBase(String service,
                        String[] services,
                        String catalog,
                        String schema,
                        String name,
                        boolean sensitive) {
        super(service, services, sensitive, name);
        mCatalogName = catalog;
        mSchemaName = schema;
    }
    protected TableBase(String service,
                        String[] services,
                        boolean sensitive) {
        super(service, services, sensitive);
        mCatalogName = "";
        mSchemaName = "";
    }

    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {
        short attribute;
        PropertySetter catalogSetter, schemaSetter;

        if (mReadonly) {
            attribute = PropertyAttribute.READONLY;
            catalogSetter = null;
            schemaSetter = null;
        } else {
            attribute = 0;
            catalogSetter = value -> {
                mCatalogName = (String) value;
            };
            schemaSetter = value -> {
                mSchemaName = (String) value;
            };
        }

        properties.put(PropertyID.CATALOGNAME,
            new PropertyWrapper(Type.STRING, attribute,
                () -> {
                    return mCatalogName;
                },
                catalogSetter));

        properties.put(PropertyID.SCHEMANAME,
            new PropertyWrapper(Type.STRING, attribute,
                () -> {
                    return mSchemaName;
                },
                schemaSetter));

        super.registerProperties(properties);
    }

    // Method for internal use (no UNO method)
    protected String getCatalogName() {
        return mCatalogName;
    }

    protected String getSchemaName() {
        return mSchemaName;
    }

    protected NamedComponent getNamedComponents() {
        return new NamedComponent(mCatalogName, mSchemaName, getName());
    }

}
