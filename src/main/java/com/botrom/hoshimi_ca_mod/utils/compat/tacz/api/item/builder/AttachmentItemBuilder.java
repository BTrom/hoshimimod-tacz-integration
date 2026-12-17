package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.builder;

import com.botrom.hoshimi_ca_mod.registry.ModItems;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.DefaultAssets;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IAttachment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class AttachmentItemBuilder {
    private int count = 1;
    private ResourceLocation attachmentId = DefaultAssets.DEFAULT_ATTACHMENT_ID;

    private AttachmentItemBuilder() {
    }

    public static AttachmentItemBuilder create() {
        return new AttachmentItemBuilder();
    }

    public AttachmentItemBuilder setCount(int count) {
        this.count = Math.max(count, 1);
        return this;
    }

    public AttachmentItemBuilder setId(ResourceLocation id) {
        this.attachmentId = id;
        return this;
    }

    @Deprecated
    public AttachmentItemBuilder setSkinId(ResourceLocation skinId) {
        return this;
    }

    public ItemStack build() {
        ItemStack attachment = new ItemStack(ModItems.ATTACHMENT.get(), this.count);
        if (attachment.getItem() instanceof IAttachment iAttachment) {
            iAttachment.setAttachmentId(attachment, this.attachmentId);
        }
        return attachment;
    }
}
