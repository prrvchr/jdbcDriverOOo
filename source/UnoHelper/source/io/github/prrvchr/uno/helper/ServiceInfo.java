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
package io.github.prrvchr.uno.helper;


public final class ServiceInfo {

    // com.sun.star.lang.XServiceInfo:
    public static String getImplementationName(final String name) {
        return name;
    }

    public static String[] getSupportedServiceNames(final String[] services) {
        return services.clone();
    }

    public static boolean supportsService(final String[] services,
                                          final String service) {
        boolean support = false;
        for (String s : services) {
            if (service.equals(s)) {
                support = true;
                break;
            }
        }
        return support;
    }

}
