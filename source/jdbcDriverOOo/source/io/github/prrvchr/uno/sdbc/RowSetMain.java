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

import javax.sql.rowset.CachedRowSet;
import com.sun.star.logging.LogLevel;
import com.sun.star.sdbc.SQLException;
import com.sun.star.uno.Any;
import com.sun.star.uno.AnyConverter;
import io.github.prrvchr.uno.driver.provider.Resources;
import io.github.prrvchr.uno.helper.UnoHelper;


public abstract class RowSetMain
    extends RowSetBase {

    // The constructor method:
    protected RowSetMain(String service,
                         String[] services,
                         ConnectionBase connection,
                         CachedRowSet rowset,
                         StatementBase statement) {
        super(service, services, connection, rowset, statement);
    }

    // com.sun.star.sdbcx.XRowLocate:
    @Override
    public Object getBookmark()
        throws SQLException {
        try {
            // XXX: Base can call getBookmark() while still on
            // XXX: the insert row. See tdf#168145
            if (mOnInsert) {
                internalMoveToCurrentRow();
            }
            // XXX: If an insert was made, we need to validate that insert.
            if (mRowInserted) {
                acceptInsert();
            }
            Object bookmark = Any.VOID;
            boolean showdeleted = getRowSet().getShowDeleted();
            getRowSet().setShowDeleted(true);
            int index = super.getRow();
            getRowSet().setShowDeleted(showdeleted);
            if (index != 0) {
                bookmark = index;
            }
            getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_RESULTSET_GET_BOOKMARK, bookmark.toString());
            return bookmark;
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    // XXX: If the bookmark could not be located, the result set will be positioned after the last record.
    // XXX: https://www.openoffice.org/api/docs/common/ref/com/sun/star/sdbcx/XRowLocate.html#moveRelativeToBookmark
    @Override
    public boolean moveRelativeToBookmark(Object bookmark, int count)
        throws SQLException {
        try {
            boolean moved = false;
            if (internalMoveToBookmark(bookmark)) {
                moved = super.relative(count);
            }
            getLogger().logprb(LogLevel.FINE, Resources.STR_LOG_RESULTSET_MOVE_RELATIVE_TO_BOOKMARK,
                               count, AnyConverter.toInt(bookmark), moved);
            if (!moved) {
                super.afterLast();
            }
            return moved;
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    // XXX: If the bookmark could not be located, the result set will be positioned after the last record.
    // XXX: https://www.openoffice.org/api/docs/common/ref/com/sun/star/sdbcx/XRowLocate.html#moveToBookmark
    @Override
    public boolean moveToBookmark(Object bookmark)
        throws SQLException {
        try {
            boolean moved = internalMoveToBookmark(bookmark);
            if (!moved) {
                super.afterLast();
            }
            return moved;
        } catch (java.sql.SQLException e) {
            throw UnoHelper.getSQLException(e, this);
        }
    }

    private boolean internalMoveToBookmark(Object bookmark) throws java.sql.SQLException {
        boolean showdeleted = getRowSet().getShowDeleted();
        getRowSet().setShowDeleted(true);
        boolean moved = mResult.absolute(AnyConverter.toInt(bookmark));
        getRowSet().setShowDeleted(showdeleted);
        return moved;
    }
}
