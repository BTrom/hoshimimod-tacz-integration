package com.botrom.hoshimi_ca_mod.utils.compat.tacz.util;

import com.mojang.blaze3d.vertex.PoseStack;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.renderer.item.ScreenItemVboContext;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.config.client.RenderConfig;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class RenderDistance {
    public static boolean inRenderHighPolyModelDistance(PoseStack poseStack) {
        // Only the active screen draw bypasses LOD; an open screen still renders the world first.
        if (ScreenItemVboContext.isActive()) {
            return true;
        }
        int distance = RenderConfig.GUN_LOD_RENDER_DISTANCE.get();
        if (distance <= 0) {
            return false;
        }
        Matrix4f matrix4f = poseStack.last().pose();
        float viewDistance = matrix4f.m30() * matrix4f.m30() + matrix4f.m31() * matrix4f.m31() + matrix4f.m32() * matrix4f.m32();
        return viewDistance < distance * distance;
    }
}
