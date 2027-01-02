#!
# -*- coding: utf-8 -*-

"""
╔════════════════════════════════════════════════════════════════════════════════════╗
║                                                                                    ║
║   Copyright (c) 2020-27 https://prrvchr.github.io                                  ║
║                                                                                    ║
║   This Source Code Form is subject to the terms of the Mozilla Public              ║
║   License, v. 2.0. If a copy of the MPL was not distributed with this              ║
║   file, You can obtain one at https://mozilla.org/MPL/2.0/.                        ║
║                                                                                    ║
╚════════════════════════════════════════════════════════════════════════════════════╝
"""

from com.sun.star.sdbc import SQLException

from .setup.setupcheck import Check

from .configuration import g_agent
from .configuration import g_extension
from .configuration import g_java
from .configuration import g_protocol
from .configuration import g_script
from .configuration import g_service


def isSetupValid(ctx):
    java = g_extension, g_java, g_script
    return Check.isValid(ctx, java=java)


def getSetupState(ctx):
    java = g_extension, g_java, g_script
    return Check.getState(ctx, java=java)


def checkSetup(ctx, source):
    java = g_extension, g_java, g_script
    agent = g_service, g_protocol, g_agent
    state = Check.getState(ctx, java=java, agent=agent, python=True)
    if not state.runnable:
        raise SQLException(state.getMessage(ctx), source, '08001', state.code, None)
