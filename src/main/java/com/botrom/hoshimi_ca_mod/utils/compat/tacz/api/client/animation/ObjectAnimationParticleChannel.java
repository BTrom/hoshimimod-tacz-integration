package com.botrom.hoshimi_ca_mod.utils.compat.tacz.api.client.animation;

import com.github.mcmodderanchor.simplebedrockmodel.v1.common.resource.pojo.ParticleEffectData;

import java.util.Arrays;
import java.util.List;

/**
 *  {@code particle_effects}
 * <p>
 *  {@link ObjectAnimationSoundChannel}
 */
public class ObjectAnimationParticleChannel {
    public double[] keyframeTimeS;
    public ParticleEffectData[] keyframeData;

    public ObjectAnimationParticleChannel() {
    }

    public ObjectAnimationParticleChannel(ObjectAnimationParticleChannel source) {
        this.keyframeTimeS = source.keyframeTimeS;
        this.keyframeData = source.keyframeData;
    }

    /**
     *  (fromTimeS, toTimeS]
     */
    public void collectParticles(double fromTimeS, double toTimeS, List<ParticleEffectData> sink) {
        if (keyframeTimeS == null || keyframeTimeS.length == 0 || fromTimeS == toTimeS) {
            return;
        }
        if (fromTimeS > toTimeS && fromTimeS <= getEndTimeS()) {
            //  [0, to] [from, end]
            collect(0, toTimeS, sink);
            toTimeS = getEndTimeS();
        }
        int from = computeIndex(fromTimeS, true);
        int to = computeIndex(toTimeS, false);
        for (int i = from + 1; i <= to; i++) {
            sink.add(keyframeData[i]);
        }
    }

    private void collect(double fromTimeS, double toTimeS, List<ParticleEffectData> sink) {
        int from = computeIndex(fromTimeS, true);
        int to = computeIndex(toTimeS, false);
        for (int i = from + 1; i <= to; i++) {
            sink.add(keyframeData[i]);
        }
    }

    public double getEndTimeS() {
        return keyframeTimeS[keyframeTimeS.length - 1];
    }

    private int computeIndex(double timeS, boolean open) {
        int index = Arrays.binarySearch(keyframeTimeS, timeS);
        if (index >= 0) {
            return open ? index - 1 : index;
        }
        return -index - 2;
    }
}
