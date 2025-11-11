package com.example.musicplayerlu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class PlayFromLinkActivity extends AppCompatActivity {

    EditText linkInput;
    Button saveBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_play_from_link);

        linkInput = findViewById(R.id.linkInput);
        saveBtn = findViewById(R.id.saveBtn);

        saveBtn.setOnClickListener(v -> {
            String link = linkInput.getText().toString().trim();
            if (!link.isEmpty()) {
                Intent intent = new Intent(PlayFromLinkActivity.this, ShowLinkActivity.class);
                intent.putExtra("music_link", link);
                startActivity(intent);
            }
        });
    }
}
