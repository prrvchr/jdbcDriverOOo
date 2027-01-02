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
import com.sun.star.uno.AnyConverter;

import io.github.prrvchr.uno.sdb.Role;


public class RoleListener<T extends Role>
    implements XContainerListener {

    private RoleContainer<T> mContainer;

    public RoleListener(RoleContainer<T> container) {
        mContainer = container;
    }

    @Override
    public void disposing(EventObject event) {
        System.out.println("RoleListener.disposing()");
    }

    @Override
    public void elementInserted(ContainerEvent event) {
        System.out.println("RoleListener.elementInserted()");
    }

    @Override
    public void elementRemoved(ContainerEvent event) {
        System.out.println("RoleListener.elementRemoved() 1");
        String name = AnyConverter.toString(event.Accessor);
        if (mContainer.hasByName(name)) {
            mContainer.removeContainerElement(name, false);
        }
        System.out.println("RoleListener.elementRemoved() 2");
    }

    @Override
    public void elementReplaced(ContainerEvent event) {
        System.out.println("RoleListener.elementReplaced()");
    }

}
