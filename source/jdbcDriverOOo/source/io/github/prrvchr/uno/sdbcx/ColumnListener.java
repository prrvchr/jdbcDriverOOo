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
package io.github.prrvchr.uno.sdbcx;

import java.util.Iterator;

import com.sun.star.container.ContainerEvent;
import com.sun.star.container.XContainerListener;
import com.sun.star.lang.EventObject;
import com.sun.star.uno.AnyConverter;


public class ColumnListener
    implements XContainerListener {
    
    @SuppressWarnings("unused")
    private TableContainerSuper<?> mTables;

    public ColumnListener(TableContainerSuper<?> tables) {
        mTables = tables;
    }

    @Override
    public void disposing(EventObject event) {
        System.out.println("ColumnListener.disposing()");
    }

    @Override
    public void elementInserted(ContainerEvent event) {
        System.out.println("ColumnListener.elementInserted()");
    }

    @SuppressWarnings("unused")
    @Override
    public void elementRemoved(ContainerEvent event) {
        System.out.println("ColumnListener.elementRemoved() 1");
        String name = AnyConverter.toString(event.Accessor);
        ColumnMain column = (ColumnMain) event.Element;
        System.out.println("ColumnListener.elementRemoved() 2 ColumnName: " + column.getName());
        //if (mTables.isReferencedTable(column.getTableInternal())) {
            //mTables.removeReferencedColumns(column, name);
        //}
        System.out.println("ColumnListener.elementRemoved() 3");
    }

    @Override
    public void elementReplaced(ContainerEvent event) {
        String oldname =  AnyConverter.toString(event.ReplacedElement);
        String newname =  AnyConverter.toString(event.Accessor);
        ColumnMain column = (ColumnMain) event.Element;
        System.out.println("ColumnListener.elementReplaced() 1 oldName: " + oldname);
        System.out.println("ColumnListener.elementReplaced() 2 newName: " + newname);

        TableSuper table = column.getTableInternal();
        // XXX: If the renamed column is declared as index
        // XXX: we need to rename the Index column name to.
        Iterator<Index> indexes = table.getIndexesInternal().getActiveElements();
        while (indexes.hasNext()) {
            Index index = indexes.next();
            // XXX: Containers use lazy loading, updating
            // XXX: is only necessary if they have been loaded
            if (!index.isColumnsLoaded()) {
                System.out.println("ColumnListener.elementReplaced() lasy loaded Index: " + index.getName());
                continue;
            }
            IndexColumns columns = index.getColumnsInternal();
            if (columns.hasByName(oldname)) {
                columns.replaceElement(oldname, newname, false);
                System.out.println("ColumnListener.elementReplaced() 3 Column Index: " + oldname +
                                   " renamed: " + newname);
            }
        }

        System.out.println("ColumnListener.elementReplaced() 4");
        // XXX: If the renamed column is declared as primary key or foreign key
        // XXX: we need to rename the container's column names list to.
        Iterator<Key> keys = table.getKeysInternal().getActiveElements();
        while (keys.hasNext()) {
            Key key = keys.next();
            // XXX: Containers use lazy loading, updating
            // XXX: is only necessary if they have been loaded
            if (!key.isColumnsLoaded()) {
                System.out.println("ColumnListener.elementReplaced() lasy loaded Key: " + key.getName());
                continue;
            }
            KeyColumns columns = key.getColumnsInternal();
            System.out.println("ColumnListener.elementReplaced() 5 Key: " + key.getName() +
                               " - Columns: " + String.join(", ", columns.getElementNames()));
            if (columns.hasByName(oldname)) {
                columns.replaceElement(oldname, newname, false);
                System.out.println("ColumnListener.elementReplaced() 6 Key Column: " + oldname +
                                   " renamed: " + newname);
            }
        }
        System.out.println("ColumnListener.elementReplaced() 7");
    }

}
