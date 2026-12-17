package com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.kubejs.util;

import com.botrom.hoshimi_ca_mod.registry.ModItems;
import net.minecraft.world.item.Item;

public enum TimelessItemType {
    MODERN_KINETIC_GUN(ModItems.MODERN_KINETIC_GUN.get()),
    AMMO(ModItems.AMMO.get()),
    ATTACHMENT(ModItems.ATTACHMENT.get());

    private final Item item;

    TimelessItemType(Item item) {
        this.item = item;
    }

    public Item getItem() {
        return item;
    }
}
