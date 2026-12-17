package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.gameplay;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.entity.ShootResult;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gameplay.LocalPlayerDataHolder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

/**
 *
 *  LocalPlayer
 */
@OnlyIn(Dist.CLIENT)
public interface IClientPlayerGunOperator {
    /**
     * LocalPlayer  Mixin
     */
    static IClientPlayerGunOperator fromLocalPlayer(LocalPlayer player) {
        return (IClientPlayerGunOperator) player;
    }

    /**
     *
     *
     * @return
     */
    ShootResult shoot();

    /**
     *
     */
    void draw(ItemStack lastItem);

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
    void inspect();

    /**
     *
     */
    void fireSelect();

    /**
     *
     */
    void aim(boolean isAim);

    /**
     *
     */
    void crawl(boolean isCrawl);

    /**
     *
     */
    void melee();

    /**
     *
     */
    boolean isAim();

    /**
     *
     */
    boolean isCrawl();

    LocalPlayerDataHolder getDataHolder();

    /**
     *
     *
     * @return 0-11  100%
     */
    float getClientAimingProgress(float partialTicks);

    /**
     *
     */
    long getClientShootCoolDown();

    boolean isReadyToDraw();

    void resetDraw();

    boolean chargeShoot(boolean isCharge);

    float getChargeProgress();

    boolean isCharging();
}
