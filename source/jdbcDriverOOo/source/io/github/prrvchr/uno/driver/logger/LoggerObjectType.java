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

public enum LoggerObjectType {
    CONNECTION ("Connection"),
    METADATA ("MetaData"),
    STATEMENT ("Statement"),
    RESULTSET ("ResultSet"),
    TABLECONTAINER ("TableContainer"),
    VIEWCONTAINER ("ViewContainer"),
    GROUPCONTAINER ("GroupContainer"),
    USERCONTAINER ("UserContainer"),
    KEYCONTAINER ("KeyContainer"),
    INDEXCONTAINER ("IndexContainer"),
    KEYCOLUMNS ("KeyColumns"),
    INDEXCOLUMNS ("IndexColumns"),
    TABLE ("Table"),
    VIEW ("View"),
    GROUP ("Group"),
    USER ("User"),
    GROUPS ("Groups"),
    USERS ("Users");

    private final String mName;

    LoggerObjectType(String name) {
        mName = name;
    }
    public final String getName() {
        return mName;
    }

}
