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
import com.sun.star.beans.XPropertySet;
import com.sun.star.sdbcx.XDataDescriptorFactory;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.config.ConfigSQL;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;


public abstract class ColumnSuper
    extends ColumnMain
    implements XDataDescriptorFactory {

    private final ConfigSQL mConfig;

    // The constructor method:
    public ColumnSuper(final String service,
                       final String[] services,
                       ConnectionSuper connection,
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
        super(service, services, table, sensitive, name, typename, defaultvalue,
              description, nullable, precision, scale, type, autoincrement, rowversion, currency);
        mConfig = connection.getProvider().getConfigSQL();
    }

    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {
        short readonly = PropertyAttribute.READONLY;

        properties.put(PropertyID.AUTOINCREMENTCREATION,
            new PropertyWrapper(Type.STRING, readonly,
                () -> {
                    return mConfig.getAutoIncrementCreation();
                },
                null));

        super.registerProperties(properties);
    }

    // XDataDescriptorFactory
    @Override
    public abstract XPropertySet createDataDescriptor();

}
