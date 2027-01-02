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

import com.sun.star.beans.XPropertySet;
import com.sun.star.container.ElementExistException;
import com.sun.star.sdbc.SQLException;

import io.github.prrvchr.uno.driver.helper.ComponentHelper;
import io.github.prrvchr.uno.driver.helper.ComposeRule;
import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedSupport;
import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.logger.LoggerObjectType;


public abstract class TableContainerBase<T extends TableBase>
    extends ContainerSuper<T> {
    protected final ConnectionSuper mConnection;
    private final ConnectionLog mLogger;

    // The constructor method:
    protected TableContainerBase(String service,
                                 String[] services,
                                 ConnectionSuper connection,
                                 boolean sensitive,
                                 String[] names,
                                 LoggerObjectType logtype)
        throws ElementExistException {
        super(service, services, connection, sensitive, names);
        mConnection = connection;
        mLogger = new ConnectionLog(connection.getProvider().getLogger(), logtype);
    }

    protected ConnectionLog getLogger() {
        return mLogger;
    }

    protected ConnectionSuper getConnection() {
        return mConnection;
    }

    // FIXME: This is the Java implementation of com.sun.star.sdbcx.XContainer interface for the
    // FIXME: com.sun.star.sdbcx.XRename interface available for the com.sun.star.sdbcx.XTable and XView
    protected void rename(String oldname, String newname)
        throws SQLException {
        if (hasByName(oldname)) {
            replaceElement(oldname, newname, false);
        }
    }

    @Override
    protected String getElementName(XPropertySet descriptor)
        throws java.sql.SQLException {
        ComposeRule rule = ComposeRule.InTableDefinitions;
        NamedSupport support = mConnection.getProvider().getNamedSupport(rule);
        return ComponentHelper.composeTableName(support, descriptor);
    }

    @Override
    protected T appendElement(XPropertySet descriptor)
        throws java.sql.SQLException {
        T element = null;
        String name = getElementName(descriptor);
        if (createDataBaseElement(descriptor, name)) {
            element = createElement(name);
        }
        return element;
    }

    @Override
    protected void refreshInternal() {
        mConnection.refresh();
    }

    abstract boolean createDataBaseElement(XPropertySet descriptor, String name) throws java.sql.SQLException;

}
