package com.example.musicplayerlu;

import android.app.Dialog;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ShowLinkActivity extends AppCompatActivity {

    TextView linkText;
    MediaPlayer mediaPlayer;
    boolean isPrepared = false;
    String link = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show_link);

        linkText = findViewById(R.id.linkText);
        link = getIntent().getStringExtra("music_link");

        if (link != null && !link.isEmpty()) {
            linkText.setText(link);
            linkText.setOnClickListener(v -> showMusicDialog(link));
        } else {
            linkText.setText("❌ لینکی دریافت نشد");
            Toast.makeText(this, "هیچ لینکی به این صفحه داده نشده", Toast.LENGTH_SHORT).show();
        }
    }

    private void showMusicDialog(String link) {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.dialog_music);
        dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);

        TextView playBtn = dialog.findViewById(R.id.playBtn);
        TextView stopBtn = dialog.findViewById(R.id.stopBtn);

        playBtn.setOnClickListener(v -> {
            if (link == null || link.trim().isEmpty()) {
                Toast.makeText(this, "لینک معتبر نیست", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                if (mediaPlayer == null) {
                    mediaPlayer = new MediaPlayer();
                    mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
                    mediaPlayer.setDataSource(link);

                    mediaPlayer.setOnPreparedListener(mp -> {
                        isPrepared = true;
                        mp.start();
                        Toast.makeText(this, "🎵 پخش شروع شد", Toast.LENGTH_SHORT).show();
                    });

                    mediaPlayer.setOnErrorListener((mp, what, extra) -> {
                        Toast.makeText(this, "خطا در MediaPlayer (" + what + ")", Toast.LENGTH_SHORT).show();
                        return true;
                    });

                    mediaPlayer.prepareAsync();
                    Toast.makeText(this, "در حال آماده‌سازی...", Toast.LENGTH_SHORT).show();

                } else if (isPrepared && !mediaPlayer.isPlaying()) {
                    mediaPlayer.start();
                    Toast.makeText(this, "🎶 ادامه پخش", Toast.LENGTH_SHORT).show();
                }

            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "⚠️ خطا در پخش: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        stopBtn.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
                mediaPlayer.release();
                mediaPlayer = null;
                isPrepared = false;
                Toast.makeText(this, "⛔ پخش متوقف شد", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
