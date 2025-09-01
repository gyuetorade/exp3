package com.example.experiment3;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity4 extends AppCompatActivity {

    private TextView previewText;
    private SeekBar textSizeSeekBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main4);

        previewText = findViewById(R.id.previewText);
        textSizeSeekBar = findViewById(R.id.textSizeSeekBar);

        SharedPreferences prefs = getSharedPreferences("Settings", MODE_PRIVATE);
        int savedSize = prefs.getInt("textSize", 16);

        // Apply saved size
        previewText.setTextSize(savedSize);
        textSizeSeekBar.setProgress(savedSize);

        // Change size in real time
        textSizeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                previewText.setTextSize(progress);
                prefs.edit().putInt("textSize", progress).apply();
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }
}
