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
package io.github.prrvchr.uno.sdbc;

import com.sun.star.lib.uno.helper.WeakBase;
import com.sun.star.sdbc.SQLException;
import com.sun.star.sdbc.XRef;

import io.github.prrvchr.uno.helper.UnoHelper;


public final class Ref
    extends WeakBase
    implements XRef {

    private java.sql.Ref mRef;

    // The constructor method:
    public Ref(java.sql.Ref ref) {
        mRef = ref;
    }

    @Override
    public String getBaseTypeName()
        throws SQLException {
        try {
            return mRef.getBaseTypeName();
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }


}
