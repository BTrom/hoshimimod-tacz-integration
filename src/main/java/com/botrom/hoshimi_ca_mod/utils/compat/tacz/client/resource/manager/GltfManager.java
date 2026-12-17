package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.manager;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.gltf.AnimationStructure;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.ClientAssetsManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.animation.gltf.RawAnimationStructure;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.manager.LazyJsonDataManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;


public class GltfManager extends LazyJsonDataManager<AnimationStructure> {
    private static final FileToIdConverter FILE_TO_ID_CONVERTER = new FileToIdConverter("animations", ".gltf");

    public GltfManager() {
        super(AnimationStructure.class, ClientAssetsManager.GSON, FILE_TO_ID_CONVERTER, "GltfAnimationLoader",
                id -> HoshimiCulinaryMod.MOD_ID.equals(id.getNamespace()));
    }

    @Override
    protected @Nullable AnimationStructure parseJson(JsonElement element) throws JsonParseException {
        RawAnimationStructure rawStructure = getGson().fromJson(element, RawAnimationStructure.class);
        return rawStructure == null ? null : new AnimationStructure(rawStructure);
    }

    public AnimationStructure getGltfAnimation(ResourceLocation id) {
        return getData(id);
    }
}
