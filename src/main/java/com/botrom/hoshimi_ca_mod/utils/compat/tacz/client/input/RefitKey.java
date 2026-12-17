package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.input;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.gameplay.IClientPlayerGunOperator;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IGun;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gui.GunRefitScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import org.lwjgl.glfw.GLFW;

import static com.botrom.hoshimi_ca_mod.utils.compat.tacz.util.InputExtraCheck.isInGame;


@OnlyIn(Dist.CLIENT)
public class RefitKey {
    public static final KeyMapping REFIT_KEY = new KeyMapping("key.tacz.refit.desc",
            KeyConflictContext.IN_GAME,
            KeyModifier.NONE,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_Z,
            "key.category.tacz");

    public static void onRefitPress() {
        if (!isInGame()) {
            return;
        }
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null || player.isSpectator() || !IGun.mainHandHoldGun(player)) {
            return;
        }
        if (IClientPlayerGunOperator.fromLocalPlayer(player).isCharging()) {
            return;
        }
        IGun iGun = IGun.getIGunOrNull(player.getMainHandItem());
        if (iGun != null && iGun.hasAttachmentLock(player.getMainHandItem())) {
            return;
        }
        mc.setScreen(new GunRefitScreen());
    }
}
