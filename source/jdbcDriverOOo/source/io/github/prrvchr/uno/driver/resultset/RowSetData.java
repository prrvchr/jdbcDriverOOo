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

import java.sql.SQLException;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.List;
import java.util.Map;


public class RowSetData {

    private Map<Integer, List<String>> mKeys;
    private Map<String, List<SimpleImmutableEntry<Integer, String>>> mValues;

    public RowSetData(Map<Integer, List<String>> keys,
                      Map<String, List<SimpleImmutableEntry<Integer, String>>> values)
        throws SQLException {
        mKeys = keys;
        mValues = values;
    }

    // XXX: A custom key is required to bind mKeys and mValues
    public static String getDataKey(int index, String value) {
        return String.format("%s=%s", index, value);
    }

    public boolean hasEntry(int index, String key) {
        return mKeys.containsKey(index) && mKeys.get(index).contains(key);
    }

    public List<SimpleImmutableEntry<Integer, String>> getValue(String key) {
        return mValues.get(key);
    }

    public boolean isDeletableRow(String key) {
        return !mValues.containsKey(key);
    }

    public Map<Integer, List<String>> getKeys() {
        return mKeys;
    }

    public Map<String, List<SimpleImmutableEntry<Integer, String>>> getValues() {
        return mValues;
    }

}
