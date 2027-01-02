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


public class BiMapSuper<T extends Descriptor>
    implements BiMap<T> {

    private BiMap<T> mBimap;
    private Set<String> mNames;
    private List<String> mOrder;

    public BiMapSuper(Comparator<String> comparator, BiMap<T> bimap, String[] data) {
        mBimap = bimap;
        mNames = new TreeSet<>(comparator);
        for (String value : data) {
            mNames.add(value);
        }
        mOrder = getOrder();
    }
    public BiMapSuper(Comparator<String> comparator, BiMap<T> bimap) {
        mBimap = bimap;
        mNames = new TreeSet<>(comparator);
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
            orders[i++] = mOrder.indexOf(value);
        }
        return orders;
    }

    @Override
    public void clear() {
        mNames.clear();
        mOrder.clear();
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
        return mNames.size();
    }

    @Override
    public T getByIndex(int index) {
        String name = mOrder.get(index);
        return mBimap.getByName(name);
    }

    @Override
    public T getByName(String name) {
        return mBimap.getByName(name);
    }

    @Override
    public String[] getElementNames() {
        return mOrder.toArray(new String[0]);
    }

    @Override
    public void setElement(int index, T element) { }

    @Override
    public T addElement(String name, T element) {
        mNames.add(name);
        mOrder = getOrder();
        return mBimap.getByName(name);
    }

    @Override
    public T removeElement(int index) {
        String name = mOrder.get(index);
        T value = mBimap.getByName(name);
        mNames.remove(name);
        mOrder = getOrder();
        return value;
    }

    @Override
    public T renameElement(String oldname, String newname) {
        mNames.remove(oldname);
        mNames.add(newname);
        mOrder = getOrder();
        return mBimap.getByName(newname);
    }

    private List<String> getOrder() {
        return new ArrayList<>(mNames);
    }

}
