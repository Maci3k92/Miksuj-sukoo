package com.example.audiomixer;

/**
 * Main audio mixer combining EQ, delay, and distortion effects
 */
public class AudioMixer {
    private MultibandEQ eq;
    private DelayEffect delay;
    private DistortionEffect distortion;
    private float masterVolume;

    public AudioMixer() {
        this.eq = new MultibandEQ();
        this.delay = new DelayEffect();
        this.distortion = new DistortionEffect();
        this.masterVolume = 1.0f;
    }

    public MultibandEQ getEQ() {
        return eq;
    }

    public DelayEffect getDelay() {
        return delay;
    }

    public DistortionEffect getDistortion() {
        return distortion;
    }

    public void setMasterVolume(float volume) {
        this.masterVolume = Math.max(0, Math.min(1, volume));
    }

    public float getMasterVolume() {
        return masterVolume;
    }

    public void resetAll() {
        eq = new MultibandEQ();
        delay = new DelayEffect();
        distortion = new DistortionEffect();
        masterVolume = 1.0f;
    }
}
