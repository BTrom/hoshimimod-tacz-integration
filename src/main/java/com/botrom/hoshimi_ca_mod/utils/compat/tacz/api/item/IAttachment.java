package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.attachment.AttachmentType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public interface IAttachment {
    /**
     * @return  IAttachment  null
     */
    @Nullable
    static IAttachment getIAttachmentOrNull(@Nullable ItemStack stack) {
        if (stack == null) {
            return null;
        }
        if (stack.getItem() instanceof IAttachment iAttachment) {
            return iAttachment;
        }
        return null;
    }

    /**
     *  ID
     */
    @Nonnull
    ResourceLocation getAttachmentId(ItemStack attachmentStack);

    /**
     *  ID
     */
    void setAttachmentId(ItemStack attachmentStack, @Nullable ResourceLocation attachmentId);

    /**@deprecated
     */
    @Deprecated
    @Nullable
    ResourceLocation getSkinId(ItemStack attachmentStack);

    /**@deprecated
     */
    @Deprecated
    void setSkinId(ItemStack attachmentStack, @Nullable ResourceLocation skinId);

    /**
     *
     */
    int getZoomNumber(ItemStack attachmentStack);

    /**
     *
     */
    void setZoomNumber(ItemStack attachmentStack, int zoomNumber);

    /**
     *
     */
    @Nonnull
    AttachmentType getType(ItemStack attachmentStack);

    boolean hasCustomLaserColor(ItemStack attachmentStack);

    /**
     *
     * @return RGB
     */
    int getLaserColor(ItemStack attachmentStack);

    void setLaserColor(ItemStack attachmentStack, int color);
}
