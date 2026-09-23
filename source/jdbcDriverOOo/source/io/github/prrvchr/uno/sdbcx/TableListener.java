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

import com.sun.star.container.ContainerEvent;
import com.sun.star.container.XContainerListener;
import com.sun.star.lang.EventObject;


public class TableListener
    implements XContainerListener {

    public TableListener() { }

    @Override
    public void disposing(EventObject event) {
        //System.out.println("TableListener.disposing()");
    }

    @Override
    public void elementInserted(ContainerEvent event) {
        //System.out.println("TableListener.elementInserted()");
    }

    @Override
    public void elementRemoved(ContainerEvent event) {
        //String name = AnyConverter.toString(event.Accessor);
        //TableSuper table = (TableSuper) event.Element;
        //System.out.println("TableListener.elementRemoved() 1 TableName:" + table.getName() +
        //                   " - name: " + name);
        //table.getConnection().getTablesInternal().removeForeignKeyTables(table, name);
    }

    @Override
    public void elementReplaced(ContainerEvent event) {
        //System.out.println("TableListener.elementReplaced() 1");
    }

}
