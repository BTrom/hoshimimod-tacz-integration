package com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.model.listener.model;

import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.AnimationListener;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation.ObjectAnimationChannel;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.client.model.bedrock.ModelRendererWrapper;
import com.botrom.hoshimi_ca_mod.utils.compat.tacz.util.math.MathUtil;

public class ModelRotateListener implements AnimationListener {
    private final ModelRendererWrapper rendererWrapper;

    public ModelRotateListener(ModelRendererWrapper rendererWrapper) {
        this.rendererWrapper = rendererWrapper;
    }

    @Override
    public void update(float[] values, boolean blend) {
        if (values.length == 4) {
            values = MathUtil.toEulerAngles(values);
        }
        if (blend) {
            float[] angles = MathUtil.toEulerAngles(rendererWrapper.getAdditionalQuaternion());
            values[0] += angles[0];
            values[1] += angles[1];
            values[2] += angles[2];
        }
        MathUtil.toQuaternion(values[0], values[1], values[2], rendererWrapper.getAdditionalQuaternion());
    }

    @Override
    public float[] initialValue() {
        return MathUtil.toQuaternion(rendererWrapper.getRotateAngleX(), rendererWrapper.getRotateAngleY(), rendererWrapper.getRotateAngleZ());
    }

    @Override
    public ObjectAnimationChannel.ChannelType getType() {
        return ObjectAnimationChannel.ChannelType.ROTATION;
    }
}
