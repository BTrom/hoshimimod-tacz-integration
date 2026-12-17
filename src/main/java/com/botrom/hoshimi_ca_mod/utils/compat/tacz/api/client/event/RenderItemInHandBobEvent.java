package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.event;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common.KubeJSGunEventPoster;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;

/**
 *
 */
public class RenderItemInHandBobEvent extends Event implements KubeJSGunEventPoster<RenderItemInHandBobEvent> {
    /**
     *
     */
    @Override
    public boolean isCancelable() {
        return true;
    }

    @Cancelable
    public static class BobHurt extends RenderItemInHandBobEvent {
        public BobHurt() {
            postClientEventToKubeJS(this);
        }
    }

    @Cancelable
    public static class BobView extends RenderItemInHandBobEvent {
        public BobView() {
            postClientEventToKubeJS(this);
        }
    }
}
