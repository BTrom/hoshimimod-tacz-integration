package com.botrom.hoshimi_ca_mod.utils.compat.tacz.entity.shooter;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.entity.IGunOperator;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.entity.ReloadState;
import net.minecraft.world.entity.LivingEntity;

public class LivingEntitySprint {
    private final LivingEntity shooter;
    private final ShooterDataHolder data;

    public LivingEntitySprint(LivingEntity shooter, ShooterDataHolder data) {
        this.shooter = shooter;
        this.data = data;
    }

    public boolean getProcessedSprintStatus(boolean sprint) {
        IGunOperator gunOperator = IGunOperator.fromLivingEntity(shooter);
        boolean isAiming = gunOperator.getSynIsAiming();
        ReloadState.StateType reloadStateType = gunOperator.getSynReloadState().getStateType();
        if (isAiming || (reloadStateType.isReloading() && !reloadStateType.isReloadFinishing())) {
            return false;
        } else {
            return sprint;
        }
    }
}
