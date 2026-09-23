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
package io.github.prrvchr.uno.driver.helper;

public enum QueryCommand {
    // GRANT, REVOKE
    DCL,
    // CREATE, DROP, ALTER, TRUNCATE...
    DDL,
    // INSERT, UPDATE, DELETE
    DML,
    // SELECT
    DQL,
    // COMMIT, SAVEPOINT, ROLLBACK
    TCL,
    // ALL ABOVE
    ALL
}
