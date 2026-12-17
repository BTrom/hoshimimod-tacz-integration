package com.botrom.hoshimi_ca_mod.registry;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.particles.BulletHoleOption;
import com.botrom.hoshimi_ca_mod.utils.compat.vanillabackport.GeyserBaseParticleOptions;
import com.botrom.hoshimi_ca_mod.utils.compat.vanillabackport.GeyserParticleOptions;
import com.botrom.hoshimi_ca_mod.utils.compat.vanillabackport.TrailParticleOption;
import com.botrom.hoshimi_ca_mod.utils.compat.vanillabackport.api.ColorParticleOption;
import com.botrom.hoshimi_ca_mod.utils.mixins.vanillabackportsmixins.access.SimpleParticleTypeAccessor;
import com.mojang.serialization.Codec;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.function.Supplier;

public class ModParticleTypes {
	public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, HoshimiCulinaryMod.MOD_ID);

	public static final RegistryObject<SimpleParticleType> ACID = PARTICLE_TYPES.register("acid", () -> new SimpleParticleType(true));
	public static final RegistryObject<SimpleParticleType> SHOCKWAVE = PARTICLE_TYPES.register("shockwave", () -> new SimpleParticleType(true));
	public static final RegistryObject<SimpleParticleType> SURGE = PARTICLE_TYPES.register("surge", () -> new SimpleParticleType(true));
	public static final RegistryObject<SimpleParticleType> SHOCKED = PARTICLE_TYPES.register("shocked", ()-> new SimpleParticleType(false));
	public static final RegistryObject<SimpleParticleType> WHALE_SPLASH = PARTICLE_TYPES.register("whale_splash", ()-> new SimpleParticleType(false));
	public static final RegistryObject<SimpleParticleType> FIREFLY = PARTICLE_TYPES.register("firefly", () -> SimpleParticleTypeAccessor.createSimpleParticleType(false));
	public static final RegistryObject<SimpleParticleType> COPPER_FIRE_FLAME = PARTICLE_TYPES.register("copper_fire_flame", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> DUST_PLUME = PARTICLE_TYPES.register("dust_plume", () -> SimpleParticleTypeAccessor.createSimpleParticleType(false));
	public static final RegistryObject<SimpleParticleType> SULFUR_BUBBLES = PARTICLE_TYPES.register("sulfur_bubbles", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> NOXIOUS_GAS = PARTICLE_TYPES.register("noxious_gas", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> NOXIOUS_GAS_CLOUD = PARTICLE_TYPES.register("noxious_gas_cloud", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> SULFUR_CUBE_GOO = PARTICLE_TYPES.register("sulfur_cube_goo", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> PALE_OAK_LEAVES = PARTICLE_TYPES.register("pale_oak_leaves", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> RED_POPLAR_LEAVES = PARTICLE_TYPES.register("red_poplar_leaves", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> ORANGE_POPLAR_LEAVES = PARTICLE_TYPES.register("orange_poplar_leaves", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> YELLOW_POPLAR_LEAVES = PARTICLE_TYPES.register("yellow_poplar_leaves", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> POLLINATOR_DROOL = PARTICLE_TYPES.register("pollinator_drool", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> WILLOW_LEAF = PARTICLE_TYPES.register("willow_leaf", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> ASH_WILLOW_LEAF = PARTICLE_TYPES.register("ash_willow_leaf", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> SIFT_PARALLAX = PARTICLE_TYPES.register("sift_parallax", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> SIFT_NOTE = PARTICLE_TYPES.register("sift_note", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> SOUND_WAVE = PARTICLE_TYPES.register("sound_wave", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> SINGER_SOUND_WAVE = PARTICLE_TYPES.register("singer_sound_wave", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> CANYON_SOUL = PARTICLE_TYPES.register("canyon_soul", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> SOUL_FRAGMENT = PARTICLE_TYPES.register("soul_fragment", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> ICHOR_SURFACE_MIST = PARTICLE_TYPES.register("ichor_surface_mist", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> ICHOR_BUBBLE = PARTICLE_TYPES.register("ichor_bubble", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> ICHOR_SPLASH = PARTICLE_TYPES.register("ichor_splash", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> ICHOR_RAIN_SPLASH = PARTICLE_TYPES.register("ichor_rain_splash", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> ICHOR_SOUL_SURFACE = PARTICLE_TYPES.register("ichor_soul_surface", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> ICHOR_SOUL_RISING = PARTICLE_TYPES.register("ichor_soul_rising", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<SimpleParticleType> ICHOR_SOUL_BODY = PARTICLE_TYPES.register("ichor_soul_body", () -> new SimpleParticleType(false) {});
	public static final RegistryObject<ParticleType<BulletHoleOption>> BULLET_HOLE = PARTICLE_TYPES.register("bullet_hole", () -> new ModParticleType<>(false, BulletHoleOption.DESERIALIZER, BulletHoleOption.CODEC));

	public static final RegistryObject<ParticleType<TrailParticleOption>> TRAIL = PARTICLE_TYPES.register(
			"trail",
			() -> new ParticleType<TrailParticleOption>(false, TrailParticleOption.DESERIALIZER) {
				@Override
				public Codec<TrailParticleOption> codec() {
					return TrailParticleOption.CODEC;
				}
			}
	);
	public static final RegistryObject<ParticleType<ColorParticleOption>> TINTED_LEAVES = PARTICLE_TYPES.register(
			"tinted_leaves",
			() -> new ParticleType<ColorParticleOption>(false, ColorParticleOption.DESERIALIZER) {
				@Override
				public Codec<ColorParticleOption> codec() {
					return ColorParticleOption.codec(this);
				}
			}
	);
	public static final RegistryObject<ParticleType<ColorParticleOption>> TINTED_NEEDLES = PARTICLE_TYPES.register(
			"tinted_needles",
			() -> new ParticleType<ColorParticleOption>(false, ColorParticleOption.DESERIALIZER) {
				@Override
				public Codec<ColorParticleOption> codec() {
					return ColorParticleOption.codec(this);
				}
			}
	);
	public static final RegistryObject<ParticleType<GeyserParticleOptions>> GEYSER = PARTICLE_TYPES.register(
			"geyser",
			() -> new ParticleType<GeyserParticleOptions>(false, GeyserParticleOptions.DESERIALIZER) {
				@Override
				public Codec<GeyserParticleOptions> codec() {
					return GeyserParticleOptions.codec(this);
				}
			}
	);
	public static final RegistryObject<ParticleType<GeyserBaseParticleOptions>> GEYSER_BASE = PARTICLE_TYPES.register(
			"geyser_base",
			() -> new ParticleType<GeyserBaseParticleOptions>(false, GeyserBaseParticleOptions.DESERIALIZER) {
				@Override
				public Codec<GeyserBaseParticleOptions> codec() {
					return GeyserBaseParticleOptions.codec(this);
				}
			}
	);
	public static final RegistryObject<ParticleType<GeyserBaseParticleOptions>> GEYSER_POOF = PARTICLE_TYPES.register(
			"geyser_poof",
			() -> new ParticleType<GeyserBaseParticleOptions>(false, GeyserBaseParticleOptions.DESERIALIZER) {
				@Override
				public Codec<GeyserBaseParticleOptions> codec() {
					return GeyserBaseParticleOptions.codec(this);
				}
			}
	);
	public static final RegistryObject<ParticleType<GeyserParticleOptions>> GEYSER_PLUME = PARTICLE_TYPES.register(
			"geyser_plume",
			() -> new ParticleType<GeyserParticleOptions>(false, GeyserParticleOptions.DESERIALIZER) {
				@Override
				public Codec<GeyserParticleOptions> codec() {
					return GeyserParticleOptions.codec(this);
				}
			}
	);

	public static void create(IEventBus bus) {
		PARTICLE_TYPES.register(bus);
	}

	private static class ModParticleType<T extends ParticleOptions> extends ParticleType<T> {
		private final Codec<T> codec;

		public ModParticleType(boolean overrideLimiter, ParticleOptions.Deserializer<T> deserializer, Codec<T> codec) {
			super(overrideLimiter, deserializer);
			this.codec = codec;
		}

		@Override
		public @NotNull Codec<T> codec() {
			return this.codec;
		}
	}
}