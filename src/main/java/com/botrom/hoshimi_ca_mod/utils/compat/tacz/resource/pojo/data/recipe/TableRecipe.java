package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.recipe;

import com.google.gson.annotations.SerializedName;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.crafting.GunSmithTableIngredient;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.crafting.result.GunSmithTableResult;

import java.util.List;

public class TableRecipe {
    @SerializedName("materials")
    private List<GunSmithTableIngredient> materials;

    @SerializedName("result")
    private GunSmithTableResult result;

    public List<GunSmithTableIngredient> getMaterials() {
        return materials;
    }

    public GunSmithTableResult getResult() {
        return result;
    }
}
