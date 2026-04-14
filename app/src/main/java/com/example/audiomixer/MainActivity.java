package com.example.audiomixer;

import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    private AudioMixer audioMixer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        audioMixer = new AudioMixer();
        initializeUI();
    }

    private void initializeUI() {
        // Master Volume
        SeekBar masterVolumeSeekBar = findViewById(R.id.masterVolumeSeekBar);
        TextView masterVolumeValue = findViewById(R.id.masterVolumeValue);
        masterVolumeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float volume = progress / 100f;
                audioMixer.setMasterVolume(volume);
                masterVolumeValue.setText(String.format("%.0f%%", volume * 100));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Multiband EQ
        setupEQBand(0, R.id.eq60HzSeekBar, R.id.eq60HzValue);
        setupEQBand(1, R.id.eq250HzSeekBar, R.id.eq250HzValue);
        setupEQBand(2, R.id.eq1kHzSeekBar, R.id.eq1kHzValue);
        setupEQBand(3, R.id.eq4kHzSeekBar, R.id.eq4kHzValue);
        setupEQBand(4, R.id.eq16kHzSeekBar, R.id.eq16kHzValue);

        // Delay Effect
        SeekBar delayTimeSeekBar = findViewById(R.id.delayTimeSeekBar);
        TextView delayTimeValue = findViewById(R.id.delayTimeValue);
        delayTimeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float delayMs = (progress / 100f) * 5000; // 0-5000ms
                audioMixer.getDelay().setDelayTime(delayMs);
                delayTimeValue.setText(String.format("%.0fms", delayMs));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Distortion Effect
        Switch distortionSwitch = findViewById(R.id.distortionSwitch);
        distortionSwitch.setOnCheckedChangeListener((buttonView, isChecked) ->
                audioMixer.getDistortion().setEnabled(isChecked)
        );

        SeekBar distortionDriveSeekBar = findViewById(R.id.distortionDriveSeekBar);
        TextView distortionDriveValue = findViewById(R.id.distortionDriveValue);
        distortionDriveSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                audioMixer.getDistortion().setDrive(progress);
                distortionDriveValue.setText(String.format("%.0f", (float) progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Reset Button
        Button resetButton = findViewById(R.id.resetButton);
        resetButton.setOnClickListener(v -> resetMixer());
    }

    private void setupEQBand(int bandIndex, int seekBarId, int textViewId) {
        SeekBar seekBar = findViewById(seekBarId);
        TextView valueText = findViewById(textViewId);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                float gainDb = (progress - 50) * 0.4f; // -20dB to +20dB
                audioMixer.getEQ().setBandGain(bandIndex, gainDb);
                valueText.setText(String.format("%.1fdB", gainDb));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }

    private void resetMixer() {
        audioMixer.resetAll();
        // Reset all UI elements
        ((SeekBar) findViewById(R.id.masterVolumeSeekBar)).setProgress(100);
        ((SeekBar) findViewById(R.id.eq60HzSeekBar)).setProgress(50);
        ((SeekBar) findViewById(R.id.eq250HzSeekBar)).setProgress(50);
        ((SeekBar) findViewById(R.id.eq1kHzSeekBar)).setProgress(50);
        ((SeekBar) findViewById(R.id.eq4kHzSeekBar)).setProgress(50);
        ((SeekBar) findViewById(R.id.eq16kHzSeekBar)).setProgress(50);
        ((SeekBar) findViewById(R.id.delayTimeSeekBar)).setProgress(25);
        ((Switch) findViewById(R.id.distortionSwitch)).setChecked(false);
        ((SeekBar) findViewById(R.id.distortionDriveSeekBar)).setProgress(0);
    }
}
