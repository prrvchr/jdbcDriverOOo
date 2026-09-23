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
package io.github.prrvchr.uno.helper;

import com.sun.star.logging.XLogger;
import com.sun.star.logging.XLoggerPool;
import com.sun.star.uno.DeploymentException;
import com.sun.star.uno.Exception;
import com.sun.star.uno.UnoRuntime;
import com.sun.star.uno.XComponentContext;


public final class UnoLoggerPool {

    private static XComponentContext CONTEXT;
    private static String ROOT;
    private static String SERVICE = "io.github.prrvchr.jdbcDriverOOo.LoggerPool";

    // The constructor method:
    public UnoLoggerPool() {
        System.out.println("logging.UnoLoggerPool()");
    }

    public static void initialize(XComponentContext context,
                                  String root) {
        CONTEXT = context;
        ROOT = root;
    }

    public static XLogger getNamedLogger(String name) {
        return _getLoggerPool().getNamedLogger(getLoggerName(name));
    }

    public static XLogger getDefaultLogger() {
        return _getLoggerPool().getDefaultLogger();
    }

    private static String getLoggerName(String name) {
        return String.format("%s.%s", ROOT, name);
    }

    private static XLoggerPool _getLoggerPool() {
        XLoggerPool pool = null;
        try {
            Object object = CONTEXT.getServiceManager().createInstanceWithContext(SERVICE, CONTEXT);
            pool = UnoRuntime.queryInterface(XLoggerPool.class, object);
        } catch (Exception e) { }
        if (pool == null) {
            String msg = "component context fails to supply singleton css.logging.LoggerPool";
            throw new DeploymentException(msg, CONTEXT);
        }
        return pool;
    }

}