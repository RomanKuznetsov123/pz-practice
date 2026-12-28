package com.example.mediaapp;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private SeekBar seekBar;
    private TextView timeText;
    private final Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button playButton = findViewById(R.id.playButton);
        Button pauseButton = findViewById(R.id.pauseButton);
        Button stopButton = findViewById(R.id.stopButton);
        seekBar = findViewById(R.id.seekBar);
        timeText = findViewById(R.id.timeText);

        // Создаём MediaPlayer из файла res/raw/sound.mp3
        mediaPlayer = MediaPlayer.create(this, R.raw.sound);

        seekBar.setMax(mediaPlayer.getDuration());
        updateTimeText(0);

        playButton.setOnClickListener(v -> {
            mediaPlayer.start();
            playButton.setEnabled(false);
            pauseButton.setEnabled(true);
            updateSeekBar();
        });

        pauseButton.setOnClickListener(v -> {
            mediaPlayer.pause();
            playButton.setEnabled(true);
            pauseButton.setEnabled(false);
        });

        stopButton.setOnClickListener(v -> {
            mediaPlayer.stop();
            playButton.setEnabled(true);
            pauseButton.setEnabled(false);
            seekBar.setProgress(0);
            updateTimeText(0);

            // После stop() нужно снова подготовить плеер
            try {
                mediaPlayer.prepare();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // Естественное завершение воспроизведения
        mediaPlayer.setOnCompletionListener(mp -> {
            playButton.setEnabled(true);
            pauseButton.setEnabled(false);
            seekBar.setProgress(0);
            updateTimeText(0);
        });

        // Перемотка через SeekBar
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    mediaPlayer.seekTo(progress);
                    updateTimeText(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    // Периодически обновляем SeekBar во время воспроизведения
    private void updateSeekBar() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            seekBar.setProgress(mediaPlayer.getCurrentPosition());
            updateTimeText(mediaPlayer.getCurrentPosition());
            handler.postDelayed(this::updateSeekBar, 500);
        }
    }

    private void updateTimeText(int milliseconds) {
        int totalSeconds = milliseconds / 1000;
        int durationSeconds = mediaPlayer != null ? mediaPlayer.getDuration() / 1000 : 0;
        timeText.setText(String.format(Locale.getDefault(), "%d:%02d / %d:%02d",
                totalSeconds / 60, totalSeconds % 60,
                durationSeconds / 60, durationSeconds % 60));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();

        // Обязательно освобождаем MediaPlayer, иначе он продолжит играть
        handler.removeCallbacksAndMessages(null);
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
