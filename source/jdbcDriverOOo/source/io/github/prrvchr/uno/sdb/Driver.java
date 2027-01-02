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

import com.sun.star.uno.Exception;
import com.sun.star.uno.XComponentContext;

import io.github.prrvchr.uno.driver.provider.Provider;
import io.github.prrvchr.uno.sdbc.ConnectionBase;
import io.github.prrvchr.uno.sdbcx.DriverSuper;


public final class Driver
     extends DriverSuper {

    protected static final String[] m_serviceNames = {"io.github.prrvchr.jdbcdriver.sdb.Driver"};

    private static final String mImplementationName = "io.github.prrvchr.jdbcDriverOOo.Driver";
    private static final String[] mServiceNames = {"com.sun.star.sdbc.Driver", "com.sun.star.sdbcx.Driver"};

    // The constructor method:
    public Driver(XComponentContext ctx)
        throws Exception {
        super(ctx, mImplementationName, mServiceNames, "sdb");
    }
 
    @Override
    protected ConnectionBase getConnection(XComponentContext ctx,
                                           Provider provider,
                                           String url) {
        return new Connection(ctx, provider, url);
    }

}
