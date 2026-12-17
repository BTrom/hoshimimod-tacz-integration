package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.animation.third;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.TimelessAPI;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.other.ThirdPersonManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.entity.IGunOperator;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.GunDisplayInstance;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.playeranimator.PlayerAnimatorCompat;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class InnerThirdPersonManager {
    public static void setRotationAnglesHead(LivingEntity entityIn, ModelPart rightArm, ModelPart leftArm, ModelPart body, ModelPart head, float limbSwingAmount) {
        if (AnimationRenderContext.isFirstPersonHand(entityIn) || !PlayerAnimatorCompat.canPlayAnimation(entityIn)) {
            return;
        }
        if (entityIn instanceof IGunOperator operator) {
            ItemStack mainHandItem = entityIn.getMainHandItem();
            TimelessAPI.getGunDisplay(mainHandItem).ifPresent(display -> {
                if (!PlayerAnimatorCompat.hasPlayerAnimator3rd(entityIn, display)) {
                    playVanillaAnimation(entityIn, rightArm, leftArm, body, head, operator, display);
                }
            });
        }
    }

    private static void playVanillaAnimation(LivingEntity entityIn, ModelPart rightArm, ModelPart leftArm, ModelPart body, ModelPart head, IGunOperator operator, GunDisplayInstance display) {
        String animation = display.getThirdPersonAnimation();
        float aimingProgress = operator.getSynAimingProgress();
        if (aimingProgress <= 0) {
            ThirdPersonManager.getAnimation(animation).animateGunHold(entityIn, rightArm, leftArm, body, head);
        } else {
            ThirdPersonManager.getAnimation(animation).animateGunAim(entityIn, rightArm, leftArm, body, head, aimingProgress);
        }
    }
}
