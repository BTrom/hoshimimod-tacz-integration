package com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.message.handshake;

import com.botrom.hoshimi_ca_mod.HoshimiCulinaryMod;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.IMessage;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.network.LoginIndexHolder;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

import java.util.function.Supplier;

public class Acknowledge extends LoginIndexHolder implements IMessage<Acknowledge> {
    public static final Marker ACKNOWLEDGE = MarkerManager.getMarker("HANDSHAKE_ACKNOWLEDGE");

    @Override
    public void encode(Acknowledge message, FriendlyByteBuf buffer) {
    }

    @Override
    public Acknowledge decode(FriendlyByteBuf buf) {
        return new Acknowledge();
    }

    @Override
    public void handle(Acknowledge message, Supplier<NetworkEvent.Context> c) {
        HoshimiCulinaryMod.LOGGER.debug(ACKNOWLEDGE, "Received acknowledgement from client");
        c.get().setPacketHandled(true);
    }
}
