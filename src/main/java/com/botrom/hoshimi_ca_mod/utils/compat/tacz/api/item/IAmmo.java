package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;

public interface IAmmo {
    /**
     * @return  IAttachment  null
     */
    @Nullable
    static IAmmo getIAmmoOrNull(@Nullable ItemStack stack) {
        if (stack == null) {
            return null;
        }
        if (stack.getItem() instanceof IAmmo iAmmo) {
            return iAmmo;
        }
        return null;
    }

    /**
     *  ID
     *
     * @param ammo
     * @return  ID
     */
    ResourceLocation getAmmoId(ItemStack ammo);

    /**
     *  ID
     */
    void setAmmoId(ItemStack ammo, @Nullable ResourceLocation ammoId);

    /**
     *
     *
     * @param gun
     * @param ammo
     * @return
     */
    boolean isAmmoOfGun(ItemStack gun, ItemStack ammo);
}
