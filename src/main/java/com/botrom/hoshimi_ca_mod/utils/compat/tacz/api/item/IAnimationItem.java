package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item;

import net.minecraft.world.item.ItemStack;

public interface IAnimationItem {
    /**
     *
     * @param stack1 2
     * @param stack2 2
     * @return
     */
    boolean isSame(ItemStack stack1, ItemStack stack2);

    static boolean matchesIgnoreCount(ItemStack pStack, ItemStack pOther) {
        if (pStack == pOther) {
            return true;
        } else {
            return ItemStack.isSameItemSameTags(pStack, pOther);
        }
    }
}
