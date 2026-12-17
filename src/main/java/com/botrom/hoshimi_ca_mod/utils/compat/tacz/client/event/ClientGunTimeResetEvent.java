package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.event;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.gameplay.IClientPlayerGunOperator;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.animation.screen.RefitTransform;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gameplay.LocalPlayerDataHolder;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gui.overlay.GunHudOverlay;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gui.overlay.KillAmountOverlay;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.model.functional.MuzzleFlashRender;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.particle.MuzzleParticleManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.particle.ThirdPersonMuzzleParticleManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.renderer.other.GunHurtBobTweak;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.renderer.scope.ScopeLensRenderer;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.pojo.display.gun.RangefinderManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.util.time.GunTime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Clears timestamps tied to a client world after SBM resets its animation clock. */
@Mod.EventBusSubscriber(value = Dist.CLIENT, modid = HoshimiCulinaryMod.MOD_ID)
public final class ClientGunTimeResetEvent {
    private ClientGunTimeResetEvent() {
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ScopeLensRenderer.close();
        LocalPlayer player = Minecraft.getInstance().player;
        if (player != null) {
            LocalPlayerDataHolder dataHolder = IClientPlayerGunOperator.fromLocalPlayer(player).getDataHolder();
            dataHolder.cancelShootFutures();
            dataHolder.resetAmmoCountCache();
        }
        GunTime.resetEpoch();
        LocalPlayerDataHolder.clientClickButtonTimestamp = -1L;
        RefitTransform.resetTimestamps();
        RenderCrosshairEvent.resetTimestamps();
        KillAmountOverlay.resetTimestamp();
        ClientHitMark.resetTimestamp();
        GunHudOverlay.resetTimestamp();
        FirstPersonRenderGunEvent.resetTimestamps();
        CameraSetupEvent.resetTimestamp();
        MuzzleFlashRender.resetTimestamps();
        MuzzleParticleManager.resetMuzzleLight();
        ThirdPersonMuzzleParticleManager.resetTimestamps();
        RangefinderManager.resetTimestamps();
        GunHurtBobTweak.resetTimestamp();
    }
}
