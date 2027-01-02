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
import java.util.List;
import java.util.Map;

import com.sun.star.awt.FontDescriptor;
import com.sun.star.beans.XPropertySet;
import com.sun.star.container.ElementExistException;
import com.sun.star.lang.WrappedTargetException;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.config.ConfigDCL;
import io.github.prrvchr.uno.driver.helper.ColumnHelper.ColumnDescription;
import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedComponent;
import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.driver.provider.DBTools;
import io.github.prrvchr.uno.helper.UnoHelper;
import io.github.prrvchr.uno.sdbcx.TableSuper;


public final class Table
    extends TableSuper {

    private static final String SERVICE = Table.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdb.Table",
                                              "com.sun.star.sdb.DataSettings",
                                              "com.sun.star.sdbcx.Table"};
    private static final int ROW_HEIGHT = 15;

    protected boolean mApplyFilter = false;
    protected String mFilter = "";
    protected FontDescriptor mFontDescriptor = null;
    protected String mGroupBy = "";
    protected String mHavingClause = "";
    protected String mOrder = "";
    protected int mRowHeight = ROW_HEIGHT;
    protected int mTextColor = 0;

    // The constructor method:
    public Table(Connection connection,
                 boolean sensitive,
                 String catalog,
                 String schema,
                 String name,
                 String type,
                 String remarks) {
        super(SERVICE, SERVICES, connection, sensitive, catalog, schema, name, type, remarks);
        registerProperties();
    }

    // XXX: To keep access to logger in protected mode we need this access
    @Override
    protected ConnectionLog getLogger() {
        return super.getLogger();
    }

    protected Connection getConnection() {
        return (Connection) mConnection;
    }

    // com.sun.star.sdbcx.XDataDescriptorFactory
    public XPropertySet createDataDescriptor() {
        TableDescriptor descriptor = new TableDescriptor(true);
        synchronized (this) {
            UnoHelper.copyProperties(this, descriptor);
        }
        return descriptor;
    }

    @Override
    protected ColumnContainer getColumnContainer(List<ColumnDescription> descriptions)
            throws ElementExistException {
        return new ColumnContainer(this, isCaseSensitive(), descriptions);
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<>();

        properties.put(PropertyID.APPLYFILTER,
            new PropertyWrapper(Type.BOOLEAN,
                () -> {
                    return mApplyFilter;
                },
                value -> {
                    mApplyFilter = (boolean) value;
                }));

        properties.put(PropertyID.FILTER,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mFilter;
                },
                value -> {
                    mFilter = (String) value;
                }));

        properties.put(PropertyID.FONTDESCRIPTOR,
            new PropertyWrapper(new Type(FontDescriptor.class),
                () -> {
                    return mFontDescriptor;
                },
                value -> {
                    mFontDescriptor = (FontDescriptor) value;
                }));

        properties.put(PropertyID.GROUPBY,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mGroupBy;
                },
                value -> {
                    mGroupBy = (String) value;
                }));

        properties.put(PropertyID.HAVINGCLAUSE,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mHavingClause;
                },
                value -> {
                    mHavingClause = (String) value;
                }));

        registerProperties(properties);
    }

    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {

        properties.put(PropertyID.ORDER,
            new PropertyWrapper(Type.STRING,
                () -> {
                    return mOrder;
                },
                value -> {
                    mOrder = (String) value;
                }));

        properties.put(PropertyID.ROWHEIGHT,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mRowHeight;
                },
                value -> {
                    mRowHeight = (int) value;
                }));

        properties.put(PropertyID.TEXTCOLOR,
            new PropertyWrapper(Type.LONG,
                () -> {
                    return mTextColor;
                },
                value -> {
                    mTextColor = (int) value;
                }));

        super.registerProperties(properties);
    }

    @Override
    protected NamedComponent getNamedComponents() {
        return super.getNamedComponents();
    }

    @Override
    public String getCatalogName() {
        return super.getCatalogName();
    }

    @Override
    public String getSchemaName() {
        return super.getSchemaName();
    }

    @Override
    public String getName() {
        return super.getName();
    }

    protected int getPrivileges()
        throws WrappedTargetException {
        try {
            System.out.println("scb.Table.getPrivileges() 1");
            if (mPrivileges == 0) {
                java.sql.DatabaseMetaData md = getConnection().getProvider().getConnection().getMetaData();
                ConfigDCL config = getConnection().getProvider().getConfigDCL();
                int privileges = config.getTablePrivileges(md, getNamedComponents());
                if (privileges == 0) {
                    privileges = config.getMockPrivileges();
                }
                mPrivileges = privileges;
            }
            System.out.println("scb.Table.getPrivileges() 2: " + mPrivileges);
            return mPrivileges;
        } catch (java.sql.SQLException e) {
            System.out.println("scb.Table.getPrivileges() 2 ERROR ******************");
            throw DBTools.getWrappedException(e, this);
        }
    }

}
