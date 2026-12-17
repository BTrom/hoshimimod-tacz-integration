package com.botrom.hoshimi_ca_mod.registry;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.blocks.entities.*;
import com.botrom.hoshimi_ca_mod.utils.compat.pizzacraft.blockentity.BasinBlockEntity;
import com.botrom.hoshimi_ca_mod.utils.compat.pizzacraft.blockentity.PizzaBlockEntity;
import com.botrom.hoshimi_ca_mod.utils.compat.pizzacraft.blockentity.PizzaStationBlockEntity;
import com.botrom.hoshimi_ca_mod.utils.compat.farmandcharm.StorageTypeRegistry;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.block.entity.*;
import com.mojang.datafixers.types.Type;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashSet;
import java.util.function.Supplier;

public class ModBlockEntityTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, HoshimiCulinaryMod.MOD_ID);


    public static final RegistryObject<BlockEntityType<PizzaBlockEntity>> PIZZA = BLOCK_ENTITY_TYPES.register("pizza",
            () -> BlockEntityType.Builder.of(PizzaBlockEntity::new, ModBlocks.RAW_PIZZA.get(), ModBlocks.PIZZA.get()).build(null));

    public static final RegistryObject<BlockEntityType<BasinBlockEntity>> BASIN = BLOCK_ENTITY_TYPES.register("basin",
            () -> BlockEntityType.Builder.of(BasinBlockEntity::new,
                    ModBlocks.GRANITE_BASIN.get(),
                    ModBlocks.DIORITE_BASIN.get(),
                    ModBlocks.ANDESITE_BASIN.get(),
                    ModBlocks.BASALT_BASIN.get(),
                    ModBlocks.BLACKSTONE_BASIN.get()).build(null));

    public static final RegistryObject<BlockEntityType<PizzaStationBlockEntity>> PIZZA_STATION = BLOCK_ENTITY_TYPES.register("pizza_station",
            () -> BlockEntityType.Builder.of(PizzaStationBlockEntity::new, ModBlocks.PIZZA_STATION.get()).build(null));

    public static final Supplier<BlockEntityType<CrabTrapBlockEntity>> CRAB_TRAP = BLOCK_ENTITY_TYPES.register("crab_trap",
            () -> BlockEntityType.Builder.of(CrabTrapBlockEntity::new, new Block[]{ModBlocks.CRAB_TRAP.get()}).build(null));

    public static final RegistryObject<BlockEntityType<BlockEntityTerrapinEgg>> TERRAPIN_EGG = BLOCK_ENTITY_TYPES.register("terrapin_egg_te",
            () -> BlockEntityType.Builder.of(BlockEntityTerrapinEgg::new, ModBlocks.TERRAPIN_EGG.get()).build(null));

    public static final Supplier<BlockEntityType<StorageBlockEntity>> STORAGE_ENTITY = BLOCK_ENTITY_TYPES.register("storage",
            () -> BlockEntityType.Builder.of(StorageBlockEntity::new, StorageTypeRegistry.registerBlocks(new HashSet<>()).toArray(new Block[0])).build(null));

    public static final Supplier<BlockEntityType<FeedingTroughBlockEntity>> FEEDING_TROUGH_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("feeding_trough",
            () -> BlockEntityType.Builder.of(FeedingTroughBlockEntity::new, ModBlocks.FEEDING_TROUGH.get()).build(null));

    public static final Supplier<BlockEntityType<PetBowlBlockEntity>> PET_BOWL_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("pet_bowl",
            () -> BlockEntityType.Builder.of(PetBowlBlockEntity::new, ModBlocks.PET_BOWL.get()).build(null));

    public static final Supplier<BlockEntityType<StoveBlockEntity>> STOVE_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("stove_block",
            () -> BlockEntityType.Builder.of(StoveBlockEntity::new, ModBlocks.STOVE.get()).build(null));

    public static final RegistryObject<BlockEntityType<DeepFryingPanEntity>> DEEP_FRYING_PAN = BLOCK_ENTITY_TYPES.register("deep_frying_pan",
            () -> BlockEntityType.Builder.of(DeepFryingPanEntity::new, ModBlocks.DEEP_FRYING_PAN.get()).build(null));

    public static final RegistryObject<BlockEntityType<CrockPotBlockEntity>> CROCK_POT_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("crock_pot",
            () -> BlockEntityType.Builder.of(CrockPotBlockEntity::new, ModBlocks.CROCK_POT.get(), ModBlocks.PORTABLE_CROCK_POT.get()).build(null));

    public static final RegistryObject<BlockEntityType<BirdcageBlockEntity>> BIRDCAGE_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("birdcage",
            () -> BlockEntityType.Builder.of(BirdcageBlockEntity::new, ModBlocks.BIRDCAGE.get()).build(null));

    public static final RegistryObject<BlockEntityType<EyeBoneBlockEntity>> EYE_BONE_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("eye_bone",
            () -> BlockEntityType.Builder.of(EyeBoneBlockEntity::new, ModBlocks.EYE_BONE.get()).build(null));

    public static final RegistryObject<BlockEntityType<FermenterBlockEntity>> FERMENTER = BLOCK_ENTITY_TYPES.register("fermenter",
            () -> BlockEntityType.Builder.of(FermenterBlockEntity::new, ModBlocks.FERMENTER.get()).build(null));

    public static final RegistryObject<BlockEntityType<TeaKettleBlockEntity>> TEA_KETTLE_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("tea_kettle",
            () -> BlockEntityType.Builder.of(TeaKettleBlockEntity::new, ModBlocks.TEA_KETTLE.get(), ModBlocks.COPPER_TEA_KETTLE.get()).build(null));

    public static final RegistryObject<BlockEntityType<CreakingHeartBlockEntity>> CREAKING_HEART = BLOCK_ENTITY_TYPES.register("creaking_heart",
            () -> BlockEntityType.Builder.of(CreakingHeartBlockEntity::new, ModBlocks.CREAKING_HEART.get()).build(null));

    public static final RegistryObject<BlockEntityType<CheeseFormBlockEntity>> CHEESE_FORM_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("cheese_form",
            () -> BlockEntityType.Builder.of(CheeseFormBlockEntity::new, ModBlocks.CHEESE_FORM.get()).build(null));

    public static final RegistryObject<BlockEntityType<CookingCauldronBlockEntity>> COOKING_CAULDRON = BLOCK_ENTITY_TYPES.register("cooking_cauldron",
            () -> BlockEntityType.Builder.of(CookingCauldronBlockEntity::new, ModBlocks.COOKING_CAULDRON.get()).build(null));

    public static final RegistryObject<BlockEntityType<ScarecrowBlockEntity>> SCARECROW_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("scarecrow",
            () -> BlockEntityType.Builder.of(ScarecrowBlockEntity::new, ModBlocks.SCARECROW.get()).build(null));

    public static final RegistryObject<BlockEntityType<TeleportDoorBlockEntity>> TELEPORT_DOOR = BLOCK_ENTITY_TYPES.register("teleport_door",
                    () -> BlockEntityType.Builder.of(TeleportDoorBlockEntity::new, ModBlocks.TELEPORT_DOOR.get()).build(null));

    public static final RegistryObject<BlockEntityType<SiftPortalBlockEntity>> SIFT_PORTAL_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("sift_portal",
            () -> BlockEntityType.Builder.of(SiftPortalBlockEntity::new, ModBlocks.SIFT_PORTAL.get()).build(null));

    public static RegistryObject<BlockEntityType<SonorousDeepslateBlockEntity>> SONOROUS_DEEPSLATE_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("sonorous_deepslate",
            () -> BlockEntityType.Builder.of(SonorousDeepslateBlockEntity::new, ModBlocks.SONOROUS_DEEPSLATE.get()).build(null));

    public static final RegistryObject<BlockEntityType<IchorCauldronBlockEntity>> ICHOR_CAULDRON_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("ichor_cauldron",
            () -> BlockEntityType.Builder.of(IchorCauldronBlockEntity::new, ModBlocks.ICHOR_CAULDRON.get()).build(null));

    // Register Copper Chest Block Entity
    public static Supplier<BlockEntityType<CopperChestBlockEntity>> COPPER_CHEST_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("copper_chest",
            () -> BlockEntityType.Builder.of(
                    CopperChestBlockEntity::new,
                    ModBlocks.COPPER_CHEST.get(),
                    ModBlocks.EXPOSED_COPPER_CHEST.get(),
                    ModBlocks.WEATHERED_COPPER_CHEST.get(),
                    ModBlocks.OXIDIZED_COPPER_CHEST.get(),
                    ModBlocks.WAXED_COPPER_CHEST.get(),
                    ModBlocks.WAXED_EXPOSED_COPPER_CHEST.get(),
                    ModBlocks.WAXED_WEATHERED_COPPER_CHEST.get(),
                    ModBlocks.WAXED_OXIDIZED_COPPER_CHEST.get()).build(null));

    // Register Copper Golem Statue Block Entity
    public static Supplier<BlockEntityType<CopperGolemStatueBlockEntity>> COPPER_GOLEM_STATUE_BLOCK_ENTITY = BLOCK_ENTITY_TYPES.register("copper_golem_statue",
            () -> BlockEntityType.Builder.of(
                    CopperGolemStatueBlockEntity::new,
                    ModBlocks.COPPER_GOLEM_STATUE.get(),
                    ModBlocks.EXPOSED_COPPER_GOLEM_STATUE.get(),
                    ModBlocks.WEATHERED_COPPER_GOLEM_STATUE.get(),
                    ModBlocks.OXIDIZED_COPPER_GOLEM_STATUE.get(),
                    ModBlocks.WAXED_COPPER_GOLEM_STATUE.get(),
                    ModBlocks.WAXED_EXPOSED_COPPER_GOLEM_STATUE.get(),
                    ModBlocks.WAXED_WEATHERED_COPPER_GOLEM_STATUE.get(),
                    ModBlocks.WAXED_OXIDIZED_COPPER_GOLEM_STATUE.get()).build(null));

    public static final RegistryObject<BlockEntityType<ModSignBlockEntity>> MOD_SIGN = BLOCK_ENTITY_TYPES.register("mod_sign",
            () -> BlockEntityType.Builder.of(
                    ModSignBlockEntity::new,
                    ModBlocks.PALE_OAK_SIGN.get(),
                    ModBlocks.PALE_OAK_WALL_SIGN.get(),
                    ModBlocks.POPLAR_SIGN.get(),
                    ModBlocks.POPLAR_WALL_SIGN.get()).build(null));

    public static final RegistryObject<BlockEntityType<ModHangingSignBlockEntity>> MOD_HANGING_SIGN = BLOCK_ENTITY_TYPES.register("mod_hanging_sign",
            () -> BlockEntityType.Builder.of(
                    ModHangingSignBlockEntity::new,
                    ModBlocks.PALE_OAK_HANGING_SIGN.get(),
                    ModBlocks.PALE_OAK_WALL_HANGING_SIGN.get(),
                    ModBlocks.POPLAR_HANGING_SIGN.get(),
                    ModBlocks.POPLAR_WALL_HANGING_SIGN.get()).build(null));

    public static final RegistryObject<BlockEntityType<PotentSulfurBlockEntity>> POTENT_SULFUR = BLOCK_ENTITY_TYPES.register("potent_sulfur",
            () -> BlockEntityType.Builder.of(PotentSulfurBlockEntity::new, ModBlocks.POTENT_SULFUR.get()).build(null));

    public static final RegistryObject<BlockEntityType<GunSmithTableBlockEntity>> GUN_SMITH_TABLE_BE = BLOCK_ENTITY_TYPES.register("gun_smith_table",
            () -> BlockEntityType.Builder.of(GunSmithTableBlockEntity::new, ModBlocks.GUN_SMITH_TABLE.get()).build(null));

    public static final RegistryObject<BlockEntityType<TargetBlockEntity>> TARGET_BE = BLOCK_ENTITY_TYPES.register("target",
            () -> BlockEntityType.Builder.of(TargetBlockEntity::new, ModBlocks.TARGET.get()).build(null));

    public static final RegistryObject<BlockEntityType<StatueBlockEntity>> STATUE_BE = BLOCK_ENTITY_TYPES.register("statue",
            () -> BlockEntityType.Builder.of(StatueBlockEntity::new, ModBlocks.STATUE.get()).build(null));

    public static final RegistryObject<BlockEntityType<GunPegboardBlockEntity>> GUN_PEGBOARD_BE = BLOCK_ENTITY_TYPES.register("gun_pegboard",
            () -> BlockEntityType.Builder.of(GunPegboardBlockEntity::new, ModBlocks.GUN_PEGBOARD.get()).build(null));

    public static final RegistryObject<BlockEntityType<AmmoStorageBlockEntity>> AMMO_STORAGE_BE = BLOCK_ENTITY_TYPES.register("ammo_storage",
            () -> BlockEntityType.Builder.of(AmmoStorageBlockEntity::new, ModBlocks.AMMO_STORAGE.get()).build(null));

    public static final RegistryObject<BlockEntityType<GunDisplayCaseBlockEntity>> GUN_DISPLAY_CASE_BE = BLOCK_ENTITY_TYPES.register("gun_display_case",
            () -> BlockEntityType.Builder.of(GunDisplayCaseBlockEntity::new, ModBlocks.GUN_DISPLAY_CASE.get()).build(null));


//    public static void register(IEventBus eventBus) {
//        BLOCK_ENTITY_TYPES.register(eventBus);
//    }
}
