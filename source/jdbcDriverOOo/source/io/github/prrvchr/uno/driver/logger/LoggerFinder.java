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
package io.github.prrvchr.uno.driver.logger;

import java.util.HashMap;
import java.util.Map;

import com.sun.star.uno.XComponentContext;

public class LoggerFinder extends System.LoggerFinder {

    private static Map<String, Logger> LOGGERS = new HashMap<String, Logger>();
    private XComponentContext mContext = null;

    public LoggerFinder(XComponentContext context) {
        mContext = context;
    }

    @Override
    public System.Logger getLogger(String name, Module module) {
        Logger logger = null;
        if (!LOGGERS.containsKey(name)) {
            try {
                logger = new Logger(mContext, name, module);
                LOGGERS.put(name, logger);
            } catch (Throwable e) {
                e.printStackTrace();
                throw new SecurityException(e);
            }
        } else {
            logger = LOGGERS.get(name);
        }
        if (logger == null) {
            throw new SecurityException();
        }
        return logger;
    }

}