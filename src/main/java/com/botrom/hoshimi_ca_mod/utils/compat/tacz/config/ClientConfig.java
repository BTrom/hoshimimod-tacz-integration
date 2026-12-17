package com.botrom.hoshimi_ca_mod.utils.compat.tacz.config;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.config.client.*;
import net.minecraftforge.common.ForgeConfigSpec;

public class ClientConfig {
    public static ForgeConfigSpec CLIENT_CONFIG_SPEC;

    public static ForgeConfigSpec init() {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        KeyConfig.init(builder);
        RenderConfig.init(builder);
        ResourceConfig.init(builder);
        SoundConfig.init(builder);
        ZoomConfig.init(builder);
        CLIENT_CONFIG_SPEC = builder.build();
        return CLIENT_CONFIG_SPEC;
    }
}
