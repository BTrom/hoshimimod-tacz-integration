package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;

public interface IBlock {
    /**
     *  ID
     *
     * @param block
     * @return  ID
     */
    ResourceLocation getBlockId(ItemStack block);

    /**
     *  ID
     */
    void setBlockId(ItemStack block, @Nullable ResourceLocation blockId);
}
