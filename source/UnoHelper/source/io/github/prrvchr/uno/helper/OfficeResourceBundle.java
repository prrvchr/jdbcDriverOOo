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

import com.sun.star.container.NoSuchElementException;
import com.sun.star.lang.NullPointerException;
import com.sun.star.resource.MissingResourceException;
import com.sun.star.resource.XStringResourceResolver;
import com.sun.star.uno.Exception;
import com.sun.star.uno.XComponentContext;


public class OfficeResourceBundle
    implements AutoCloseable {

    private XComponentContext mContext;
    private String mIdentifier;
    private String mPath;
    private String mBasename;
    private boolean mAttempted;
    private XStringResourceResolver mResolver;

    /** constructs a resource bundle.
        @param  context
            the component context to operate in
        @param  identifier
            the identifier of the extension
        @param  path
            the path of resource file
        @param  basename
            the base name of the resource file which should be accessed
        @throws com.sun.star.lang.NullPointerException
            if the given component context is null
     */
    public OfficeResourceBundle(XComponentContext context,
                                String identifier,
                                String path,
                                String basename)
        throws NullPointerException {
        if (context == null) {
            throw new NullPointerException();
        }
        mContext = context;
        mIdentifier = identifier;
        mPath = path;
        mBasename = basename;
        mAttempted = false;
    }

    @Override
    public void close() {
        UnoHelper.disposeComponent(mResolver);
    }

    /**
     * Return the bundle's base name as passed to the constructor.
     *
     * @return the base name as String
     */
    public String getBaseName() {
        return mBasename;
    }

    /**
     * Return the extension identifier name as passed to the constructor.
     *
     * @return the identifier name as String
     */
    public String getIdentifier() {
        return mIdentifier;
    }

    /** loads the string with the given resource id from the resource bundle.
     * @param id the id of the string to load
     *
     * @return
     *       the requested resource string. If no string with the given id exists
     *       in the resource bundle,an empty string is returned.
     * @throws Exception 
     * @throws NoSuchElementException 
     * @throws MissingResourceException 
     */
    public String loadString(int id)
        throws MissingResourceException,
               NoSuchElementException,
               Exception {
        synchronized (this) {
            String string = "";
            if (loadResolver()) {
                string =  mResolver.resolveString(getStringResourceKey(id));
            }
            return string;
        }
    }

    /** determines whether the resource bundle has a string with the given id.
     * @param  id the id of the string whose existence is to be checked
     * @return
     *       true if and only if a string with the given ID exists in the resource
     *       bundle.
     * @throws Exception 
     * @throws NoSuchElementException 
    */
    public boolean hasString( int id )
        throws NoSuchElementException,
               Exception {
        synchronized (this) {
            boolean has = false;
            if (loadResolver()) {
                has = mResolver.hasEntryForId(getStringResourceKey(id));
            }
            return has;
        }
    }

    private String getStringResourceKey(int id) {
        return Integer.toString(id);
    }

    private boolean loadResolver()
        throws NoSuchElementException,
               Exception {
        boolean loaded = false;
        if (!mAttempted) {
            mAttempted = true;
            XStringResourceResolver resolver = UnoHelper.getResourceResolver(mContext, mIdentifier, mPath, mBasename);
            if (resolver != null) {
                mResolver = resolver;
            }
        }
        loaded = mResolver != null;
        return loaded;
    }

}
