package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation;


import javax.annotation.Nullable;

public interface AnimationListenerSupplier {
    @Nullable
    AnimationListener supplyListeners(String nodeName, ObjectAnimationChannel.ChannelType type);
}
