package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.serialize;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.index.CommonGunIndex;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.GunIndexPOJO;

import java.lang.reflect.Type;

public class CommonGunIndexSerializer implements JsonDeserializer<CommonGunIndex> {
    @Override
    public CommonGunIndex deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        try {
            GunIndexPOJO pojo = context.deserialize(json, GunIndexPOJO.class);
            return CommonGunIndex.getInstance(pojo);
        } catch (IllegalArgumentException e) {
            throw new JsonParseException(e.getMessage());
        }
    }
}
