package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gameplay;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.TimelessAPI;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.statemachine.AnimationStateMachine;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common.GunFireSelectEvent;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IGun;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.gun.AbstractGunItem;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.animation.statemachine.GunAnimationConstant;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.sound.SoundPlayManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.NetworkHandler;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.message.ClientMessagePlayerFireSelect;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentPropertyManager;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.LogicalSide;

public class LocalPlayerFireSelect {
    private final LocalPlayerDataHolder data;
    private final LocalPlayer player;

    public LocalPlayerFireSelect(LocalPlayerDataHolder data, LocalPlayer player) {
        this.data = data;
        this.player = player;
    }

    public void fireSelect() {
        // 检查状态锁及蓄力状态
        if (data.clientStateLock || data.isCharging) {
            return;
        }
        // 暂定为主手
        ItemStack mainHandItem = player.getMainHandItem();
        if (!(mainHandItem.getItem() instanceof IGun iGun)) {
            return;
        }
        if (MinecraftForge.EVENT_BUS.post(new GunFireSelectEvent(player, player.getMainHandItem(), LogicalSide.CLIENT))) {
            return;
        }

        TimelessAPI.getGunDisplay(mainHandItem).ifPresent(gunIndex -> {
            // 播放音效
            SoundPlayManager.playFireSelectSound(player, gunIndex);
            // 发送切换开火模式的数据包，通知服务器
            NetworkHandler.CHANNEL.sendToServer(new ClientMessagePlayerFireSelect());
            // 客户端切换开火模式
            if (iGun instanceof AbstractGunItem logicGun) {
                logicGun.fireSelect(null, mainHandItem);
            }
            AttachmentPropertyManager.postChangeEvent(player, mainHandItem);
            // 动画状态机转移状态
            AnimationStateMachine<?> animationStateMachine = gunIndex.getAnimationStateMachine();
            if (animationStateMachine != null) {
                animationStateMachine.trigger(GunAnimationConstant.INPUT_FIRE_SELECT);
            }
        });
    }
}
