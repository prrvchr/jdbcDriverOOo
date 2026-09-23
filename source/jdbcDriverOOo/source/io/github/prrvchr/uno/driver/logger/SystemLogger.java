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
package io.github.prrvchr.uno.driver.logger;

import java.io.Writer;
import java.lang.System.Logger;


public abstract class SystemLogger {

    private static final Logger sLOGGER = null;

    public static final class LoggingWriter
        extends Writer {
        @Override
        public void write(final char[] cbuf, final int off, final int len) {
            if (len > 1) {
                sLOGGER.log(Logger.Level.INFO, new String(cbuf, off, len));
            }
        }

        @Override
        public void flush() {
            // noop.
        }

        @Override
        public void close() {
            // noop.
        }
    }

    public static Writer getLogger() {
        return new LoggingWriter();
    }

}
