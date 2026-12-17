package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.other;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;

/**
 *
 */
public interface KeepingItemRenderer {
    /**
     *
     *
     * @param itemStack
     * @param timeMs
     */
    void keep(ItemStack itemStack, long timeMs);

    /**
     *
     */
    ItemStack getCurrentItem();

    /**
     * ItemInHandRenderer  Mixin
     * @return  ItemInHandRenderer
     */
    static KeepingItemRenderer getRenderer(){
        return (KeepingItemRenderer) Minecraft.getInstance().getEntityRenderDispatcher().getItemInHandRenderer();
    }
}
