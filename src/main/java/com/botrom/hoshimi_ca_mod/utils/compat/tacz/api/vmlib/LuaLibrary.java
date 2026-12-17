package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.vmlib;

import org.luaj.vm2.LuaValue;

public interface LuaLibrary {
    void install(LuaValue chunk);
}
