package com.example.audiomixer;

/**
 * Represents a multiband EQ with 5 frequency bands
 */
public class MultibandEQ {
    // Frequency bands: 60Hz, 250Hz, 1kHz, 4kHz, 16kHz
    private float[] bandGains = {0, 0, 0, 0, 0};
    private float[] bandFrequencies = {60, 250, 1000, 4000, 16000};

    public void setBandGain(int bandIndex, float gainDb) {
        if (bandIndex >= 0 && bandIndex < bandGains.length) {
            bandGains[bandIndex] = gainDb;
        }
    }

    public float getBandGain(int bandIndex) {
        if (bandIndex >= 0 && bandIndex < bandGains.length) {
            return bandGains[bandIndex];
        }
        return 0;
    }

    public float[] getBandGains() {
        return bandGains.clone();
    }

    public float[] getBandFrequencies() {
        return bandFrequencies.clone();
    }

    public int getBandCount() {
        return bandGains.length;
    }
}
