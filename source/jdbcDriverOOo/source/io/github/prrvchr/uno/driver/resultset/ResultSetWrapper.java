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
package io.github.prrvchr.uno.driver.resultset;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

// XXX: This wrapper around the ResultSet allows us to cleanly close the Statement
// XXX: or PreparedStatement that created that ResultSet, when it is closed.

public class ResultSetWrapper
    extends ResultSet {

    private Statement mStatement;

    // The constructor method:
    public ResultSetWrapper(PreparedStatement statement)
        throws SQLException {
        super(statement.executeQuery());
        mStatement = statement;
    }
    public ResultSetWrapper(Statement statement, String query)
        throws SQLException {
        super(statement.executeQuery(query));
        mStatement = statement;
    }

    @Override
    public void close()
        throws SQLException {
        super.close();
        mStatement.close();
    }

}
