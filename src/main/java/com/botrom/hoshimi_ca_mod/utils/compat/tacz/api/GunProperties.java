package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.modifier.ParameterizedCachePair;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.pojo.data.gun.*;
import com.google.common.base.Suppliers;
import com.google.common.reflect.TypeToken;
import it.unimi.dsi.fastutil.Pair;
import org.jetbrains.annotations.ApiStatus;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 *  AttachmentCacheProperty  key
 */
public class GunProperties {
    /**
     * @since 1.1.7
     */
    static final Map<String, GunProperty<?>> ALL = new ConcurrentHashMap<>();

    /**
     * @since 1.1.7
     */
    static final Supplier<Map<String ,GunProperty<?>>> ALL_CACHE_MODIFIABLE_BY_SCRIPT = Suppliers.memoize(() -> List.<GunProperty<?>>of(
            GunProperties.AMMO_SPEED,
            GunProperties.ARMOR_IGNORE,
            GunProperties.EFFECTIVE_RANGE,
            GunProperties.HEADSHOT_MULTIPLIER,
            GunProperties.KNOCKBACK,
            GunProperties.PIERCE,
            GunProperties.WEIGHT
    ).stream().collect(Collectors.toMap(GunProperty::name, Function.identity())));

    /**
     *
     *
     * @author ChloePrime
     * @since 1.1.7
     */
    public static Map<String, GunProperty<?>> all() {
        return Collections.unmodifiableMap(ALL);
    }

    /**
     *
     *
     * @author ChloePrime
     * @since 1.1.7
     */
    public static Map<String ,GunProperty<?>> allCacheModifiableByScript() {
        return ALL_CACHE_MODIFIABLE_BY_SCRIPT.get();
    }

    public static final GunProperty<Float>                                      ADS_TIME            = GunProperty.of("ads", Float.class);

    @Deprecated
    public static final GunProperty<Map<InaccuracyType, Float>>                 AIM_INACCURACY      = GunProperty.of("inaccuracy", new TypeToken<>() {});

    @CacheModifiableByScript
    @ValueModifiableAtRuntime(Float.class)
    public static final GunProperty<Float>                                      AMMO_SPEED          = GunProperty.of("ammo_speed", Float.class);

    @CacheModifiableByScript
    @ValueModifiableAtRuntime(Float.class)
    public static final GunProperty<Float>                                      ARMOR_IGNORE        = GunProperty.of("armor_ignore", Float.class);

    /**
     *
     *
     */
    @ValueModifiableAtRuntime(Float.class)
    public static final GunProperty<LinkedList<ExtraDamage.DistanceDamagePair>> DAMAGE              = GunProperty.of("damage", new TypeToken<>() {});

    @CacheModifiableByScript
    @ValueModifiableAtRuntime(Float.class)
    public static final GunProperty<Float>                                      EFFECTIVE_RANGE     = GunProperty.of("effective_range", Float.class);

    /**
     * @see RuntimeOnly#EXPLODE_ENABLED
     * @see RuntimeOnly#EXPLOSION_DAMAGE
     * @see RuntimeOnly#EXPLOSION_RADIUS
     * @see RuntimeOnly#EXPLOSION_KNOCKBACK
     * @see RuntimeOnly#EXPLOSION_DESTROYS_BLOCK
     * @see RuntimeOnly#EXPLOSION_DELAY
     */
    public static final GunProperty<ExplosionData>                              EXPLOSION           = GunProperty.of("explosion", ExplosionData.class);

    public static final GunProperty<MoveSpeed>                                  MOVE_SPEED          = GunProperty.of("movement_speed", MoveSpeed.class);

    @CacheModifiableByScript
    @ValueModifiableAtRuntime(Float.class)
    public static final GunProperty<Float>                                      HEADSHOT_MULTIPLIER = GunProperty.of("head_shot", Float.class);

    /**
     * @see RuntimeOnly#IGNITE_ENTITY
     * @see RuntimeOnly#IGNITE_ENTITY_TIME
     * @see RuntimeOnly#IGNITE_BLOCK
     */
    public static final GunProperty<Ignite>                                     IGNITE              = GunProperty.of("ignite", Ignite.class);

    @ValueModifiableAtRuntime(Float.class)
    public static final GunProperty<Map<InaccuracyType, Float>>                 INACCURACY          = GunProperty.of("inaccuracy", new TypeToken<>() {});

    @CacheModifiableByScript
    @ValueModifiableAtRuntime(Float.class)
    public static final GunProperty<Float>                                      KNOCKBACK           = GunProperty.of("knockback", Float.class);

    @CacheModifiableByScript
    @ValueModifiableAtRuntime(Integer.class)
    public static final GunProperty<Integer>                                    PIERCE              = GunProperty.of("pierce", Integer.class);

    public static final GunProperty<GunRecoilPushData>                          RECOIL_PUSH         = GunProperty.of("recoil_push", GunRecoilPushData.class);

    public static final GunProperty<ParameterizedCachePair<Float, Float>>       RECOIL              = GunProperty.of("recoil", new TypeToken<>() {});
    public static final GunProperty<Integer>                                    ROUNDS_PER_MINUTE   = GunProperty.of("rpm", Integer.class);

    /**
     * @see RuntimeOnly#SOUND_DISTANCE
     */
    public static final GunProperty<Pair<Integer, Boolean>>                     SILENCE             = GunProperty.of("silence", new TypeToken<>() {});

    @CacheModifiableByScript
    public static final GunProperty<Float>                                      WEIGHT              = GunProperty.of("weight_modifier", Float.class);

    /**
     *
     *
     *
     * @author ChloePrime
     * @since 1.1.7
     */
    @ApiStatus.Experimental
    public static final class RuntimeOnly {
        /**
         *
         */
        @ValueModifiableAtRuntime(Float.class)
        public static final String MAX_HEAT = "max_heat";

        /**
         *
         */
        @ValueModifiableAtRuntime(Integer.class)
        public static final String BULLET_AMOUNT = "bullet_amount";

        /**
         *
         *  Burst
         */
        @ValueModifiableAtRuntime(Integer.class)
        public static final String BURST_COUNT = "burst_count";

        /**
         * ms
         *  Burst
         */
        @ValueModifiableAtRuntime(Long.class)
        public static final String BURST_SHOOT_INTERVAL = "burst_shoot_interval";

        /**
         * s
         */
        @ValueModifiableAtRuntime(Float.class)
        public static final String BULLET_LIFE = "bullet_life";

        /**
         *
         */
        @ValueModifiableAtRuntime(Float.class)
        public static final String BULLET_GRAVITY = "bullet_gravity";

        /**
         *
         */
        @ValueModifiableAtRuntime(Float.class)
        public static final String BULLET_FRICTION = "bullet_friction";

        /**
         *
         */
        @ValueModifiableAtRuntime(Integer.class)
        public static final String SOUND_DISTANCE = "sound_distance";

        /**
         *
         */
        @ValueModifiableAtRuntime(Boolean.class)
        public static final String IGNITE_ENTITY = "ignite_entity";

        /**
         *  tick
         */
        @ValueModifiableAtRuntime(Integer.class)
        public static final String IGNITE_ENTITY_TIME = "ignite_entity_time";

        /**
         *
         */
        @ValueModifiableAtRuntime(Boolean.class)
        public static final String IGNITE_BLOCK = "ignite_block";

        /**
         *
         *
         */
        @ValueModifiableAtRuntime(Boolean.class)
        public static final String EXPLODE_ENABLED = "explode_enabled";

        /**
         *
         *
         */
        @ValueModifiableAtRuntime(Float.class)
        public static final String EXPLOSION_DAMAGE = "explosion_damage";

        /**
         *
         *
         */
        @ValueModifiableAtRuntime(Float.class)
        public static final String EXPLOSION_RADIUS = "explosion_radius";

        /**
         *
         *
         */
        @ValueModifiableAtRuntime(Boolean.class)
        public static final String EXPLOSION_KNOCKBACK = "explosion_knockback";

        /**
         *
         *
         */
        @ValueModifiableAtRuntime(Boolean.class)
        public static final String EXPLOSION_DESTROYS_BLOCK = "explosion_destroys_block";

        /**
         * s
         *
         */
        @ValueModifiableAtRuntime(Float.class)
        public static final String EXPLOSION_DELAY = "explosion_delay";
    }

    private GunProperties() {
    }
}
