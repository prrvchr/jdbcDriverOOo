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
import io.github.prrvchr.uno.sdbcx.ColumnDescriptorSuper;
import io.github.prrvchr.uno.sdbcx.TableBase;


public final class ColumnDescriptor
    extends ColumnDescriptorSuper {
    private static final String SERVICE = ColumnDescriptor.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.ColumnDescriptor"};

    @SuppressWarnings("unused")
    private int mAlign = 0;
    @SuppressWarnings("unused")
    private String mControlDefault = null;
    @SuppressWarnings("unused")
    private XPropertySet mControlModel = null;
    @SuppressWarnings("unused")
    private Integer mFormatKey;
    @SuppressWarnings("unused")
    private String mHelpText = null;
    private boolean mHidden = false;
    private Integer mPosition;
    @SuppressWarnings("unused")
    private Integer mWidth;

    // The constructor method:
    public ColumnDescriptor(TableBase table,
                            boolean sensitive) {
        super(SERVICE, SERVICES, table, sensitive);
        registerProperties();
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();
        short maybevoid = PropertyAttribute.MAYBEVOID;

        /*properties.put(PropertyIds.ALIGN,
            new PropertyWrapper(Type.LONG, maybevoid,
               () -> {
                    return m_Align;
               },
               value -> {
                    m_Align = (int) value;
               }));

        properties.put(PropertyIds.CONTROLDEFAULT,
           new PropertyWrapper(Type.STRING, maybevoid,
               () -> {
                    return m_ControlDefault;
               },
               value -> {
                    m_ControlDefault = (String) value;
               }));

        properties.put(PropertyIds.CONTROLMODEL,
           new PropertyWrapper(new Type(XPropertySet.class), maybevoid,
               () -> {
                    return m_ControlModel;
               },
               value -> {
                    m_ControlModel = (XPropertySet) value;
               }));

        properties.put(PropertyIds.FORMATKEY,
            new PropertyWrapper(Type.LONG, maybevoid,
               () -> {
                    return m_FormatKey;
               },
               value -> {
                    m_FormatKey = (Integer) value;
               }));

        properties.put(PropertyIds.HELPTEXT,
           new PropertyWrapper(Type.STRING, maybevoid,
               () -> {
                    return m_HelpText;
               },
               value -> {
                    m_HelpText = (String) value;
               }));*/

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

        /*properties.put(PropertyIds.WIDTH,
            new PropertyWrapper(Type.LONG, maybevoid,
                () -> {
                    return m_Width;
                },
                value -> {
                    m_Width = (Integer) value;
                }));*/

        super.registerProperties(properties);
    }

}
