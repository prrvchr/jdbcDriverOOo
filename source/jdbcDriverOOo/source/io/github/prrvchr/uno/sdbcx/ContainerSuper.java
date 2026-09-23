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


import com.sun.star.container.XEnumeration;

import io.github.prrvchr.uno.driver.container.BiMap;
import io.github.prrvchr.uno.driver.container.BiMapBase;
import io.github.prrvchr.uno.driver.container.BiMapSuper;
import io.github.prrvchr.uno.driver.provider.DBTools;


public abstract class ContainerSuper<T extends Descriptor>
    extends ContainerMain<T> {


    // The constructor method:
    public ContainerSuper(String service,
                     String[] services,
                     Object lock,
                     boolean sensitive) {
        super(service, services, lock,
              new BiMapBase<T>(DBTools.getComparator(sensitive)), sensitive);
    }

    public ContainerSuper(String service,
                     String[] services,
                     Object lock,
                     boolean sensitive,
                     String[] names) {
        super(service, services, lock,
              new BiMapBase<T>(DBTools.getComparator(sensitive), names), sensitive);
    }

    public ContainerSuper(String service,
                          String[] services,
                          Object lock,
                          BiMap<T> bimap,
                          boolean sensitive) {
        super(service, services, lock, bimap, sensitive);
        new BiMapSuper<T>(DBTools.getComparator(sensitive), bimap, new String[0]);
    }

    @Override
    protected XEnumeration createEnumerationInternal() {
        return new ContainerEnumeration(this, mBimap.getEnumerationOrder());
    }

}
