package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.display.ammo;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.TransformScale;
import com.google.gson.annotations.SerializedName;

public class AmmoTransform {
    @SerializedName("scale")
    private TransformScale scale;

    public static AmmoTransform getDefault() {
        AmmoTransform ammoTransform = new AmmoTransform();
        ammoTransform.scale = TransformScale.getAmmoDefault();
        return ammoTransform;
    }

    public TransformScale getScale() {
        return scale;
    }
}
