package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.entity;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.EntityHitResult;

/**
 *  {@link LivingEntity}
 */
public interface ITargetEntity {
    /**
     * @param projectile
     * @param result
     * @param source
     * @param damage
     */
    void onProjectileHit(Entity projectile, EntityHitResult result, DamageSource source, float damage);
}
