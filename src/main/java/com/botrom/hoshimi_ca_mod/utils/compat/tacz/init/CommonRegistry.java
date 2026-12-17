package com.botrom.hoshimi_ca_mod.utils.compat.tacz.init;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.registry.ModAttributes;
import com.botrom.hoshimi_ca_mod.registry.ModItems;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.advancement.GunRefitTrigger;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.advancement.TargetHitTrigger;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.gun.GunItemManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.entity.sync.ModSyncedEntityData;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.item.ModernKineticGunItem;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.NetworkHandler;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.GunPackLoader;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

@Mod.EventBusSubscriber(modid = HoshimiCulinaryMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class CommonRegistry {
    private static boolean LOAD_COMPLETE = false;

    @SubscribeEvent
    public static void onSetupEvent(FMLCommonSetupEvent event) {
        event.enqueueWork(NetworkHandler::init);
        event.enqueueWork(ModSyncedEntityData::init);
        event.enqueueWork(TargetHitTrigger::register);
        event.enqueueWork(GunRefitTrigger::register);
        event.enqueueWork(() -> CauldronInteraction.WATER.put(ModItems.GUN_PEGBOARD.get(), CauldronInteraction.DYED_ITEM));
        event.enqueueWork(() -> CauldronInteraction.WATER.put(ModItems.GLOW_GUN_PEGBOARD.get(), CauldronInteraction.DYED_ITEM));
    }

    @SubscribeEvent
    public static void onLoadComplete(FMLLoadCompleteEvent event) {
        LOAD_COMPLETE = true;
    }

    public static boolean isLoadComplete() {
        return LOAD_COMPLETE;
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeModificationEvent event) {
        event.getTypes().forEach(type -> {
            event.add(type, ModAttributes.BULLET_RESISTANCE.get());
        });
    }

    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        event.addRepositorySource(GunPackLoader.INSTANCE);
    }

    // Add this method inside CommonRegistry:
    @SubscribeEvent
    public static void onRegister(RegisterEvent event) {
        if (event.getRegistryKey().equals(ForgeRegistries.Keys.ITEMS)) {
            GunItemManager.registerGunItem(ModernKineticGunItem.TYPE_NAME, ModItems.MODERN_KINETIC_GUN);
        }
    }
}
