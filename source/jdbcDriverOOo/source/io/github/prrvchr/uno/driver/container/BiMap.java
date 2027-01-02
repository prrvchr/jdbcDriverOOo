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
package io.github.prrvchr.uno.driver.container;


import io.github.prrvchr.uno.sdbcx.Descriptor;

public interface BiMap<T extends Descriptor> {

    int getIndex(String value);

    String getName(int index);

    int[] getEnumerationOrder();

    void clear();

    public boolean hasByName(String name);

    public boolean isEmpty();

    public int getCount();

    T getByIndex(int index);

    T getByName(String name);

    String[] getElementNames();

    T addElement(String name, T element);

    void setElement(int index, T element);

    T removeElement(int index);

    T renameElement(String oldname, String newname);

}