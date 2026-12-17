package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo;

import com.botrom.hoshimi_ca_mod.utils.Utils;
import com.google.gson.annotations.SerializedName;
import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.Nullable;

public class BlockIndexPOJO {
    @SerializedName("name")
    private String name;

    @SerializedName("display")
    private ResourceLocation display;

    @SerializedName("data")
    private ResourceLocation data;

    @SerializedName("id")
    private ResourceLocation id = Utils.createResourceLocation("gun_smith_table");

    @SerializedName("stack_size")
    private int stackSize;

    @SerializedName("tooltip")
    @Nullable
    private String tooltip;

    public String getName() {
        return name;
    }

    public ResourceLocation getId() {
        return id;
    }

    public ResourceLocation getDisplay() {
        return display;
    }

    public int getStackSize() {
        return stackSize;
    }

    public ResourceLocation getData() {
        return data;
    }

    @Nullable
    public String getTooltip() {
        return tooltip;
    }
}
