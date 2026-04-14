package com.example.audiomixer;

/**
 * Distortion effect processor
 */
public class DistortionEffect {
    private float drive;
    private float tone;
    private float level;
    private boolean enabled;

    public DistortionEffect() {
        this.drive = 0;
        this.tone = 0.5f;
        this.level = 0.5f;
        this.enabled = false;
    }

    public void setDrive(float drive) {
        this.drive = Math.max(0, Math.min(100, drive));
    }

    public void setTone(float tone) {
        this.tone = Math.max(0, Math.min(1, tone));
    }

    public void setLevel(float level) {
        this.level = Math.max(0, Math.min(1, level));
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public float getDrive() {
        return drive;
    }

    public float getTone() {
        return tone;
    }

    public float getLevel() {
        return level;
    }

    public boolean isEnabled() {
        return enabled;
    }
}
