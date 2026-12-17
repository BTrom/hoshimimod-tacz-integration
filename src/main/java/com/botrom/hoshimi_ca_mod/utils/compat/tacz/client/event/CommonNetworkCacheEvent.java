package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.event;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.resource.ClientIndexManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.message.ServerMessageSyncGunPack;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.CommonAssetsManager;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.resource.network.CommonNetworkCache;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT, modid = HoshimiCulinaryMod.MOD_ID)
public class CommonNetworkCacheEvent {
    @SubscribeEvent
    public static void onClientPlayerLoggingIn(ClientPlayerNetworkEvent.LoggingIn event) {
        ServerMessageSyncGunPack.clearPendingSync();
        if (event.getConnection() == null || event.getConnection().isMemoryConnection()) {
            return;
        }
        CommonAssetsManager.clearInstance();
        CommonNetworkCache.INSTANCE.clear();
        ClientIndexManager.clear();
    }

    @SubscribeEvent
    public static void onClientPlayerLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ServerMessageSyncGunPack.clearPendingSync();
    }
}
