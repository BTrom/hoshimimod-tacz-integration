package com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.kubejs.util;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IAttachment;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.item.AttachmentItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nonnull;

public class AttachmentNbtFactory extends TimelessItemNbtFactory<AttachmentItem, AttachmentNbtFactory>{

    public AttachmentNbtFactory(@Nonnull AttachmentItem item) {
        super(item);
    }

    public AttachmentNbtFactory() {
        super((AttachmentItem) TimelessItemType.ATTACHMENT.getItem());
    }

    @Deprecated
    public void setSkinId(ResourceLocation skinId) {
    }

    @Override
    public ItemStack build() {
        ItemStack stack = new ItemStack(item, count);
        if (item instanceof IAttachment iAttachment) {
            iAttachment.setAttachmentId(stack, id);
        }
        return stack;
    }
}
