package com.botrom.hoshimi_ca_mod.utils.compat.tacz.entity.shooter;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.gun.AbstractGunItem;
import net.minecraft.world.entity.LivingEntity;

public class LivingEntityHeat {

    private final LivingEntity shooter;
    private final ShooterDataHolder data;

    public LivingEntityHeat(LivingEntity shooter, ShooterDataHolder dataHolder) {
        this.shooter = shooter;
        this.data = dataHolder;
    }

    public void tickHeat() {
        var gunStack = shooter.getMainHandItem();
        if (gunStack.getItem() instanceof AbstractGunItem gunItem) {
            gunItem.tickHeat(data, gunStack, shooter);
        }
    }
}
