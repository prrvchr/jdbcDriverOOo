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
package io.github.prrvchr.uno.driver;

import java.lang.reflect.Field;

import com.sun.star.lang.XSingleComponentFactory;
import com.sun.star.lib.uno.helper.Factory;

/**
 * Component main registration class.
 * 
 * <p><strong>This class should not be modified.</strong></p>
 * 
 * @author Cedric Bosdonnat aka. cedricbosdo
 *
 */
public class RegistrationHandler {

    /**
    * Get a component factory for the implementations handled by this class.
    *
    * <p>This method retrieve the Class object associated with the class with the given
    * <code>implementation</code> String parameter. If this class has a <code>m_serviceNames</code>
    * static field then the list of its services will be used, otherwise the <code>implementation</code>
    * parameter will be the only entry in the list of supported services.
    * <strong>This method should not be modified.</strong></p>
    *
    * @param implementation the name of the implementation to create.
    *
    * @return the factory which can create the implementation.
    */
    public static XSingleComponentFactory __getComponentFactory(final String implementation) {
        Class<?> clazz = null;
        try {
            clazz = Class.forName(implementation);
        } catch (ClassNotFoundException e) {
            // Nothing to do: skip
            System.err.println("Error happened");
            e.printStackTrace();
        }
        XSingleComponentFactory factory = null;
        if (clazz != null) {
            String fieldName = "m_serviceNames";
            String [] services = null;
            try {
                int i = 0;
                Field[] fields = clazz.getDeclaredFields();
                while (i < fields.length && services == null) {
                    Field field = fields[i];
                    if (field.getName().equals(fieldName)) {
                        field.setAccessible(true);
                        services = (String[]) field.get(null);
                    }
                    i++;
                }
            } catch (SecurityException | IllegalArgumentException | IllegalAccessException e) {
                // Nothing to do: skip
                System.err.println("Error happened");
                e.printStackTrace();
            }
            if (services == null) {
                services = new String[] {implementation};
                String template = "No <%s> static field, defaulting to: {%s}";
                System.err.println(String.format(template, fieldName, implementation));
            }
            factory = Factory.createComponentFactory(clazz, services);
        }
        return factory;
    }

}
