package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.interpolator;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.AnimationChannelContent;

public interface Interpolator extends Cloneable {
    void compile(AnimationChannelContent content);

    float[] interpolate(int indexFrom, int indexTo, float alpha);

    Interpolator clone();
}
