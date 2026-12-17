package com.botrom.hoshimi_ca_mod.utils.mixins.tacz;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.gameplay.LocalPlayerDataHolder;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.util.time.GunTime;
import net.minecraft.client.gui.components.AbstractButton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractButton.class)
public class AbstractButtonMixin {
    /**
     * 记录点击按钮的时间，后续方便给予射击冷却，防止点击按钮后误触开火
     */
    @Inject(method = "onClick(DD)V", at = @At("HEAD"))
    public void onClickHead(double mouseX, double mouseY, CallbackInfo ci) {
        LocalPlayerDataHolder.clientClickButtonTimestamp = GunTime.nowMillis();
    }
}
