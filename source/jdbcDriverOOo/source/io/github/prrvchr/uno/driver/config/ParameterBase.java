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

import java.util.List;

import io.github.prrvchr.uno.driver.helper.ComponentHelper.NamedSupport;

public abstract class ParameterBase {

    private static final String mSeparator = ", ";


    public static String getSeparator() {
        return mSeparator;
    }

    protected static String getIdentifiersAsString(final NamedSupport support,
                                                   final List<String> identifiers) {
        if (support.isCaseSensitive()) {
            for (String identifier : identifiers) {
                int index = identifiers.indexOf(identifier);
                identifiers.set(index, support.enquoteIdentifier(identifier));
            }
        }
        return String.join(mSeparator, identifiers);
    }

}