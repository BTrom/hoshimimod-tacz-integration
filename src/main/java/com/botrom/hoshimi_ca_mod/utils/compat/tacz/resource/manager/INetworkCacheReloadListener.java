package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.manager;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.network.DataType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.PreparableReloadListener;

import java.util.Map;

public interface INetworkCacheReloadListener extends PreparableReloadListener {
    Map<ResourceLocation, String> getNetworkCache();

    DataType getType();
}
