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

import com.sun.star.beans.XPropertySet;
import com.sun.star.container.ElementExistException;
import com.sun.star.logging.LogLevel;

import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedComponent;
import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.sdbcx.TableContainerSuper;


public final class TableContainer
    extends TableContainerSuper<Table> {
    private static final String SERVICE = TableContainer.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.Container"};

    // The constructor method:
    public TableContainer(Connection connection,
                          String[] names,
                          boolean sensitive)
        throws ElementExistException {
        super(SERVICE, SERVICES, connection, sensitive, names);
    }

    // XXX: To keep access to logger in protected mode we need this access
    @Override
    protected ConnectionLog getLogger() {
        return super.getLogger();
    }

    @Override
    protected XPropertySet createDescriptor() {
        return new TableDescriptor(isCaseSensitive());
    }

    @Override
    protected Table getTable(NamedComponent component,
                             String type,
                             String remarks) {
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATE_TABLE);
        Table table = new Table(getConnection(), isCaseSensitive(), component.getCatalogName(),
                                component.getSchemaName(), component.getTableName(), type, remarks);
        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATED_TABLE_ID, table.getLogger().getObjectId());
        return table;
    }

    protected Connection getConnection() {
        return (Connection) mConnection;
    }

    @Override
    protected Table getElementByName(String name)
        throws java.sql.SQLException {
        return (Table) super.getElementByName(name);
    }

    @Override
    protected Table getElementByIndex(int index)
        throws java.sql.SQLException {
        return (Table) super.getElementByIndex(index);
    }

}
