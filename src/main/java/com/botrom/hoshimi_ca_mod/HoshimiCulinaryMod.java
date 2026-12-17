package com.botrom.hoshimi_ca_mod;

import com.botrom.hoshimi_ca_mod.utils.*;
import com.botrom.hoshimi_ca_mod.utils.compat.alex.*;
import com.botrom.hoshimi_ca_mod.utils.compat.copper.ForgeLootTableModifier;
import com.botrom.hoshimi_ca_mod.utils.compat.pizzacraft.blockentity.content.BasinContent;
import com.botrom.hoshimi_ca_mod.utils.compat.pizzacraft.config.PizzaCraftConfig;
import com.botrom.hoshimi_ca_mod.utils.compat.pizzacraft.init.PizzaLayers;
import com.botrom.hoshimi_ca_mod.registry.*;
import com.botrom.hoshimi_ca_mod.utils.compat.salt.SaltBlockStatesAndModels;
import com.botrom.hoshimi_ca_mod.utils.compat.salt.SaltItemModels;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.resource.ResourceManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.config.ClientConfig;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.config.ServerConfig;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.init.ModContainer;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentPropertyManager;
import com.botrom.hoshimi_ca_mod.utils.compat.thesift.IchorCauldronInteractions;
import com.botrom.hoshimi_ca_mod.utils.compat.vanillabackport.ModBuiltinRegistries;
import com.botrom.hoshimi_ca_mod.utils.compat.vanillabackport.ModSurfaceRuleData;
import com.botrom.hoshimi_ca_mod.utils.compat.vanillabackport.ModValueProviders;
import com.botrom.hoshimi_ca_mod.utils.compat.vanillabackport.SpawnConditions;
import com.botrom.hoshimi_ca_mod.utils.thesift.SiftExplorationMaps;
import com.botrom.hoshimi_ca_mod.utils.thesift.SoulAbsorption;
import com.botrom.hoshimi_ca_mod.world.thesift.RiftManager;
import com.botrom.hoshimi_ca_mod.worldgen.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.config.ModConfigEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import software.bernie.geckolib.GeckoLib;
import terrablender.api.RegionType;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;

@SuppressWarnings("deprecation")
@Mod(HoshimiCulinaryMod.MOD_ID)
public class HoshimiCulinaryMod {
    public static final String MOD_ID = "hoshimimod";
    public static final Logger LOGGER = LogManager.getLogger();
    public static SimpleChannel NETWORK;
    public static final CommonProxy PROXY = DistExecutor.runForDist(() -> ClientProxy::new, () -> CommonProxy::new);
    private static int packetsRegistered;

    public static final String DEFAULT_GUN_PACK_NAME = "tacz_default_gun";

    public HoshimiCulinaryMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        GeckoLib.initialize();

        PizzaCraftConfig.register(ModLoadingContext.get());
        modEventBus.addListener(this::setup);
        modEventBus.addListener(this::onModConfigEvent);
        modEventBus.addListener(this::onFinish);

        ModEntities.ENTITIES.register(modEventBus);
        ModEffects.EFFECTS.register(modEventBus);
        ModFluids.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModBlockEntityTypes.BLOCK_ENTITY_TYPES.register(modEventBus);
        ModParticleTypes.PARTICLE_TYPES.register(modEventBus);
        SoulAbsorption.register(modEventBus);
        SiftExplorationMaps.register(modEventBus);
        ModCreativeTabs.CREATIVE_MODE_TABS.register(modEventBus);
        ModMenuTypes.MENU_TYPES.register(modEventBus);
        ModSounds.SOUND_EVENTS.register(modEventBus);
        ModRecipes.register(modEventBus);
        ModMemoryModules.register(modEventBus);
        ModContainer.CONTAINER_TYPE.register(modEventBus);
        ModSensorTypes.SENSOR_TYPES.register(modEventBus);
        ModFeatures.FEATURES.register(modEventBus);
        ModConfiguredFeatures.FEATURES.register(modEventBus);
        ModPlacedFeatures.FEATURES.register(modEventBus);
        ModTreePlacerTypes.FOLIAGE_PLACERS.register(modEventBus);
        ModTreePlacerTypes.TRUNK_PLACERS.register(modEventBus);
        ModTreePlacerTypes.TREE_DECORATORS.register(modEventBus);
        ModStructures.STRUCTURE_TYPES.register(modEventBus);
        ModStructures.STRUCTURE_PROCESSORS.register(modEventBus);
        ModLootModifiers.LOOT_MODIFIERS.register(modEventBus);
        ModStateProviders.PROVIDERS.register(modEventBus);
        ModEntityDataSerializers.SERIALIZERS.register(modEventBus);
        AMPointOfInterestRegistry.DEF_REG.register(modEventBus);
        ModAttributes.ATTRIBUTES.register(modEventBus);

        ForgeLootTableModifier.register(modEventBus);
        BiomeModifiers.NAT_BIOME_MODIFIER_SERIALIZER.register(modEventBus);
        BiomeModifiers.AM_BIOME_MODIFIERS.register(modEventBus);
        BiomeModifiers.AM_BIOME_MODIFIERS.register("am_mob_spawns", AMMobSpawnBiomeModifier::makeCodec);

        // From VanillaBackport
        ModBuiltinRegistries.COW_VARIANTS.register();
        ModBuiltinRegistries.CHICKEN_VARIANTS.register();
        ModBuiltinRegistries.PIG_VARIANTS.register();
        SpawnConditions.CONDITIONS.register();
        ModValueProviders.REGISTRIES.register();

        modEventBus.addListener(this::gatherData);
        modEventBus.addListener(this::creativeTabsInjection);

        registerDefaultExtraGunPack();
        AttachmentPropertyManager.registerModifier();

        MinecraftForge.EVENT_BUS.addListener(AncientCitySoulshaleLoot::onLoad);

        final ModLoadingContext modLoadingContext = ModLoadingContext.get();
        modLoadingContext.registerConfig(ModConfig.Type.COMMON, ConfigHolder.COMMON_SPEC, "hoshimimod_common.toml");
        modLoadingContext.registerConfig(ModConfig.Type.CLIENT, ConfigHolder.CLIENT_SPEC, "hoshimimod_client.toml");
        modLoadingContext.registerConfig(ModConfig.Type.SERVER, WingConfig.SPEC, "hoshimimod-wings-server.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, com.botrom.hoshimi_ca_mod.utils.compat.tacz.config.CommonConfig.init(), "hoshimi_tacz-common.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.SERVER, ServerConfig.init(), "hoshimi_tacz-server.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, ClientConfig.init(), "hoshimi_tacz-client.toml");
    }

    private void setup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModNetwork.registerNetworkChannel();

            ModItems.initDispenser();
            ModVanillaCompat.setup();
            BasinContent.register();

            ModFluids.initialize();
            ModFluids.registerLavaInteraction();
            IchorCauldronInteractions.register();
            RiftManager.registerGameRules();
            ModAdvancements.register();

            PROXY.init();
            PROXY.initPathfinding();
        });
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    private void creativeTabsInjection(BuildCreativeModeTabContentsEvent event) {
        // Building Blocks
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            var entries = event.getEntries();
            entries.putAfter(Items.CHERRY_BUTTON.getDefaultInstance(), ModItems.PALE_OAK_LOG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_LOG.get().getDefaultInstance(), ModItems.PALE_OAK_WOOD.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_WOOD.get().getDefaultInstance(), ModItems.STRIPPED_PALE_OAK_LOG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.STRIPPED_PALE_OAK_LOG.get().getDefaultInstance(), ModItems.STRIPPED_PALE_OAK_WOOD.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.STRIPPED_PALE_OAK_WOOD.get().getDefaultInstance(), ModItems.PALE_OAK_PLANKS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_PLANKS.get().getDefaultInstance(), ModItems.PALE_OAK_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_STAIRS.get().getDefaultInstance(), ModItems.PALE_OAK_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_SLAB.get().getDefaultInstance(), ModItems.PALE_OAK_FENCE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_FENCE.get().getDefaultInstance(), ModItems.PALE_OAK_FENCE_GATE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_FENCE_GATE.get().getDefaultInstance(), ModItems.PALE_OAK_DOOR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_DOOR.get().getDefaultInstance(), ModItems.PALE_OAK_TRAPDOOR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_TRAPDOOR.get().getDefaultInstance(), ModItems.PALE_OAK_PRESSURE_PLATE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_PRESSURE_PLATE.get().getDefaultInstance(), ModItems.PALE_OAK_BUTTON.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_BUTTON.get().getDefaultInstance(), ModItems.POPLAR_LOG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_LOG.get().getDefaultInstance(), ModItems.POPLAR_WOOD.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_WOOD.get().getDefaultInstance(), ModItems.STRIPPED_POPLAR_LOG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.STRIPPED_POPLAR_LOG.get().getDefaultInstance(), ModItems.STRIPPED_POPLAR_WOOD.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.STRIPPED_POPLAR_WOOD.get().getDefaultInstance(), ModItems.POPLAR_PLANKS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_PLANKS.get().getDefaultInstance(), ModItems.POPLAR_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_STAIRS.get().getDefaultInstance(), ModItems.POPLAR_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_SLAB.get().getDefaultInstance(), ModItems.POPLAR_FENCE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_FENCE.get().getDefaultInstance(), ModItems.POPLAR_FENCE_GATE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_FENCE_GATE.get().getDefaultInstance(), ModItems.POPLAR_DOOR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_DOOR.get().getDefaultInstance(), ModItems.POPLAR_TRAPDOOR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_TRAPDOOR.get().getDefaultInstance(), ModItems.POPLAR_PRESSURE_PLATE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_PRESSURE_PLATE.get().getDefaultInstance(), ModItems.POPLAR_BUTTON.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WARPED_BUTTON.getDefaultInstance(), ModItems.ASH_WILLOW_LOG_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_LOG_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_WOOD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_WOOD_ITEM.get().getDefaultInstance(), ModItems.STRIPPED_ASH_WILLOW_LOG_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.STRIPPED_ASH_WILLOW_LOG_ITEM.get().getDefaultInstance(), ModItems.STRIPPED_ASH_WILLOW_WOOD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.STRIPPED_ASH_WILLOW_WOOD_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_PLANKS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_PLANKS_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_STAIRS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_STAIRS_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_SLAB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_SLAB_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_FENCE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_FENCE_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_FENCE_GATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_FENCE_GATE_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_DOOR_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_PRESSURE_PLATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_PRESSURE_PLATE_ITEM.get().getDefaultInstance(), ModItems.ASH_WILLOW_BUTTON_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ASH_WILLOW_BUTTON_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_LOG_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_LOG_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_WOOD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_WOOD_ITEM.get().getDefaultInstance(), ModItems.STRIPPED_OVERGROWN_WILLOW_LOG_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.STRIPPED_OVERGROWN_WILLOW_LOG_ITEM.get().getDefaultInstance(), ModItems.STRIPPED_OVERGROWN_WILLOW_WOOD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.STRIPPED_OVERGROWN_WILLOW_WOOD_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_PLANKS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_PLANKS_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_STAIRS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_STAIRS_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_SLAB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_SLAB_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_FENCE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_FENCE_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_FENCE_GATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_FENCE_GATE_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_DOOR_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_PRESSURE_PLATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OVERGROWN_WILLOW_PRESSURE_PLATE_ITEM.get().getDefaultInstance(), ModItems.OVERGROWN_WILLOW_BUTTON_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.MUD_BRICK_WALL.getDefaultInstance(), Items.TUFF.getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(Items.TUFF.getDefaultInstance(), ModItems.TUFF_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.TUFF_STAIRS.get().getDefaultInstance(), ModItems.TUFF_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.TUFF_SLAB.get().getDefaultInstance(), ModItems.TUFF_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.TUFF_WALL.get().getDefaultInstance(), ModItems.CHISELED_TUFF.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CHISELED_TUFF.get().getDefaultInstance(), ModItems.POLISHED_TUFF.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_TUFF.get().getDefaultInstance(), ModItems.POLISHED_TUFF_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_TUFF_STAIRS.get().getDefaultInstance(), ModItems.POLISHED_TUFF_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_TUFF_SLAB.get().getDefaultInstance(), ModItems.POLISHED_TUFF_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_TUFF_WALL.get().getDefaultInstance(), ModItems.TUFF_BRICKS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.TUFF_BRICKS.get().getDefaultInstance(), ModItems.TUFF_BRICK_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.TUFF_BRICK_STAIRS.get().getDefaultInstance(), ModItems.TUFF_BRICK_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.TUFF_BRICK_SLAB.get().getDefaultInstance(), ModItems.TUFF_BRICK_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.TUFF_BRICK_WALL.get().getDefaultInstance(), ModItems.CHISELED_TUFF_BRICKS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.MUD_BRICK_WALL.getDefaultInstance(), ModItems.RESIN_BRICKS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RESIN_BRICKS.get().getDefaultInstance(), ModItems.RESIN_BRICK_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RESIN_BRICK_STAIRS.get().getDefaultInstance(), ModItems.RESIN_BRICK_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RESIN_BRICK_SLAB.get().getDefaultInstance(), ModItems.RESIN_BRICK_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RESIN_BRICK_WALL.get().getDefaultInstance(), ModItems.CHISELED_RESIN_BRICKS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.CUT_RED_SANDSTONE_SLAB.getDefaultInstance(), ModItems.CINNABAR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CINNABAR.get().getDefaultInstance(), ModItems.CINNABAR_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CINNABAR_STAIRS.get().getDefaultInstance(), ModItems.CINNABAR_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CINNABAR_SLAB.get().getDefaultInstance(), ModItems.CINNABAR_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CINNABAR_WALL.get().getDefaultInstance(), ModItems.CHISELED_CINNABAR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CHISELED_CINNABAR.get().getDefaultInstance(), ModItems.POLISHED_CINNABAR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_CINNABAR.get().getDefaultInstance(), ModItems.POLISHED_CINNABAR_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_CINNABAR_STAIRS.get().getDefaultInstance(), ModItems.POLISHED_CINNABAR_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_CINNABAR_SLAB.get().getDefaultInstance(), ModItems.POLISHED_CINNABAR_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_CINNABAR_WALL.get().getDefaultInstance(), ModItems.CINNABAR_BRICKS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CINNABAR_BRICKS.get().getDefaultInstance(), ModItems.CINNABAR_BRICK_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CINNABAR_BRICK_STAIRS.get().getDefaultInstance(), ModItems.CINNABAR_BRICK_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CINNABAR_BRICK_SLAB.get().getDefaultInstance(), ModItems.CINNABAR_BRICK_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CINNABAR_BRICK_WALL.get().getDefaultInstance(), ModItems.SULFUR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SULFUR.get().getDefaultInstance(), ModItems.SULFUR_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SULFUR_STAIRS.get().getDefaultInstance(), ModItems.SULFUR_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SULFUR_SLAB.get().getDefaultInstance(), ModItems.SULFUR_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SULFUR_WALL.get().getDefaultInstance(), ModItems.CHISELED_SULFUR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CHISELED_SULFUR.get().getDefaultInstance(), ModItems.POLISHED_SULFUR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_SULFUR.get().getDefaultInstance(), ModItems.POLISHED_SULFUR_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_SULFUR_STAIRS.get().getDefaultInstance(), ModItems.POLISHED_SULFUR_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_SULFUR_SLAB.get().getDefaultInstance(), ModItems.POLISHED_SULFUR_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_SULFUR_WALL.get().getDefaultInstance(), ModItems.SULFUR_BRICKS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SULFUR_BRICKS.get().getDefaultInstance(), ModItems.SULFUR_BRICK_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SULFUR_BRICK_STAIRS.get().getDefaultInstance(), ModItems.SULFUR_BRICK_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SULFUR_BRICK_SLAB.get().getDefaultInstance(), ModItems.SULFUR_BRICK_WALL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SULFUR_BRICK_WALL.get().getDefaultInstance(), ModItems.SOULSHALE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_ITEM.get().getDefaultInstance(), ModItems.SOULSHALE_STAIRS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_STAIRS_ITEM.get().getDefaultInstance(), ModItems.SOULSHALE_SLAB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_SLAB_ITEM.get().getDefaultInstance(), ModItems.SOULSHALE_WALL_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_WALL_ITEM.get().getDefaultInstance(), ModItems.POLISHED_SOULSHALE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_SOULSHALE_ITEM.get().getDefaultInstance(), ModItems.CHISELED_SOULSHALE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CHISELED_SOULSHALE_ITEM.get().getDefaultInstance(), ModItems.SOULSHALE_TOTEM_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_TOTEM_ITEM.get().getDefaultInstance(), ModItems.POLISHED_SOULSHALE_STAIRS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_SOULSHALE_STAIRS_ITEM.get().getDefaultInstance(), ModItems.POLISHED_SOULSHALE_SLAB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_SOULSHALE_SLAB_ITEM.get().getDefaultInstance(), ModItems.POLISHED_SOULSHALE_WALL_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POLISHED_SOULSHALE_WALL_ITEM.get().getDefaultInstance(), ModItems.SOULSHALE_BRICKS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_BRICKS_ITEM.get().getDefaultInstance(), ModItems.SOULSHALE_BRICK_STAIRS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_BRICK_STAIRS_ITEM.get().getDefaultInstance(), ModItems.SOULSHALE_BRICK_SLAB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_BRICK_SLAB_ITEM.get().getDefaultInstance(), ModItems.SOULSHALE_BRICK_WALL_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_BRICK_WALL_ITEM.get().getDefaultInstance(), ModItems.REINFORCED_SOULSHALE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.REINFORCED_SOULSHALE_ITEM.get().getDefaultInstance(), ModItems.SOULSHALE_GROWTH_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SOULSHALE_GROWTH_ITEM.get().getDefaultInstance(), ModItems.SIFTSLATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SIFTSLATE_ITEM.get().getDefaultInstance(), ModItems.COBBLED_SIFTSLATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COBBLED_SIFTSLATE_ITEM.get().getDefaultInstance(), ModItems.COBBLED_SIFTSLATE_STAIRS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COBBLED_SIFTSLATE_STAIRS_ITEM.get().getDefaultInstance(), ModItems.COBBLED_SIFTSLATE_SLAB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COBBLED_SIFTSLATE_SLAB_ITEM.get().getDefaultInstance(), ModItems.COBBLED_SIFTSLATE_WALL_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COBBLED_SIFTSLATE_WALL_ITEM.get().getDefaultInstance(), ModItems.SIFTSLATE_BRICKS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SIFTSLATE_BRICKS_ITEM.get().getDefaultInstance(), ModItems.SIFTSLATE_BRICK_STAIRS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SIFTSLATE_BRICK_STAIRS_ITEM.get().getDefaultInstance(), ModItems.SIFTSLATE_BRICK_SLAB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SIFTSLATE_BRICK_SLAB_ITEM.get().getDefaultInstance(), ModItems.SIFTSLATE_BRICK_WALL_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SIFTSLATE_BRICK_WALL_ITEM.get().getDefaultInstance(), ModItems.CHISELED_SIFTSLATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CHISELED_SIFTSLATE_ITEM.get().getDefaultInstance(), ModItems.SIFTSLATE_GROWTH_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);


//            entries.putAfter(Items.PACKED_ICE.getDefaultInstance(), ModItems.ICE_BRICKS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO
//            entries.putAfter(Items.PACKED_ICE.getDefaultInstance(), ModItems.SNOW.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO
//            entries.putAfter(Items.PACKED_ICE.getDefaultInstance(), ModItems.CALCITE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO

            entries.putAfter(Items.NETHERITE_BLOCK.getDefaultInstance(), ModItems.CHAROITE_BLOCK_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CHAROITE_BLOCK_ITEM.get().getDefaultInstance(), ModItems.SIFTITE_BLOCK_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.COPPER_BLOCK.getDefaultInstance(), ModItems.CHISELED_COPPER_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CHISELED_COPPER_ITEM.get().getDefaultInstance(), ModItems.COPPER_GRATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.CUT_COPPER_SLAB.getDefaultInstance(), ModItems.COPPER_BARS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_BARS_ITEM.get().getDefaultInstance(), ModItems.COPPER_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_DOOR_ITEM.get().getDefaultInstance(), ModItems.COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.EXPOSED_COPPER.getDefaultInstance(), ModItems.EXPOSED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_GRATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.EXPOSED_CUT_COPPER_SLAB.getDefaultInstance(), ModItems.EXPOSED_COPPER_BARS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_COPPER_BARS_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_COPPER_DOOR_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WEATHERED_COPPER.getDefaultInstance(), ModItems.WEATHERED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_GRATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WEATHERED_CUT_COPPER_SLAB.getDefaultInstance(), ModItems.WEATHERED_COPPER_BARS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_COPPER_BARS_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_COPPER_DOOR_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.OXIDIZED_COPPER.getDefaultInstance(), ModItems.OXIDIZED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_GRATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.OXIDIZED_CUT_COPPER_SLAB.getDefaultInstance(), ModItems.OXIDIZED_COPPER_BARS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_COPPER_BARS_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_COPPER_DOOR_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WAXED_COPPER_BLOCK.getDefaultInstance(), ModItems.WAXED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_GRATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WAXED_CUT_COPPER_SLAB.getDefaultInstance(), ModItems.WAXED_COPPER_BARS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_BARS_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_DOOR_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WAXED_EXPOSED_COPPER.getDefaultInstance(), ModItems.WAXED_EXPOSED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_GRATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WAXED_EXPOSED_CUT_COPPER_SLAB.getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_BARS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_BARS_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_DOOR_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WAXED_WEATHERED_COPPER.getDefaultInstance(), ModItems.WAXED_WEATHERED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_GRATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WAXED_WEATHERED_CUT_COPPER_SLAB.getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_BARS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_BARS_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_DOOR_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WAXED_OXIDIZED_COPPER.getDefaultInstance(), ModItems.WAXED_OXIDIZED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_OXIDIZED_CHISELED_COPPER_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_GRATE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.WAXED_OXIDIZED_CUT_COPPER_SLAB.getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_BARS_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_OXIDIZED_COPPER_BARS_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_DOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_OXIDIZED_COPPER_DOOR_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_OXIDIZED_COPPER_TRAPDOOR_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_OXIDIZED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (event.getTabKey() == CreativeModeTabs.COLORED_BLOCKS) {
            var entries = event.getEntries();

            entries.putAfter(Items.PINK_WOOL.getDefaultInstance(), ModItems.WHITE_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WHITE_WOOL_STAIRS.get().getDefaultInstance(), ModItems.LIGHT_GRAY_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_GRAY_WOOL_STAIRS.get().getDefaultInstance(), ModItems.GRAY_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GRAY_WOOL_STAIRS.get().getDefaultInstance(), ModItems.BLACK_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLACK_WOOL_STAIRS.get().getDefaultInstance(), ModItems.BROWN_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BROWN_WOOL_STAIRS.get().getDefaultInstance(), ModItems.RED_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RED_WOOL_STAIRS.get().getDefaultInstance(), ModItems.ORANGE_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ORANGE_WOOL_STAIRS.get().getDefaultInstance(), ModItems.YELLOW_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.YELLOW_WOOL_STAIRS.get().getDefaultInstance(), ModItems.LIME_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIME_WOOL_STAIRS.get().getDefaultInstance(), ModItems.GREEN_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GREEN_WOOL_STAIRS.get().getDefaultInstance(), ModItems.CYAN_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CYAN_WOOL_STAIRS.get().getDefaultInstance(), ModItems.LIGHT_BLUE_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_BLUE_WOOL_STAIRS.get().getDefaultInstance(), ModItems.BLUE_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLUE_WOOL_STAIRS.get().getDefaultInstance(), ModItems.PURPLE_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PURPLE_WOOL_STAIRS.get().getDefaultInstance(), ModItems.MAGENTA_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.MAGENTA_WOOL_STAIRS.get().getDefaultInstance(), ModItems.PINK_WOOL_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PINK_WOOL_STAIRS.get().getDefaultInstance(), ModItems.WHITE_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WHITE_WOOL_SLAB.get().getDefaultInstance(), ModItems.LIGHT_GRAY_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_GRAY_WOOL_SLAB.get().getDefaultInstance(), ModItems.GRAY_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GRAY_WOOL_SLAB.get().getDefaultInstance(), ModItems.BLACK_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLACK_WOOL_SLAB.get().getDefaultInstance(), ModItems.BROWN_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BROWN_WOOL_SLAB.get().getDefaultInstance(), ModItems.RED_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RED_WOOL_SLAB.get().getDefaultInstance(), ModItems.ORANGE_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ORANGE_WOOL_SLAB.get().getDefaultInstance(), ModItems.YELLOW_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.YELLOW_WOOL_SLAB.get().getDefaultInstance(), ModItems.LIME_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIME_WOOL_SLAB.get().getDefaultInstance(), ModItems.GREEN_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GREEN_WOOL_SLAB.get().getDefaultInstance(), ModItems.CYAN_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CYAN_WOOL_SLAB.get().getDefaultInstance(), ModItems.LIGHT_BLUE_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_BLUE_WOOL_SLAB.get().getDefaultInstance(), ModItems.BLUE_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLUE_WOOL_SLAB.get().getDefaultInstance(), ModItems.PURPLE_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PURPLE_WOOL_SLAB.get().getDefaultInstance(), ModItems.MAGENTA_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.MAGENTA_WOOL_SLAB.get().getDefaultInstance(), ModItems.PINK_WOOL_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.PINK_CONCRETE.getDefaultInstance(), ModItems.WHITE_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WHITE_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.LIGHT_GRAY_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_GRAY_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.GRAY_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GRAY_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.BLACK_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLACK_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.BROWN_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BROWN_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.RED_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RED_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.ORANGE_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ORANGE_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.YELLOW_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.YELLOW_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.LIME_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIME_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.GREEN_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GREEN_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.CYAN_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CYAN_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.LIGHT_BLUE_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_BLUE_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.BLUE_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLUE_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.PURPLE_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PURPLE_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.MAGENTA_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.MAGENTA_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.PINK_CONCRETE_STAIRS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PINK_CONCRETE_STAIRS.get().getDefaultInstance(), ModItems.WHITE_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WHITE_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.LIGHT_GRAY_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_GRAY_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.GRAY_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GRAY_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.BLACK_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLACK_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.BROWN_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BROWN_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.RED_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RED_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.ORANGE_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ORANGE_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.YELLOW_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.YELLOW_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.LIME_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIME_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.GREEN_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GREEN_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.CYAN_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CYAN_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.LIGHT_BLUE_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_BLUE_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.BLUE_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLUE_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.PURPLE_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PURPLE_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.MAGENTA_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.MAGENTA_CONCRETE_SLAB.get().getDefaultInstance(), ModItems.PINK_CONCRETE_SLAB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

//            entries.putAfter(Items.PINK_BED.getDefaultInstance(), ModItems.WHITE_CUSHION.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO
        }

        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            var entries = event.getEntries();
            entries.putAfter(Items.RED_SANDSTONE.getDefaultInstance(), ModItems.CORAL_SOIL_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO
            entries.putAfter(ModItems.CORAL_SOIL_ITEM.get().getDefaultInstance(), ModItems.CORAL_GROWTH_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO
            entries.putAfter(ModItems.CORAL_GROWTH_ITEM.get().getDefaultInstance(), ModItems.BRIGHT_CORAL_GROWTH_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO

//            entries.putAfter(Items.BLUE_ICE.getDefaultInstance(), ModItems.BRITTLE_ICE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO

            entries.putAfter(Items.PRISMARINE.getDefaultInstance(), ModItems.CINNABAR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO
            entries.putAfter(ModItems.CINNABAR.get().getDefaultInstance(), ModItems.SULFUR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO
            entries.putAfter(ModItems.SULFUR.get().getDefaultInstance(), ModItems.SULFUR_SPIKE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO
            entries.putAfter(ModItems.SULFUR_SPIKE.get().getDefaultInstance(), ModItems.POTENT_SULFUR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS); //TODO

            entries.putAfter(Items.MOSS_CARPET.getDefaultInstance(), ModItems.PALE_MOSS_BLOCK.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_MOSS_BLOCK.get().getDefaultInstance(), ModItems.PALE_MOSS_CARPET.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_MOSS_CARPET.get().getDefaultInstance(), ModItems.PALE_HANGING_MOSS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.CHERRY_LOG.getDefaultInstance(), ModItems.PALE_OAK_LOG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_LOG.get().getDefaultInstance(), ModItems.POPLAR_LOG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(Items.CHERRY_LEAVES.getDefaultInstance(), ModItems.PALE_OAK_LEAVES.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_LEAVES.get().getDefaultInstance(), ModItems.RED_POPLAR_LEAVES.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RED_POPLAR_LEAVES.get().getDefaultInstance(), ModItems.ORANGE_POPLAR_LEAVES.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ORANGE_POPLAR_LEAVES.get().getDefaultInstance(), ModItems.YELLOW_POPLAR_LEAVES.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(Items.CHERRY_SAPLING.getDefaultInstance(), ModItems.PALE_OAK_SAPLING.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_SAPLING.get().getDefaultInstance(), ModItems.POPLAR_SAPLING.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.RED_MUSHROOM.getDefaultInstance(), ModItems.SHELF_MUSHROOM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.FERN.getDefaultInstance(), ModItems.SHORT_DRY_GRASS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.SHORT_DRY_GRASS.get().getDefaultInstance(), ModItems.BUSH.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BUSH.get().getDefaultInstance(), ModItems.RED_SHRUB.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.TORCHFLOWER.getDefaultInstance(), ModItems.CACTUS_FLOWER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CACTUS_FLOWER.get().getDefaultInstance(), ModItems.CLOSED_EYEBLOSSOM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CLOSED_EYEBLOSSOM.get().getDefaultInstance(), ModItems.OPEN_EYEBLOSSOM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.PINK_PETALS.getDefaultInstance(), ModItems.WILDFLOWERS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WILDFLOWERS.get().getDefaultInstance(), ModItems.LEAF_LITTER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.SPORE_BLOSSOM.getDefaultInstance(), ModItems.FIREFLY_BUSH.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.LARGE_FERN.getDefaultInstance(), ModItems.TALL_DRY_GRASS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.SNIFFER_EGG.getDefaultInstance(), ModItems.DRIED_GHAST.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.HONEY_BLOCK.getDefaultInstance(), ModItems.RESIN_BLOCK.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            var entries = event.getEntries();

            entries.putAfter(Items.SOUL_TORCH.getDefaultInstance(), ModItems.COPPER_TORCH_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.SOUL_LANTERN.getDefaultInstance(), ModItems.COPPER_LANTERN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_LANTERN_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_LANTERN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.CHAIN.getDefaultInstance(), ModItems.COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_CHAIN_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_CHAIN_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.REDSTONE_LAMP.getDefaultInstance(), ModItems.COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.LIGHTNING_ROD.getDefaultInstance(), ModItems.EXPOSED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), ModItems.WAXED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_LIGHTNING_ROD_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.CHERRY_HANGING_SIGN.getDefaultInstance(), ModItems.PALE_OAK_SIGN.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_SIGN.get().getDefaultInstance(), ModItems.PALE_OAK_HANGING_SIGN.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PALE_OAK_HANGING_SIGN.get().getDefaultInstance(), ModItems.POPLAR_SIGN.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.POPLAR_SIGN.get().getDefaultInstance(), ModItems.POPLAR_HANGING_SIGN.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.CHEST.getDefaultInstance(), ModItems.COPPER_CHEST_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_CHEST_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_CHEST_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_COPPER_CHEST_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_CHEST_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_COPPER_CHEST_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_CHEST_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_COPPER_CHEST_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_CHEST_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_CHEST_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_CHEST_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_CHEST_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_CHEST_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_CHEST_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_CHEST_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.PINK_BED.getDefaultInstance(), ModItems.STRAW_BED_LOW.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.ENDER_EYE.getDefaultInstance(), ModItems.COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), ModItems.EXPOSED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.EXPOSED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), ModItems.WEATHERED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WEATHERED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), ModItems.OXIDIZED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.OXIDIZED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), ModItems.WAXED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_GOLEM_STATUE_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
            var entries = event.getEntries();
            entries.putAfter(Items.TARGET.getDefaultInstance(), ModItems.WAXED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_EXPOSED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WAXED_WEATHERED_COPPER_BULB_ITEM.get().getDefaultInstance(), ModItems.WAXED_OXIDIZED_COPPER_BULB_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

//            entries.putAfter(Items.DROPPER.getDefaultInstance(), ModItems.CRAFTER.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.CHEST.getDefaultInstance(), ModItems.WAXED_COPPER_CHEST_ITEM.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            event.accept(ModItems.COPPER_BUTTON_ITEM, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
            event.accept(ModItems.EXPOSED_COPPER_BUTTON_ITEM, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
            event.accept(ModItems.WEATHERED_COPPER_BUTTON_ITEM, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
            event.accept(ModItems.OXIDIZED_COPPER_BUTTON_ITEM, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
            event.accept(ModItems.WAXED_COPPER_BUTTON_ITEM, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
            event.accept(ModItems.WAXED_EXPOSED_COPPER_BUTTON_ITEM, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
            event.accept(ModItems.WAXED_WEATHERED_COPPER_BUTTON_ITEM, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
            event.accept(ModItems.WAXED_OXIDIZED_COPPER_BUTTON_ITEM, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
        }

        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            var entries = event.getEntries();

            entries.putAfter(Items.STONE_HOE.getDefaultInstance(), ModItems.COPPER_SHOVEL.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_SHOVEL.get().getDefaultInstance(), ModItems.COPPER_PICKAXE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_PICKAXE.get().getDefaultInstance(), ModItems.COPPER_AXE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_AXE.get().getDefaultInstance(), ModItems.COPPER_HOE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.TADPOLE_BUCKET.getDefaultInstance(), ModItems.SULFUR_CUBE_BUCKET.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.SADDLE.getDefaultInstance(), ModItems.WHITE_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.WHITE_HARNESS.get().getDefaultInstance(), ModItems.LIGHT_GRAY_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_GRAY_HARNESS.get().getDefaultInstance(), ModItems.GRAY_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GRAY_HARNESS.get().getDefaultInstance(), ModItems.BLACK_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLACK_HARNESS.get().getDefaultInstance(), ModItems.BROWN_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BROWN_HARNESS.get().getDefaultInstance(), ModItems.RED_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.RED_HARNESS.get().getDefaultInstance(), ModItems.ORANGE_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.ORANGE_HARNESS.get().getDefaultInstance(), ModItems.YELLOW_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.YELLOW_HARNESS.get().getDefaultInstance(), ModItems.LIME_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIME_HARNESS.get().getDefaultInstance(), ModItems.GREEN_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.GREEN_HARNESS.get().getDefaultInstance(), ModItems.CYAN_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.CYAN_HARNESS.get().getDefaultInstance(), ModItems.LIGHT_BLUE_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.LIGHT_BLUE_HARNESS.get().getDefaultInstance(), ModItems.BLUE_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BLUE_HARNESS.get().getDefaultInstance(), ModItems.PURPLE_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.PURPLE_HARNESS.get().getDefaultInstance(), ModItems.MAGENTA_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.MAGENTA_HARNESS.get().getDefaultInstance(), ModItems.PINK_HARNESS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (event.getTabKey() == CreativeModeTabs.COMBAT) {
            var entries = event.getEntries();
            entries.putAfter(Items.STONE_SWORD.getDefaultInstance(), ModItems.COPPER_SWORD.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(Items.STONE_AXE.getDefaultInstance(), ModItems.COPPER_AXE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.LEATHER_BOOTS.getDefaultInstance(), ModItems.COPPER_HELMET.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_HELMET.get().getDefaultInstance(), ModItems.COPPER_CHESTPLATE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_CHESTPLATE.get().getDefaultInstance(), ModItems.COPPER_LEGGINGS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.COPPER_LEGGINGS.get().getDefaultInstance(), ModItems.COPPER_BOOTS.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.LEATHER_HORSE_ARMOR.getDefaultInstance(), ModItems.COPPER_HORSE_ARMOR.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.EGG.getDefaultInstance(), ModItems.BROWN_EGG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BROWN_EGG.get().getDefaultInstance(), ModItems.BLUE_EGG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            var entries = event.getEntries();
            entries.putAfter(Items.AMETHYST_SHARD.getDefaultInstance(), ModItems.COPPER_NUGGET.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(Items.HONEYCOMB.getDefaultInstance(), ModItems.RESIN_CLUMP.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(Items.SCUTE.getDefaultInstance(), ModItems.ARMADILLO_SCUTE.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(Items.NETHER_BRICK.getDefaultInstance(), ModItems.RESIN_BRICK.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

            entries.putAfter(Items.EGG.getDefaultInstance(), ModItems.BROWN_EGG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            entries.putAfter(ModItems.BROWN_EGG.get().getDefaultInstance(), ModItems.BLUE_EGG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }

        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.getEntries().putAfter(Items.WOLF_SPAWN_EGG.getDefaultInstance(), ModItems.ARMADILLO_SPAWN_EGG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.getEntries().putAfter(Items.FROG_SPAWN_EGG.getDefaultInstance(), ModItems.NAUTILUS_SPAWN_EGG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.getEntries().putAfter(Items.SNIFFER_SPAWN_EGG.getDefaultInstance(), ModItems.COPPER_GOLEM_SPAWN_EGG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.getEntries().putAfter(Items.GHAST_SPAWN_EGG.getDefaultInstance(), ModItems.HAPPY_GHAST_SPAWN_EGG.get().getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

    @SubscribeEvent
    public void onModConfigEvent(final ModConfigEvent event) {
        final ModConfig config = event.getConfig();
        // Rebake the configs when they change
        if (config.getSpec() == ConfigHolder.COMMON_SPEC || config.getSpec() == ConfigHolder.CLIENT_SPEC) {
            com.botrom.hoshimi_ca_mod.utils.ModConfig.bake(config);
        }
        com.botrom.hoshimi_ca_mod.utils.ModConfig.init();
    }

    private void onFinish(final FMLLoadCompleteEvent event) {
        PizzaLayers.setMaps();
        Regions.register(new OverworldRegion(Utils.createResourceLocation("overworld"), RegionType.OVERWORLD, 1));
        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, MOD_ID, ModSurfaceRuleData.makeRules());
        BiomeManager.add(WorldGeneration::bootstrap);
        BiomePlacement.registerBiomePlacements(BiomeManager.BiomeGeneration::bootstrap);
        ModBlocks.registerButtons();
    }

    public static void loggerLog(Level level, String msg) {
        LOGGER.log(level, msg);
    }
    public static void loggerError(String msg) {
        LOGGER.error(msg);
    }
    public static void loggerError(String msg, Object p0, Object p1) {
        LOGGER.error(msg, p0, p1);
    }
    public static void loggerWarn(String msg) {
        LOGGER.warn(msg);
    }

    public static <MSG> void sendMSGToServer(MSG message) {
        NETWORK.sendToServer(message);
    }

    public static <MSG> void sendMSGToAll(MSG message) {
        for (ServerPlayer player : ServerLifecycleHooks.getCurrentServer().getPlayerList().getPlayers()) {
            sendNonLocal(message, player);
        }
    }

    public static <MSG> void sendNonLocal(MSG msg, ServerPlayer player) {
        NETWORK.sendTo(msg, player.connection.connection, NetworkDirection.PLAY_TO_CLIENT);
    }

//    private void onRegisterParticles(RegisterParticleProvidersEvent event) {
//        event.registerSpriteSet(ModParticleTypes.FIREFLY.get(), FireflyParticle.Provider::new);
//    }

    private static void registerDefaultExtraGunPack() {
        String jarDefaultPackPath = String.format("/assets/%s/custom/%s", HoshimiCulinaryMod.MOD_ID, DEFAULT_GUN_PACK_NAME);
        ResourceManager.registerExportResource(HoshimiCulinaryMod.class, jarDefaultPackPath);
    }

    private void gatherData(net.minecraftforge.data.event.GatherDataEvent event) {
        net.minecraft.data.DataGenerator generator = event.getGenerator();
        net.minecraft.data.PackOutput output = generator.getPackOutput();
        java.util.concurrent.CompletableFuture<net.minecraft.core.HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        ExistingFileHelper helper = event.getExistingFileHelper();

        generator.addProvider(event.includeServer(), new net.minecraftforge.common.data.DatapackBuiltinEntriesProvider(
                output,
                lookupProvider,
                new net.minecraft.core.RegistrySetBuilder()
                        .add(net.minecraft.core.registries.Registries.CONFIGURED_FEATURE, context -> {
                            ModConfiguredFeatures.bootstrap(context);
                            CDConfiguredFeatures.bootstrap(context);
                        })

                        // --- FIX: MERGE BOTH PLACED FEATURES INTO ONE CALL ---
                        .add(net.minecraft.core.registries.Registries.PLACED_FEATURE, context -> {
                            // Register your main mod features
                            ModPlacedFeatures.bootstrap(context);
                            // Register the compatibility/other features (Palms, Seashells)
                            CDPlacedFeatures.bootstrap(context);
                        })
                        // ---------------------------------------------------

                        .add(net.minecraftforge.registries.ForgeRegistries.Keys.BIOME_MODIFIERS, BiomeModifiers::bootstrap),
                java.util.Set.of(HoshimiCulinaryMod.MOD_ID)
        ));

        SaltBlockStatesAndModels blockStates = new SaltBlockStatesAndModels(generator, helper);
        generator.addProvider(event.includeClient(), blockStates);
        generator.addProvider(event.includeClient(), new SaltItemModels(generator, blockStates.models().existingFileHelper));
    }
}