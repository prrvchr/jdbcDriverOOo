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

import com.sun.star.beans.PropertyValue;
import com.sun.star.container.ElementExistException;
import com.sun.star.lang.XServiceInfo;
import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.XConnection;
import com.sun.star.sdbcx.XCreateCatalog;
import com.sun.star.sdbcx.XDropCatalog;
import com.sun.star.sdbcx.XDataDefinitionSupplier;
import com.sun.star.sdbcx.XTablesSupplier;
import com.sun.star.uno.Exception;
import com.sun.star.uno.UnoRuntime;
import com.sun.star.uno.XComponentContext;

import io.github.prrvchr.uno.driver.helper.StandardSQLState;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.helper.SharedResources;
import io.github.prrvchr.uno.sdbc.DriverBase;


public abstract class DriverSuper
    extends DriverBase
    implements XDataDefinitionSupplier,
               XCreateCatalog,
               XDropCatalog {

    // The constructor method:
    public DriverSuper(XComponentContext ctx,
                       String service,
                       String[] services,
                       String api)
        throws Exception {
        super(ctx, service, services, api);
    }

    // com.sun.star.sdbcx.XCreateCatalog:
    @Override
    public void createCatalog(PropertyValue[] properties)
        throws SQLException, ElementExistException {
        System.out.println("DriverSuper.createCatalog 1 ********************************");
    }

    // com.sun.star.sdbcx.XDropCatalog:
    @Override
    public void dropCatalog(String name, PropertyValue[] properties)
        throws SQLException {
        System.out.println("DriverSuper.dropCatalog 1 ********************************");
    }

    // com.sun.star.lang.XDataDefinitionSupplier:
    @Override
    public XTablesSupplier getDataDefinitionByConnection(XConnection connection)
        throws SQLException {
        XTablesSupplier tables = null;
        XServiceInfo service = UnoRuntime.queryInterface(XServiceInfo.class, connection);
        if (service.supportsService("com.sun.star.sdbcx.DatabaseDefinition")) {
            tables = UnoRuntime.queryInterface(XTablesSupplier.class, connection);
        }
        return tables;
    }

    @Override
    public XTablesSupplier getDataDefinitionByURL(String url, PropertyValue[] info)
        throws SQLException {
        if (!acceptsURL(url)) {
            String message = SharedResources.getInstance().getResourceWithSubstitution(Resources.STR_URL_SYNTAX_ERROR,
                                                                                       url);
            mLogger.logp(LogLevel.SEVERE, message);
            throw new SQLException(message, this, StandardSQLState.SQL_UNABLE_TO_CONNECT.text(), 0, null);
        }
        XTablesSupplier tables = getDataDefinitionByConnection(connect(url, info));
        return tables;
    }

}
