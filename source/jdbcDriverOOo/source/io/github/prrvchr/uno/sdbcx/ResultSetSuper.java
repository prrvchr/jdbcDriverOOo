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


import java.util.Map;

import com.sun.star.beans.PropertyAttribute;
import com.sun.star.sdbc.SQLException;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.logger.ConnectionLog;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.sdbc.ResultSetBase;
import io.github.prrvchr.uno.sdbc.StatementBase;


public abstract class ResultSetSuper
    extends ResultSetBase {

    private boolean mCanUpdateInsertedRows = false;

    // The constructor method:
    public ResultSetSuper(String service,
                          String[] services,
                          ConnectionSuper connection,
                          java.sql.ResultSet resultset,
                          StatementBase statement,
                          boolean bookmark,
                          boolean updatable)
        throws SQLException {
        super(service, services, connection, resultset, statement, bookmark);
        mCanUpdateInsertedRows = updatable;
    }

    @Override
    protected void registerProperties(Map<PropertyID, PropertyWrapper> properties) {
        short readonly = PropertyAttribute.READONLY;

        properties.put(PropertyID.CANUPDATEINSERTEDROWS,
            new PropertyWrapper(Type.BOOLEAN, readonly,
                () -> {
                    System.out.println("ResultSetSuper.CanUpdateInsertedRows() 1: " + mCanUpdateInsertedRows);
                    return mCanUpdateInsertedRows;
                },
                null));

        super.registerProperties(properties);
    }

    @Override
    protected ConnectionLog getLogger() {
        return super.getLogger();
    }
}
