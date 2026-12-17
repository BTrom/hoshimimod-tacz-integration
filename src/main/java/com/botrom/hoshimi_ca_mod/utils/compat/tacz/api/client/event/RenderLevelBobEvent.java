package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.event;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common.KubeJSGunEventPoster;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;

/**
 *
 */
public class RenderLevelBobEvent extends Event implements KubeJSGunEventPoster<RenderLevelBobEvent> {
    /**
     *
     */
    @Override
    public boolean isCancelable() {
        return true;
    }

    @Cancelable
    public static class BobHurt extends RenderLevelBobEvent {
        public BobHurt() {
            postClientEventToKubeJS(this);
        }
    }

    @Cancelable
    public static class BobView extends RenderLevelBobEvent {
        public BobView() {
            postClientEventToKubeJS(this);
        }
    }
}
