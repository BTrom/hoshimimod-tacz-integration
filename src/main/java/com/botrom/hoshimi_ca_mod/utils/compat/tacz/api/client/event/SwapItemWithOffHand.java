package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.event;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common.KubeJSGunEventPoster;
import net.minecraftforge.eventbus.api.Event;

/**
 *
 */
public class SwapItemWithOffHand extends Event implements KubeJSGunEventPoster<SwapItemWithOffHand> {
    public SwapItemWithOffHand() {
        postClientEventToKubeJS(this);
    }
}
