package com.botrom.hoshimi_ca_mod.utils.compat.tacz.event;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.TimelessAPI;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common.AttachmentPropertyEvent;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.item.IGun;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public class ChangeGunPropertyEvent {
    @ApiStatus.Internal
    public static void internalOnAttachmentPropertyEvent(AttachmentPropertyEvent event) {
        ItemStack gunItem = event.getGunItem();
        IGun iGun = IGun.getIGunOrNull(gunItem);
        if (iGun == null) {
            return;
        }
        ResourceLocation gunId = iGun.getGunId(gunItem);
        TimelessAPI.getCommonGunIndex(gunId).ifPresent(gunIndex -> event.getCacheProperty().eval(gunItem, gunIndex.getGunData()));
    }
}
