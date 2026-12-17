package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gameplay;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.TimelessAPI;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.gameplay.IClientPlayerGunOperator;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.entity.IGunOperator;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.entity.ReloadState;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common.GunReloadEvent;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IGun;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.gun.AbstractGunItem;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.animation.statemachine.GunAnimationConstant;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.GunDisplayInstance;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.index.ClientGunIndex;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.sound.SoundPlayManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.NetworkHandler;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.message.ClientMessagePlayerCancelReload;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.message.ClientMessagePlayerReloadGun;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.gun.Bolt;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.gun.GunData;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.util.time.GunTime;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.LogicalSide;

public class LocalPlayerReload {
    private final LocalPlayerDataHolder data;
    private final LocalPlayer player;

    public LocalPlayerReload(LocalPlayerDataHolder data, LocalPlayer player) {
        this.data = data;
        this.player = player;
    }

    public void cancelReload() {
        ItemStack mainHandItem = player.getMainHandItem();
        if (!(mainHandItem.getItem() instanceof AbstractGunItem)) {
            return;
        }

        TimelessAPI.getGunDisplay(mainHandItem).ifPresent(display -> {
            // 如果没在换弹，则返回
            IGunOperator gunOperator = IGunOperator.fromLivingEntity(player);
            ReloadState reloadState = gunOperator.getSynReloadState();
            if (!reloadState.getStateType().isReloading()) {
                return;
            }
            // 发包通知服务器
            NetworkHandler.CHANNEL.sendToServer(new ClientMessagePlayerCancelReload());
            // 执行本地取消换弹逻辑
            this.cancelReload(display);
        });
    }

    public void reload() {
        // 暂定只有主手可以装弹
        ItemStack mainHandItem = player.getMainHandItem();
        if (!(mainHandItem.getItem() instanceof AbstractGunItem gunItem)) {
            return;
        }
        ResourceLocation gunId = gunItem.getGunId(mainHandItem);
        GunData gunData = TimelessAPI.getClientGunIndex(gunId).map(ClientGunIndex::getGunData).orElse(null);
        if (gunData == null) {
            return;
        }
        TimelessAPI.getGunDisplay(mainHandItem).ifPresent(display -> {
            // 检查是否为背包直读
            if (gunItem.useInventoryAmmo(mainHandItem)) {
                return;
            }
            // 蓄力期间不接受换弹，避免重置蓄力或覆盖蓄力动画
            if (data.clientStateLock || data.isCharging) {
                return;
            }
            if (GunTime.isWithin(data.clientShootTimestamp, 100)) {
                return;
            }
            // 弹药简单检查
            boolean canReload = gunItem.canReload(player, mainHandItem);
            if (IGunOperator.fromLivingEntity(player).needCheckAmmo() && !canReload) {
                return;
            }
            // 锁上状态锁
            data.lockState(operator -> operator.getSynReloadState().getStateType().isReloading());
            data.clientReloadStarting = true;
            data.chargeProgress = 0f;
            // 触发换弹事件
            if (MinecraftForge.EVENT_BUS.post(new GunReloadEvent(player, player.getMainHandItem(), LogicalSide.CLIENT))) {
                data.clientReloadStarting = false;
                return;
            }
            // 发包通知服务器
            NetworkHandler.CHANNEL.sendToServer(new ClientMessagePlayerReloadGun());
            if (gunData.isForceAimExitOnReload()) {
                IClientPlayerGunOperator.fromLocalPlayer(player).aim(false);
            }
            // 执行客户端 reload 相关内容
            this.doReload(gunItem, display, gunData, mainHandItem);
        });
    }

    private void doReload(IGun iGun, GunDisplayInstance display, GunData gunData, ItemStack mainHandItem) {
        var animationStateMachine = display.getAnimationStateMachine();
        if (animationStateMachine != null) {
            Bolt boltType = gunData.getBolt();
            boolean noAmmo;
            if (boltType == Bolt.OPEN_BOLT) {
                noAmmo = iGun.getCurrentAmmoCount(mainHandItem) <= 0;
            } else {
                noAmmo = !iGun.hasBulletInBarrel(mainHandItem);
            }
            // 触发 reload，停止播放声音
            SoundPlayManager.stopPlayGunSound();
            SoundPlayManager.playReloadSound(player, display, noAmmo);
            animationStateMachine.trigger(GunAnimationConstant.INPUT_RELOAD);
        }
    }

    private void cancelReload(GunDisplayInstance display) {
        var animationStateMachine = display.getAnimationStateMachine();
        if (animationStateMachine != null) {
            animationStateMachine.trigger(GunAnimationConstant.INPUT_CANCEL_RELOAD);
        }
    }
}
