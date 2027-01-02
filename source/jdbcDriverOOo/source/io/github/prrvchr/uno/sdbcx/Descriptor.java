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
import com.sun.star.lang.XServiceInfo;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertySet;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.driver.property.PropertySetAdapter.PropertySetter;
import io.github.prrvchr.uno.helper.ServiceInfo;


public abstract class Descriptor
    extends PropertySet
    implements XServiceInfo {

    protected final String mService;
    protected final boolean mReadonly;
    protected String mName;
    protected ColumnBase mColumn;
    private final String[] mServices;
    private final boolean mSensitive;

    // The constructor method:
    public Descriptor(String service,
                      String[] services,
                      boolean sensitive) {
        this(service, services, sensitive, false);
        mName = "";
    }
    public Descriptor(String service,
                      String[] services,
                      ColumnBase column) {
        this(service, services, column.isCaseSensitive(), true);
        mColumn = column;
    }

    public Descriptor(String service,
                      String[] services,
                      boolean sensitive,
                      String name) {
        this(service, services, sensitive, true);
        mName = name;
    }

    private Descriptor(String service,
                       String[] services,
                       boolean sensitive,
                       boolean readonly) {
        mService = service;
        mServices = services;
        mSensitive = sensitive;
        mReadonly = readonly;
    }

    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {
        short attribute;
        PropertySetter setter;

        if (mReadonly) {
            attribute = PropertyAttribute.READONLY;
            setter = null;
        } else {
            attribute = 0;
            setter = value -> {
                mName = (String) value;
            };
        }

        properties.put(PropertyID.NAME,
            new PropertyWrapper(Type.STRING, attribute,
                () -> {
                    return getName();
                },
                setter));

        super.registerProperties(properties);
    }

    // com.sun.star.lang.XServiceInfo:
    @Override
    public String getImplementationName() {
        return ServiceInfo.getImplementationName(mService);
    }

    @Override
    public String[] getSupportedServiceNames() {
        return ServiceInfo.getSupportedServiceNames(mServices);
    }

    @Override
    public boolean supportsService(String service) {
        return ServiceInfo.supportsService(mServices, service);
    }

    // Method for internal use (no UNO method)
    protected String getName() {
        String value;
        if (mColumn != null) {
            value = mColumn.mName;
        } else {
            value = mName;
        }
        return value;
    }

    protected void setName(String name) {
        mName = name;
    }
    

    protected boolean isCaseSensitive() {
        return mSensitive;
    }

}
