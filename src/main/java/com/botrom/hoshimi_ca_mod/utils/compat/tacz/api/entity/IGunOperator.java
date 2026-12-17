package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.entity;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.entity.shooter.ShooterDataHolder;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.modifier.AttachmentCacheProperty;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import javax.annotation.Nullable;
import java.util.function.Supplier;

public interface IGunOperator {
    /**
     * LivingEntity  Mixin
     */
    static IGunOperator fromLivingEntity(LivingEntity entity) {
        return (IGunOperator) entity;
    }

    /**
     *
     */
    long getSynShootCoolDown();

    /**
     *
     */
    long getSynMeleeCoolDown();

    /**
     *
     */
    long getSynDrawCoolDown();

    /**
     *
     */
    boolean getSynIsBolting();

    /**
     *
     */
    ReloadState getSynReloadState();

    /**
     *
     */
    float getSynAimingProgress();

    /**
     *
     *  getSynAimingProgress() > 0
     *
     */
    boolean getSynIsAiming();

    /**
     *
     *  sprintTime 0
     */
    float getSynSprintTime();

    /**
     *
     */
    void initialData();

    /**
     *
     */
    void draw(Supplier<ItemStack> itemStackSupplier);

    /**
     *
     */
    void bolt();

    /**
     *
     */
    void reload();

    /**  */
    void unloadAmmo();

    /**
     *
     */
    void cancelReload();

    /**
     *
     */
    void fireSelect();

    /**
     *
     */
    void zoom();

    /**
     *
     */
    void melee();

    /**
     *
     *
     * @param pitch ( xRot )
     * @param yaw   ( yRot )
     * @return
     */
    ShootResult shoot(Supplier<Float> pitch, Supplier<Float> yaw);

    /**
     *  timestamp
     *
     * @param pitch ( xRot )
     * @param yaw   ( yRot )
     * @param timestamp  base timestamp
     * @return
     */
    ShootResult shoot(Supplier<Float> pitch, Supplier<Float> yaw, long timestamp);

    default ShootResult shoot(Supplier<Float> pitch, Supplier<Float> yaw, long timestamp, float chargeProgress) {
        return shoot(pitch, yaw, timestamp);
    }

    /**
     *
     *
     * @return  false
     */
    boolean needCheckAmmo();

    /**
     *
     *
     * @return  false
     */
    boolean consumesAmmoOrNot();

    /**
     *
     *
     *
     * @see com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gameplay.LocalPlayerSprint#getProcessedSprintStatus
     */
    boolean getProcessedSprintStatus(boolean sprint);

    /**
     *
     *
     * @param isAim
     */
    void aim(boolean isAim);

    /**
     *
     */
    void crawl(boolean isCrawl);

    /**
     *
     * <p>
     *
     *
     * @param cacheProperty
     */
    void updateCacheProperty(AttachmentCacheProperty cacheProperty);

    /**
     *
     *
     * @return  null
     */
    @Nullable
    AttachmentCacheProperty getCacheProperty();

    ShooterDataHolder getDataHolder();

    /**
     *  1
     * @param tracerCountInterval
     * @return
     */
    boolean nextBulletIsTracer(int tracerCountInterval);
}
