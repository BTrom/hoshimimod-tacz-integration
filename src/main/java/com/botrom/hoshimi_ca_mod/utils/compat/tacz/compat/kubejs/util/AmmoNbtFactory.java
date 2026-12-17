package com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.kubejs.util;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IAmmo;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.item.AmmoItem;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;

public class AmmoNbtFactory extends TimelessItemNbtFactory<AmmoItem, AmmoNbtFactory> {
    public AmmoNbtFactory(@Nonnull AmmoItem item) {
        super(item);
    }

    public AmmoNbtFactory() {
        super((AmmoItem) TimelessItemType.AMMO.getItem());
    }

    @Override
    public ItemStack build() {
        ItemStack stack = new ItemStack(item, count);
        if (item instanceof IAmmo iAmmo) {
            iAmmo.setAmmoId(stack, id);
        }
        return stack;
    }
}
