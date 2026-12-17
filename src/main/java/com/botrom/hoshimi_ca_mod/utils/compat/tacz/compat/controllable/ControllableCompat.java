package com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.controllable;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.gun.FireMode;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.ModList;

public class ControllableCompat {
    private static final String MOD_ID = "controllable";

    public static void init() {
        if (ModList.get().isLoaded(MOD_ID)) {
            ControllableInner.init();
        }
    }

    public static void onGunShoot(ItemStack gunItem, FireMode fireMode) {
        if (ModList.get().isLoaded(MOD_ID)) {
            ControllableInner.rumbleShoot(gunItem, fireMode);
        }
    }
}
