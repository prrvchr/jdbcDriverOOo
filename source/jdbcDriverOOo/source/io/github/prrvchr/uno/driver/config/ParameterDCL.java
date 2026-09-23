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
package io.github.prrvchr.uno.driver.config;

import java.util.HashMap;
import java.util.Map;

import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedComponent;
import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedSupport;

import static io.github.prrvchr.uno.driver.helper.ComponentHelper.buildName;
import static io.github.prrvchr.uno.driver.helper.ComponentHelper.qualifiedNameComponents;

public class ParameterDCL extends ParameterBase {

    public static Map<String, Object> getUserArguments(final NamedSupport support,
                                                       final String user,
                                                       final String password,
                                                       final boolean sensitive) {
        Map<String, Object> arguments = new HashMap<>();
        // XXX: ${User} quoted / unquoted user name
        arguments.put("User", support.enquoteIdentifier(user, sensitive));
        arguments.put("RawUser", user);
        // XXX: ${Password} quoted password
        arguments.put("Password", support.enquoteLiteral(password));
        // XXX: ${RawPwd} unquoted password
        arguments.put("RawPwd", password);
        return arguments;
    }

    public static Map<String, Object> getGroupArguments(final NamedSupport support,
                                                        final String group,
                                                        final boolean sensitive) {
        Map<String, Object> arguments = new HashMap<>();
        // XXX: ${Role} quoted / unquoted user name
        arguments.put("Role", support.enquoteIdentifier(group, sensitive));
        arguments.put("RawRole", group);
        return arguments;
    }

    public static Map<String, Object> getPrivilegesArguments(final NamedSupport support,
                                                             final String tablename,
                                                             final String grantee) {
        // These parameters do not need to be quoted, it will be used with a PreparedStatement
        Map<String, Object> arguments = new HashMap<>();
        NamedComponent table = qualifiedNameComponents(support, tablename);
        // XXX: ${TableName} unquoted full table name
        arguments.put("TableName", tablename);
        // XXX: ${Catalog} unquoted catalog name
        arguments.put("Catalog", table.getCatalogName());
        // XXX: ${Schema} unquoted schema name
        arguments.put("Schema", table.getSchemaName());
        // XXX: ${Table} unquoted table name
        arguments.put("Table",  table.getTableName());
        // XXX: ${Grantee} unquoted grantee name
        arguments.put("Grantee", grantee);
        return arguments;
    }

    public static Map<String, Object> getAlterPrivilegesArguments(final NamedSupport support,
                                                                  final NamedComponent table,
                                                                  final String privileges,
                                                                  final boolean isrole,
                                                                  final String grantee,
                                                                  final boolean sensitive) {
        Map<String, Object> arguments = new HashMap<>();
        // XXX: ${Privileges} the list of privileges to revoke
        arguments.put("Privileges", privileges);
        // XXX: ${TableName} quoted / unquoted full qualified table name
        arguments.put("TableName", buildName(support, table, sensitive));
        // XXX: ${RoleType} literal (USER or ROLE)
        arguments.put("RoleType", getRole(isrole));
        // XXX: ${Grantee} quoted / unquoted grantee name
        arguments.put("Grantee", support.enquoteIdentifier(grantee, sensitive));
        return arguments;
    }

    public static Map<String, Object> getAlterRoleArguments(final NamedSupport support,
                                                            final String role1,
                                                            final String role2,
                                                            final boolean isrole,
                                                            final String role,
                                                            final boolean sensitive) {
        Map<String, Object> arguments = new HashMap<>();
        // XXX: ${Grantor} quoted / unquoted role name
        arguments.put("Grantor", support.enquoteIdentifier(role1, sensitive));
        // XXX: ${RoleType} unquoted literal
        if (role != null) {
            arguments.put("RoleType", role);
        } else {
            arguments.put("RoleType", getRole(isrole));
        }
        // XXX: ${Grantee} quoted / unquoted role name
        arguments.put("Grantee", support.enquoteIdentifier(role2, sensitive));
        return arguments;
    }

    private static String getRole(final boolean isrole) {
        String role;
        if (isrole) {
            role = "ROLE";
        } else {
            role = "USER";
        }
        return role;
    }

}
