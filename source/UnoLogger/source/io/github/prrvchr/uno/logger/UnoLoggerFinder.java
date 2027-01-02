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
package io.github.prrvchr.uno.logger;

import java.lang.System.Logger;
import java.lang.System.LoggerFinder;


public class UnoLoggerFinder extends LoggerFinder {

    private static LoggerFinder sLOGGERFINDER = null;

    @Override
    public Logger getLogger(String name, Module module) {
        Logger logger = null;
        if (sLOGGERFINDER != null) {
            try {
                logger = sLOGGERFINDER.getLogger(name, module);
            } catch (Throwable e) {
                throw new SecurityException(e);
            }
        }
        if (logger == null) {
            throw new SecurityException();
        }
        return logger;
    }

    public static final void setLoggerFinder(LoggerFinder loggerfinder) {
        sLOGGERFINDER = loggerfinder;
    }

}