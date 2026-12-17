package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

/**
 *
 */
public interface IAmmoBox {
    /**
     *  ID
     *
     * @param ammoBox
     * @return  ID
     */
    ResourceLocation getAmmoId(ItemStack ammoBox);

    /**
     *
     *
     * @param ammoBox
     * @return
     */
    int getAmmoCount(ItemStack ammoBox);

    /**
     *  ID
     */
    void setAmmoId(ItemStack ammoBox, ResourceLocation ammoId);

    /**
     *
     */
    void setAmmoCount(ItemStack ammoBox, int count);

    /**
     *
     *
     * @param gun
     * @param ammoBox
     * @return
     */
    boolean isAmmoBoxOfGun(ItemStack gun, ItemStack ammoBox);

    /**
     *
     *
     * @param ammoBox
     * @param ammoLevel
     * @return
     */
    ItemStack setAmmoLevel(ItemStack ammoBox, int ammoLevel);

    /**
     *
     *
     * @param ammoBox
     * @return  0
     */
    int getAmmoLevel(ItemStack ammoBox);

    /**
     *
     *
     * @param ammoBox
     * @return
     */
    boolean isCreative(ItemStack ammoBox);

    /**
     *
     *
     * @param ammoBox
     * @return
     */
    boolean isAllTypeCreative(ItemStack ammoBox);

    /**
     *
     *
     * @param ammoBox
     * @param isAllType
     * @return
     */
    ItemStack setCreative(ItemStack ammoBox, boolean isAllType);
}
