package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.block;

import com.botrom.hoshimi_ca_mod.utils.Utils;
import com.google.gson.annotations.SerializedName;
import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class BlockData {
    @NotNull
    @SerializedName("filter")
    private ResourceLocation filter = Utils.createResourceLocation("default");

    @SerializedName("tabs")
    private List<TabConfig> tabs = new ArrayList<>();

    @NotNull
    public ResourceLocation getFilter() {
        return filter;
    }

    @NotNull
    public List<TabConfig> getTabs() {
        return tabs.isEmpty() ? TabConfig.DEFAULT_TABS : tabs;
    }
}
