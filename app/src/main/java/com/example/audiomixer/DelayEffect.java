package com.example.audiomixer;

/**
 * Delay effect processor
 */
public class DelayEffect {
    private float delayTime; // in milliseconds
    private float feedback;
    private float wetLevel;
    private float dryLevel;

    public DelayEffect() {
        this.delayTime = 500; // 500ms default
        this.feedback = 0.5f;
        this.wetLevel = 0.5f;
        this.dryLevel = 0.5f;
    }

    public void setDelayTime(float timeMs) {
        this.delayTime = Math.max(10, Math.min(5000, timeMs));
    }

    public void setFeedback(float feedback) {
        this.feedback = Math.max(0, Math.min(1, feedback));
    }

    public void setWetLevel(float level) {
        this.wetLevel = Math.max(0, Math.min(1, level));
    }

    public void setDryLevel(float level) {
        this.dryLevel = Math.max(0, Math.min(1, level));
    }

    public float getDelayTime() {
        return delayTime;
    }

    public float getFeedback() {
        return feedback;
    }

    public float getWetLevel() {
        return wetLevel;
    }

    public float getDryLevel() {
        return dryLevel;
    }
}
