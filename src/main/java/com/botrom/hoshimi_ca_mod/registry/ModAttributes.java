package com.botrom.hoshimi_ca_mod.registry;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModAttributes {
    public static final DeferredRegister<Attribute> ATTRIBUTES =
            DeferredRegister.create(ForgeRegistries.ATTRIBUTES, HoshimiCulinaryMod.MOD_ID);

    public static final RegistryObject<Attribute> WAYPOINT_TRANSMIT_RANGE = ATTRIBUTES.register(
            "waypoint_transmit_range",
            () -> new RangedAttribute(
                    "attribute.name.waypoint_transmit_range",
                    0.0,
                    0.0,
                    6.0E7
            )
    );

    public static final RegistryObject<Attribute> WAYPOINT_RECEIVE_RANGE = ATTRIBUTES.register(
            "waypoint_receive_range",
            () -> new RangedAttribute(
                    "attribute.name.waypoint_receive_range",
                    0.0,
                    0.0,
                    6.0E7
            )
    );

    public static final RegistryObject<Attribute> AIR_DRAG_MODIFIER = ATTRIBUTES.register(
            "air_drag_modifier",
            () -> new RangedAttribute(
                    "attribute.name.air_drag_modifier",
                    1.0,
                    0.0,
                    2048.0
            ).setSyncable(true)
    );

    public static final RegistryObject<Attribute> BOUNCINESS = ATTRIBUTES.register(
            "bounciness",
            () -> new RangedAttribute(
                    "attribute.name.bounciness",
                    0.0,
                    0.0,
                    1.0
            ).setSyncable(true)
    );

    public static final RegistryObject<Attribute> FRICTION_MODIFIER = ATTRIBUTES.register(
            "friction_modifier",
            () -> new RangedAttribute(
                    "attribute.name.friction_modifier",
                    1.0,
                    0.0,
                    2048.0
            ).setSyncable(true)
    );

    public static final RegistryObject<Attribute> BULLET_RESISTANCE = ATTRIBUTES.register(
            "hoshimimod.bullet_resistance",
            () -> new RangedAttribute(
                    "attribute.name.hoshimimod.bullet_resistance",
                    0.0D,
                    0.0D,
                    1.0D
            ).setSyncable(true));


    public static void register(IEventBus eventBus) {
        ATTRIBUTES.register(eventBus);
    }
}