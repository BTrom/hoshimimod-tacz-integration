package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.other;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.LivingEntity;

public interface IThirdPersonAnimation {
    /**
     *
     *
     * @param entity
     * @param rightArm
     * @param leftArm
     * @param head
     */
    void animateGunHold(LivingEntity entity, ModelPart rightArm, ModelPart leftArm, ModelPart body, ModelPart head);

    /**
     *
     *
     * @param entity
     * @param rightArm
     * @param leftArm
     * @param head
     * @param aimProgress  0-1
     */
    void animateGunAim(LivingEntity entity, ModelPart rightArm, ModelPart leftArm, ModelPart body, ModelPart head, float aimProgress);
}
