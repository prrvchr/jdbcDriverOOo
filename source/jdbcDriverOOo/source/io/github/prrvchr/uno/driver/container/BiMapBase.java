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
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import io.github.prrvchr.uno.sdbcx.Descriptor;


public class BiMapBase<T extends Descriptor>
    implements BiMap<T> {

    private List<T> mElement;
    private Set<String> mNames;
    private List<String> mOrder;
    private List<String> mIndex;

    public BiMapBase(Comparator<String> comparator, String[] data) {
        mElement = new ArrayList<>();
        mNames = new TreeSet<>(comparator);
        mIndex = new ArrayList<>();
        for (String value : data) {
            mNames.add(value);
            mIndex.add(value);
            mElement.add(null);
        }
        mOrder = getOrder();
    }
    public BiMapBase(Comparator<String> comparator) {
        mElement = new ArrayList<>();
        mNames = new TreeSet<>(comparator);
        mIndex = new ArrayList<>();
        mOrder = new ArrayList<>();
    }

    @Override
    public int getIndex(String value) {
        return mOrder.indexOf(value);
    }

    @Override
    public String getName(int index) {
        return  mOrder.get(index);
    }

    @Override
    public int[] getEnumerationOrder() {
        int[] orders = new int[mOrder.size()];
        int i = 0;
        for (String value : mOrder) {
            orders[i++] = mIndex.indexOf(value);
        }
        return orders;
    }

    @Override
    public void clear() {
        clearElements();
        mNames.clear();
        mOrder.clear();
        mIndex.clear();
    }

    @Override
    public boolean hasByName(String name) {
        return mNames.contains(name);
    }

    @Override
    public boolean isEmpty() {
        return mNames.isEmpty();
    }

    @Override
    public int getCount() {
        return mElement.size();
    }

    @Override
    public T getByIndex(int index) {
        return mElement.get(getIndexInternal(index));
    }

    @Override
    public T getByName(String name) {
        return mElement.get(getIndexInternal(name));
    }

    @Override
    public String[] getElementNames() {
        return mOrder.toArray(new String[0]);
    }

    @Override
    public void setElement(int index, T element) {
        mElement.set(getIndexInternal(index), element);
    }

    @Override
    public T addElement(String name, T element) {
        mElement.add(element);
        mNames.add(name);
        mIndex.add(name);
        mOrder = getOrder();
        return element;
    }

    @Override
    public T removeElement(int index) {
        String name = mOrder.get(index);
        T value = mElement.remove(mIndex.indexOf(name));
        mNames.remove(name);
        mIndex.remove(name);
        mOrder = getOrder();
        return value;
    }

    @Override
    public T renameElement(String oldname, String newname) {
        mNames.remove(oldname);
        mNames.add(newname);
        int index = mIndex.indexOf(oldname);
        mIndex.set(index, newname);
        mOrder = getOrder();
        return mElement.get(index);
    }

    // XXX: get the internal index with the used index
    private int getIndexInternal(int index) {
        String name = mOrder.get(index);
        return mIndex.indexOf(name);
    }
    // XXX: get the internal index with the name
    private int getIndexInternal(String name) {
        return mIndex.indexOf(name);
    }

    private List<String> getOrder() {
        return new ArrayList<>(mNames);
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
