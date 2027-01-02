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

import java.util.HashMap;

import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.XResultSet;

import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.driver.provider.Provider;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.driver.resultset.ResultSetHelper;
import io.github.prrvchr.uno.helper.UnoHelper;


public final class CallableStatement
    extends CallableStatementSuper {
    private static final String SERVICE = CallableStatement.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbc.CallableStatement",
                                              "com.sun.star.sdbcx.CallableStatement"};

    // The constructor method:
    public CallableStatement(Connection connection,
                             String sql)
        throws java.sql.SQLException {
        super(SERVICE, SERVICES, connection, sql);
        registerProperties(new HashMap<PropertyID, PropertyWrapper>());
        System.out.println("sdbcx.CallableStatement() 1");
    }

    @Override
    public XResultSet getResultSet()
        throws SQLException {
        try {
            XResultSet resultset = null;
            java.sql.ResultSet rs = getJdbcResultSet();
            Provider provider = getConnectionInternal().getProvider();
            getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATE_RESULTSET);
            if (mUseBookmarks && provider.getConfigSQL().useRowSet(rs, mQuery)) {
                javax.sql.rowset.CachedRowSet crs = ResultSetHelper.getCachedRowSet(provider, rs, mQuery);
                if (!crs.isReadOnly()) {
                    if (provider.getConfigSQL().useCachedRowSet()) {
                        CachedRowSet rowset = new CachedRowSet(getConnectionInternal(), crs, this);
                        String services = String.join(", ", rowset.getSupportedServiceNames());
                        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATED_RESULTSET_ID,
                                           services, rowset.getLogger().getObjectId());
                        resultset = rowset;
                    } else {
                        RowSet rowset = new RowSet(getConnectionInternal(), crs, this);
                        String services = String.join(", ", rowset.getSupportedServiceNames());
                        getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATED_RESULTSET_ID,
                                           services, rowset.getLogger().getObjectId());
                        resultset = rowset;
                    }
                } else {
                    rs = getJdbcResultSet();
                }
            }
            if (resultset == null) {
                ResultSet result =  new ResultSet(getConnectionInternal(), rs, this);
                String services = String.join(", ", result.getSupportedServiceNames());
                getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_CREATED_RESULTSET_ID,
                                   services, result.getLogger().getObjectId());
                resultset = result;
            }
            return resultset;
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    @Override
    protected Connection getConnectionInternal() {
        return (Connection) mConnection;
    }


}
