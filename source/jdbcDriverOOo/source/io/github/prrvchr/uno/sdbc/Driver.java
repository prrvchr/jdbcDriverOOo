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
package io.github.prrvchr.uno.sdbc;

import com.sun.star.uno.Exception;
import com.sun.star.uno.XComponentContext;

import io.github.prrvchr.uno.driver.provider.Provider;


public final class Driver
    extends DriverBase {

    protected static final String[] m_serviceNames = {"io.github.prrvchr.jdbcdriver.sdbc.Driver"};

    private static final String mImplementationName = "io.github.prrvchr.jdbcDriverOOo.Driver";
    private static final String[] mServiceNames = {"com.sun.star.sdbc.Driver"};

    // The constructor method:
    public Driver(XComponentContext ctx)
        throws Exception {
        super(ctx, mImplementationName, mServiceNames, "sdbc");
    }

    @Override
    protected ConnectionBase getConnection(XComponentContext ctx,
                                           Provider provider,
                                           String url) {
        return new Connection(ctx, provider, url);
    }

}
