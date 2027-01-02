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
/**************************************************************
 * 
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 * 
 *   http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 * 
 *************************************************************/
package io.github.prrvchr.uno.helper;

import com.sun.star.lang.NullPointerException;
import com.sun.star.uno.XComponentContext;

/**
 * helper class for accessing resources shared by different libraries
 * in the connectivity module.
 */
public class SharedResources {
    private static SharedResources INSTANCE;
    private static OfficeResourceBundle BUNDLE;
    private static int REFCOUNT = 0;

    // The private constructor method:
    private SharedResources(XComponentContext context,
                            String identifier,
                            String path,
                            String basename) {
        try {
            BUNDLE = new OfficeResourceBundle(context, identifier, path, basename);
        } catch (NullPointerException nullPointerException) { }
    }

    // XXX: the C++ implementation gets the XComponentContext using
    // XXX: ::comphelper::getProcessServiceFactory(), we don't.
    public static synchronized void registerClient(XComponentContext context,
                                                   String identifier,
                                                   String path,
                                                   String basename) {
        if (INSTANCE == null) {
            INSTANCE = new SharedResources(context, identifier, path, basename);
        }
        ++REFCOUNT;
    }

    public static synchronized void revokeClient() {
        if (--REFCOUNT == 0) {
            BUNDLE.close();
            INSTANCE = null;
        }
    }

    public static synchronized SharedResources getInstance() {
        return INSTANCE;
    }

    /** loads a string from the shared resource file.
     * @param  id the resource ID of the string
     * @return
     *       the string from the resource file
     */
    public String getResource(int id) {
        return loadStringMessage(id);
    }

    /** loads a string from the shared resource file, and replaces all substitutes.
     * @param  id the resource ID of the string to load
     * @param  substitutes A varargs String of substitutions.
     * @return
     *       the string from the resource file, with applied string substitution
     */
    public String getResourceWithSubstitution(int id,
                                              Object... substitutes) {
        return loadStringMessage(id, substitutes);
    }

    private String loadStringMessage(int id,
                                     Object... substitutes) {
        String message = "";
        try {
            message = BUNDLE.loadString(id);
            if (substitutes.length > 0) {
                message = String.format(message, substitutes);
            }
        } catch (java.lang.Exception e) {
            message = String.format("<invalid event resource: '%s:%d'>", BUNDLE.getBaseName(), id);
        }
        return message;
    }

}
