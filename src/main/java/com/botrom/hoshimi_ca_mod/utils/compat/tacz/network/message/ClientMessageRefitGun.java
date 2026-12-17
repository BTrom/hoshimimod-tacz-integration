package com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.message;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.advancement.GunRefitTrigger;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IAttachment;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IGun;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.attachment.AttachmentType;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.NetworkHandler;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentPropertyManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.util.VirtualOemAttachment;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ClientMessageRefitGun {
    private final int attachmentSlotIndex;
    private final int gunSlotIndex;
    private final AttachmentType attachmentType;

    public ClientMessageRefitGun(int attachmentSlotIndex, int gunSlotIndex, AttachmentType attachmentType) {
        this.attachmentSlotIndex = attachmentSlotIndex;
        this.gunSlotIndex = gunSlotIndex;
        this.attachmentType = attachmentType;
    }

    public static void encode(ClientMessageRefitGun message, FriendlyByteBuf buf) {
        buf.writeInt(message.attachmentSlotIndex);
        buf.writeInt(message.gunSlotIndex);
        buf.writeEnum(message.attachmentType);
    }

    public static ClientMessageRefitGun decode(FriendlyByteBuf buf) {
        return new ClientMessageRefitGun(buf.readInt(), buf.readInt(), buf.readEnum(AttachmentType.class));
    }

    public static void handle(ClientMessageRefitGun message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            context.enqueueWork(() -> {
                ServerPlayer player = context.getSender();
                if (player == null) {
                    return;
                }
                Inventory inventory = player.getInventory();
                ItemStack attachmentItem = inventory.getItem(message.attachmentSlotIndex);
                ItemStack gunItem = inventory.getItem(message.gunSlotIndex);
                IGun iGun = IGun.getIGunOrNull(gunItem);
                if (iGun != null) {
                    // 服务端校验配件锁
                    if (iGun.hasAttachmentLock(gunItem)) {
                        return;
                    }
                    if (iGun.allowAttachment(gunItem, attachmentItem)) {
                        // 使用配件物品自身的真实类型，而非客户端传入的 attachmentType
                        IAttachment iAttachment = IAttachment.getIAttachmentOrNull(attachmentItem);
                        if (iAttachment == null) {
                            return;
                        }
                        AttachmentType realType = iAttachment.getType(attachmentItem);
                        ItemStack oldAttachmentItem = iGun.getAttachment(gunItem, realType);
                        ItemStack beforeRefit = gunItem.copy();
                        iGun.installAttachment(gunItem, attachmentItem);
                        GunRefitTrigger.INSTANCE.trigger(player, beforeRefit, gunItem);
                        // 刷新配件数据
                        AttachmentPropertyManager.postChangeEvent(player, gunItem);
                        inventory.setItem(message.attachmentSlotIndex, VirtualOemAttachment.isMarked(oldAttachmentItem) ? ItemStack.EMPTY : oldAttachmentItem);
                        // 如果卸载的是扩容弹匣，吐出所有子弹
                        if (realType == AttachmentType.EXTENDED_MAG) {
                            iGun.dropAllAmmo(player, gunItem);
                        }
                        player.inventoryMenu.broadcastChanges();
                        NetworkHandler.sendToClientPlayer(new ServerMessageRefreshRefitScreen(), player);
                    }
                }
            });
        }
        context.setPacketHandled(true);
    }

}
