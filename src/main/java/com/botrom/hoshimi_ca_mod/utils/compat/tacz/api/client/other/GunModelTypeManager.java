package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.other;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.model.BedrockGunModel;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.model.BedrockModelPOJO;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.model.BedrockVersion;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public class GunModelTypeManager {
    public static final Map<String, BiFunction<BedrockModelPOJO, BedrockVersion, ? extends BedrockGunModel>> GUN_MODEL_TYPE_MAP = new HashMap<>();

    //Map
    //
    public static synchronized void registerModelType(String typeName, BiFunction<BedrockModelPOJO, BedrockVersion, ? extends BedrockGunModel> constructor) {
        GUN_MODEL_TYPE_MAP.put(typeName, constructor);
    }

    //
    public static synchronized BiFunction<BedrockModelPOJO, BedrockVersion, ? extends BedrockGunModel> getModelInstanceConstructor(String typeName) {
        return GUN_MODEL_TYPE_MAP.getOrDefault(typeName, BedrockGunModel::new);
    }
}