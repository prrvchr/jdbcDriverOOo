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
package io.github.prrvchr.java.info;

import com.sun.star.uno.UnoRuntime;
import com.sun.star.script.provider.XScriptContext;

@SuppressWarnings("unused")
public class JavaInfo {

    public static String getVersion(XScriptContext context) {
        return System.getProperty("java.version");
    }
}
