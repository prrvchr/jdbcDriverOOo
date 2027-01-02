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

import java.util.ArrayList;
import java.util.List;

import io.github.prrvchr.uno.sdbcx.Descriptor;


public class BiMapMain<T extends Descriptor>
    implements BiMap<T> {

    private List<T> mElement;
    private List<String> mNames;

    public BiMapMain(String[] data) {
        this();
        for (String value : data) {
            mNames.add(value);
            mElement.add(null);
        }
    }
    public BiMapMain() {
        mElement = new ArrayList<>();
        mNames = new ArrayList<>();
    }

    @Override
    public int getIndex(String value) {
        return mNames.indexOf(value);
    }

    @Override
    public String getName(int index) {
        return  mNames.get(index);
    }

    @Override
    public int[] getEnumerationOrder() {
        int[] orders = new int[mNames.size()];
        for (int i = 0; i < mNames.size(); i++) {
            orders[i] = i;
        }
        return orders;
    }

    @Override
    public void clear() {
        clearElements();
        mNames.clear();
    }

    @Override
    public boolean hasByName(String name) {
        return mNames.contains(name);
    }

    @Override
    public boolean isEmpty() {
        return mElement.isEmpty();
    }

    @Override
    public int getCount() {
        return mElement.size();
    }

    @Override
    public T getByIndex(int index) {
        return mElement.get(index);
    }

    @Override
    public T getByName(String name) {
        return mElement.get(mNames.indexOf(name));
    }

    @Override
    public String[] getElementNames() {
        return mNames.toArray(new String[0]);
    }

    @Override
    public void setElement(int index, T element) {
        mElement.set(index, element);
    }

    @Override
    public T addElement(String name, T element) {
        mElement.add(element);
        mNames.add(name);
        return element;
    }

    @Override
    public T removeElement(int index) {
        mNames.remove(index);
        return mElement.remove(index);

    }

    @Override
    public T renameElement(String oldname, String newname) {
        int index = mNames.indexOf(oldname);
        mNames.set(index, newname);
        return mElement.get(index);
    }

    private void clearElements() {
        for (T element : mElement) {
            if (element != null) {
                element.dispose();
            }
        }
        mElement.clear();
    }

}
