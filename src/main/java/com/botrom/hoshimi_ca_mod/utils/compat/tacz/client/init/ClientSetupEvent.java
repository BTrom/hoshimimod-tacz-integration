package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.init;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.registry.ModBlocks;
import com.botrom.hoshimi_ca_mod.registry.ModItems;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.other.ThirdPersonManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gui.overlay.*;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.input.GunInputHandler;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.renderer.scope.ScopeLensRenderer;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.ClientAssetsManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.sound.SoundPlayManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.tooltip.*;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.ar.ARCompat;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.controllable.ControllableCompat;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.playeranimator.PlayerAnimatorCompat;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.shouldersurfing.ShoulderSurfingCompat;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.inventory.tooltip.*;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.item.AmmoBoxItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

import static net.minecraftforge.client.gui.overlay.VanillaGuiOverlay.CROSSHAIR;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT, modid = HoshimiCulinaryMod.MOD_ID)
public class ClientSetupEvent {
    @SubscribeEvent
    public static void onRegisterShaders(RegisterShadersEvent event) {
        ScopeLensRenderer.registerShader(event);
    }

    @SubscribeEvent
    public static void onClientSetup(RegisterKeyMappingsEvent event) {
        // 注册键位
        GunInputHandler.registerKeyMappings(event);
    }

    @SubscribeEvent
    public static void onClientSetup(RegisterClientTooltipComponentFactoriesEvent event) {
        // 注册文本提示
        event.register(GunTooltip.class, ClientGunTooltip::new);
        event.register(AmmoBoxTooltip.class, ClientAmmoBoxTooltip::new);
        event.register(AmmoStorageTooltip.class, ClientAmmoStorageTooltip::new);
        event.register(AttachmentItemTooltip.class, ClientAttachmentItemTooltip::new);
        event.register(BlockItemTooltip.class, ClientBlockItemTooltip::new);
    }

    @SubscribeEvent
    public static void onRegisterGuiOverlays(RegisterGuiOverlaysEvent event) {
        // 注册 HUD
        event.registerAboveAll("tac_gun_hud_overlay", new GunHudOverlay());
        event.registerAboveAll("tac_heat_bar", new HeatBarOverlay());
        event.registerAboveAll("tac_kill_amount_overlay", new KillAmountOverlay());
        event.registerAbove(CROSSHAIR.id(), "tac_interact_key_overlay", new InteractKeyTextOverlay());
        event.registerAbove(CROSSHAIR.id(), "tac_display_case_lock_hint", new DisplayCaseLockHintOverlay());

    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        // 注册自己的的硬编码第三人称动画
        event.enqueueWork(ThirdPersonManager::registerDefault);

        // 注册颜色
        event.enqueueWork(() -> Minecraft.getInstance().getItemColors().register(AmmoBoxItem::getColor, ModItems.AMMO_BOX.get()));

        // 注册变种
        // noinspection deprecation
        event.enqueueWork(() -> ItemProperties.register(ModItems.AMMO_BOX.get(), AmmoBoxItem.PROPERTY_NAME, AmmoBoxItem::getStatue));

        event.enqueueWork(() -> ItemBlockRenderTypes.setRenderLayer(ModBlocks.GUN_DISPLAY_CASE.get(), RenderType.cutout()));

        // 初始化自己的枪包下载器
//        event.enqueueWork(ClientGunPackDownloadManager::init);

//        // 与 player animator 的兼容
//        event.enqueueWork(PlayerAnimatorCompat::init);

        // 与 Shoulder Surfing Reloaded 的兼容
        event.enqueueWork(ShoulderSurfingCompat::init);

        // 与 Controllable 的兼容
        event.enqueueWork(ControllableCompat::init);

		// 与 Accelerated Rendering 的兼容
		event.enqueueWork(ARCompat::init);
    }

    @SubscribeEvent
    public static void onClientResourceReload(RegisterClientReloadListenersEvent event) {
        PlayerAnimatorCompat.init();
        event.registerReloadListener((barrier, resourceManager, preparationProfiler, reloadProfiler, backgroundExecutor, gameExecutor) ->
                barrier.wait(Void.TYPE).thenRunAsync(SoundPlayManager::clearSoundResourceCache, gameExecutor));
        ClientAssetsManager.INSTANCE.reloadAndRegister(event::registerReloadListener);
        if (PlayerAnimatorCompat.isInstalled()) {
            PlayerAnimatorCompat.registerReloadListener(event::registerReloadListener);
        }
    }
}
