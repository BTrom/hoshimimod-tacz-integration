package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.serialize;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.google.gson.*;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.index.CommonBlockIndex;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.BlockIndexPOJO;

import java.lang.reflect.Type;

public class CommonBlockIndexSerializer implements JsonDeserializer<CommonBlockIndex> {
    @Override
    public CommonBlockIndex deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        try {
            JsonElement target = json;
            if (json.isJsonObject()) {
                JsonObject obj = json.getAsJsonObject().deepCopy();
                if (obj.has("id") && obj.get("id").isJsonPrimitive()) {
                    String idStr = obj.get("id").getAsString();
                    if (idStr.startsWith("tacz:")) {
                        obj.addProperty("id", HoshimiCulinaryMod.MOD_ID + ":" + idStr.substring(5));
                    }
                }
                target = obj;
            }
            BlockIndexPOJO pojo = context.deserialize(target, BlockIndexPOJO.class);
            return CommonBlockIndex.getInstance(pojo);
        } catch (IllegalArgumentException e) {
            throw new JsonParseException(e.getMessage());
        }
    }
}
