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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.sun.star.beans.PropertyAttribute;
import com.sun.star.container.ElementExistException;
import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbcx.XAlterView;
import com.sun.star.uno.Type;

import io.github.prrvchr.uno.driver.config.ConfigDDL;
import io.github.prrvchr.uno.driver.config.ParameterDDL;
import io.github.prrvchr.uno.driver.helper.ComponentHelper;
import io.github.prrvchr.uno.driver.helper.ComposeRule;
import io.github.prrvchr.uno.driver.helper.QueryCommand;
import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedComponent;
import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedSupport;
import io.github.prrvchr.uno.driver.logger.LoggerObjectType;
import io.github.prrvchr.uno.driver.property.PropertyID;
import io.github.prrvchr.uno.driver.property.PropertyWrapper;
import io.github.prrvchr.uno.driver.provider.DBTools;
import io.github.prrvchr.uno.driver.provider.Provider;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.helper.SharedResources;
import io.github.prrvchr.uno.helper.UnoHelper;


public final class View
    extends TableMain
    implements XAlterView {
    private static final String SERVICE = View.class.getName();
    private static final String[] SERVICES = {"com.sun.star.sdbcx.View"};

    protected String mCommand = "";
    private int mCheckOption;

    // The constructor method:
    public View(ConnectionSuper connection,
                boolean sensitive,
                String catalog,
                String schema,
                String name,
                String command,
                int option) {
        super(SERVICE, SERVICES, connection, catalog, schema, sensitive, name, LoggerObjectType.VIEW);
        mCommand = command;
        mCheckOption = option;
        registerProperties();
    }

    private void registerProperties() {
        Map<PropertyID, PropertyWrapper> properties = new HashMap<PropertyID, PropertyWrapper>();
        short readonly = PropertyAttribute.READONLY;

        properties.put(PropertyID.CHECKOPTION,
            new PropertyWrapper(Type.LONG, readonly,
                () -> {
                    return mCheckOption;
                },
                null));

        properties.put(PropertyID.COMMAND,
            new PropertyWrapper(Type.STRING, readonly,
                () -> {
                    return mCommand;
                },
                null));

        super.registerProperties(properties);
    }


    // com.sun.star.sdbcx.XAlterView
    @Override
    public void alterCommand(String command)
        throws SQLException {
        if (!mCommand.equals(command)) {
            List<String> queries = new ArrayList<>();
            Provider provider = getConnection().getProvider();
            ComposeRule rule = ComposeRule.InViewDefinitions;
            NamedSupport support = provider.getNamedSupport(rule);
            NamedComponent component = getNamedComponents();
            try {
                Map<String, Object> arguments = ParameterDDL.getAlterView(support, component,
                                                                          command, isCaseSensitive());
                ConfigDDL config = mConnection.getProvider().getConfigDDL();
                queries =  config.getAlterViewCommands(arguments);
                if (!queries.isEmpty()) {
                    String query = String.join("> <", queries);
                    String name = ComponentHelper.buildName(support, component, false);
                    getLogger().logprb(LogLevel.INFO, Resources.STR_LOG_VIEW_ALTER_QUERY, name, query);
                    DBTools.executeSQLQueries(provider, queries, QueryCommand.DDL);
                }
            } catch (java.sql.SQLException e) {
                int resource = Resources.STR_LOG_VIEW_ALTER_QUERY_ERROR;
                String query = String.join("> <", queries);
                String name = ComponentHelper.buildName(support, component, false);
                String msg = SharedResources.getInstance().getResourceWithSubstitution(resource, name, query);
                java.sql.SQLException ex = new java.sql.SQLException(msg, e.getSQLState(), e.getErrorCode(), e);
                throw UnoHelper.getSQLException(ex, this);
            }
            mCommand = command;
        }
    }


    // com.sun.star.sdbcx.XRename
    @Override
    public void rename(String newname)
        throws SQLException,
               ElementExistException {
        String oldname = null;
        ComposeRule rule = ComposeRule.InDataManipulation;
        NamedSupport support = mConnection.getProvider().getNamedSupport(rule);
        oldname = ComponentHelper.buildName(support, getNamedComponents());
        NamedComponent table = ComponentHelper.qualifiedNameComponents(support, newname);
        if (rename(table, oldname, newname, true, rule)) {
            mCatalogName = table.getCatalogName();
            mSchemaName = table.getSchemaName();
            setName(table.getTableName());
            getConnection().getViewsInternal().rename(oldname, newname);
        }
    }

}
