package com.botrom.hoshimi_ca_mod.utils.compat.tacz.init;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.entity.sync.core.DataHolder;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class CapabilityRegistry {
    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(DataHolder.class);
    }
}
