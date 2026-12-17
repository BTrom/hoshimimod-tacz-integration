package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.event;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.TimelessAPI;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common.EntityHurtByGunEvent;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common.EntityKillByGunEvent;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gui.overlay.KillAmountOverlay;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.sound.SoundPlayManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.config.client.RenderConfig;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.entity.TargetMinecart;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.util.time.GunTime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class ClientHitMark {
    public static long lastHitTimestamp = -1;
    public static float damageAmount = 0;
    @SubscribeEvent
    public static void onEntityHurt(EntityHurtByGunEvent.Post event) {
        LogicalSide logicalSide = event.getLogicalSide();
        if (logicalSide != LogicalSide.CLIENT) {
            return;
        }
        LivingEntity attacker = event.getAttacker();
        LocalPlayer player = Minecraft.getInstance().player;
        Entity hurtEntity = event.getHurtEntity();
        if (player != null && player.equals(attacker) && hurtEntity!=null) {
            ResourceLocation gunId = event.getGunId();
            ResourceLocation gunDisplayId = event.getGunDisplayId();
            RenderCrosshairEvent.markHitTimestamp();
            if (event.isHeadShot()) {
                RenderCrosshairEvent.markHeadShotTimestamp();
                TimelessAPI.getGunDisplay(gunDisplayId, gunId).ifPresent(index -> SoundPlayManager.playHeadHitSound(player, index));
            } else {
                TimelessAPI.getGunDisplay(gunDisplayId, gunId).ifPresent(index -> SoundPlayManager.playFleshHitSound(player, index));
            }

            if(hurtEntity instanceof TargetMinecart){
                if (GunTime.isWithin(lastHitTimestamp, RenderConfig.DAMAGE_COUNTER_RESET_TIME.get())) {
                    damageAmount += event.getAmount();
                } else {
                    damageAmount = event.getAmount();
                }
                float distance = player.distanceTo(event.getHurtEntity());
                player.displayClientMessage(Component.translatable("message.tacz.target_minecart.hit", String.format("%.1f", damageAmount), String.format("%.2f", distance)), true);

                lastHitTimestamp = GunTime.nowMillis();
            }
        }
    }

    @SubscribeEvent
    public static void onEntityKill(EntityKillByGunEvent event) {
        LogicalSide logicalSide = event.getLogicalSide();
        if (logicalSide != LogicalSide.CLIENT) {
            return;
        }
        LivingEntity attacker = event.getAttacker();
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null && player.equals(attacker)) {
            RenderCrosshairEvent.markKillTimestamp();
            KillAmountOverlay.markTimestamp();
            TimelessAPI.getGunDisplay(event.getGunDisplayId(), event.getGunId()).ifPresent(index -> SoundPlayManager.playKillSound(player, index));
            if (event.isHeadShot()) {
                RenderCrosshairEvent.markHeadShotTimestamp();
            }
        }
    }

    public static void resetTimestamp() {
        lastHitTimestamp = -1;
        damageAmount = 0;
    }
}
