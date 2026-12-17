package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.serialize;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.index.CommonAmmoIndex;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.AmmoIndexPOJO;

import java.lang.reflect.Type;

public class CommonAmmoIndexSerializer implements JsonDeserializer<CommonAmmoIndex> {
    @Override
    public CommonAmmoIndex deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        try {
            AmmoIndexPOJO pojo = context.deserialize(json, AmmoIndexPOJO.class);
            return CommonAmmoIndex.getInstance(pojo);
        } catch (IllegalArgumentException e) {
            throw new JsonParseException(e.getMessage());
        }
    }
}
