package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.entity;

import net.minecraft.world.entity.LivingEntity;

/**
 *
 *  LivingEntity
 */
public interface KnockBackModifier {
    /**
     * LivingEntity  Mixin
     */
    static KnockBackModifier fromLivingEntity(LivingEntity entity) {
        return (KnockBackModifier) entity;
    }

    /**
     *
     */
    void resetKnockBackStrength();

    /**
     *
     */
    double getKnockBackStrength();

    /**
     *
     */
    void setKnockBackStrength(double strength);
}
