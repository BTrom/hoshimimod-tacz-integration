package com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.manager;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.modifier.JsonProperty;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.CommonAssetsManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentPropertyManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.network.DataType;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.attachment.AttachmentData;

public class AttachmentDataManager extends CommonDataManager<AttachmentData> {

    public AttachmentDataManager() {
        super(DataType.ATTACHMENT_DATA, AttachmentData.class, CommonAssetsManager.GSON, "data/attachments", "AttachmentDataLoader");
    }

    @Override
    protected AttachmentData parseJson(JsonElement element) {
        AttachmentData data = getGson().fromJson(element, getDataClass());
        if (data != null) {
            initModifiers(data, element, getGson());
        }
        return data;
    }

    public static void initModifiers(AttachmentData data, JsonElement element, Gson gson) {
        AttachmentPropertyManager.getModifiers().forEach((key, value) -> {
            String json = gson.toJson(element);
            if (!element.isJsonObject()) {
                return;
            }
            JsonObject jsonObject = element.getAsJsonObject();
            if (jsonObject.has(key)) {
                JsonProperty<?> property = value.readJson(json);
                property.initComponents();
                data.addModifier(key, property);
            } else if (value.getOptionalFieldList().stream().anyMatch(jsonObject::has)) {
                JsonProperty<?> property = value.readJson(json);
                property.initComponents();
                data.addModifier(key, property);
            }
        });
    }
}
