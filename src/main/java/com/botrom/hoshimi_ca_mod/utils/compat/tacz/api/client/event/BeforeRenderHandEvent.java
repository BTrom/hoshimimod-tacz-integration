package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.event;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common.KubeJSGunEventPoster;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraftforge.eventbus.api.Event;

/**
 *  ItemInHandRenderer#renderHandsWithItems
 *
 */
public class BeforeRenderHandEvent extends Event implements KubeJSGunEventPoster<BeforeRenderHandEvent> {
    private final PoseStack poseStack;

    public BeforeRenderHandEvent(PoseStack poseStack) {
        this.poseStack = poseStack;
        postClientEventToKubeJS(this);
    }

    public PoseStack getPoseStack() {
        return poseStack;
    }
}
