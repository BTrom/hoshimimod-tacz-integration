package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.event.common;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.kubejs.events.TimelessClientEvents;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.kubejs.events.TimelessCommonEvents;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.compat.kubejs.events.TimelessServerEvents;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.ModList;

public interface KubeJSGunEventPoster<E extends Event> {
    default void postEventToKubeJS(E event) {
        if (ModList.get().isLoaded("kubejs")) {
            TimelessCommonEvents.INSTANCE.postKubeJSEvent(event);
        }
    }

    //
    default void postClientEventToKubeJS(E event) {
        if (ModList.get().isLoaded("kubejs")) {
            TimelessClientEvents.INSTANCE.postKubeJSEvent(event);
        }
    }

    //
    default void postServerEventToKubeJS(E event) {
        if (ModList.get().isLoaded("kubejs")) {
            TimelessServerEvents.INSTANCE.postKubeJSEvent(event);
        }
    }
}
