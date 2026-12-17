package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.init;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.block.entity.*;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.renderer.block.*;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.renderer.entity.EntityBulletRenderer;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.renderer.entity.TargetMinecartRenderer;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.entity.EntityKineticBullet;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.entity.TargetMinecart;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEntitiesRender {
    @SubscribeEvent
    public static void onEntityRenderers(EntityRenderersEvent.RegisterRenderers evt) {
        EntityRenderers.register(EntityKineticBullet.TYPE, EntityBulletRenderer::new);
        EntityRenderers.register(TargetMinecart.TYPE, TargetMinecartRenderer::new);
        BlockEntityRenderers.register(GunSmithTableBlockEntity.TYPE, GunSmithTableRenderer::new);
        BlockEntityRenderers.register(TargetBlockEntity.TYPE, TargetRenderer::new);
        BlockEntityRenderers.register(StatueBlockEntity.TYPE, StatueRenderer::new);
        BlockEntityRenderers.register(GunPegboardBlockEntity.TYPE, GunPegboardRenderer::new);
        BlockEntityRenderers.register(GunDisplayCaseBlockEntity.TYPE, GunDisplayCaseRenderer::new);
    }
}
