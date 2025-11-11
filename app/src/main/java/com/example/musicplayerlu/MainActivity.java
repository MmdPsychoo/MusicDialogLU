package com.example.musicplayerlu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button linkButton, localButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        linkButton = findViewById(R.id.linkButton);
        localButton = findViewById(R.id.localButton);

        linkButton.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, PlayFromLinkActivity.class));
        });

        localButton.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, PlayFromFileActivity.class));
        });
    }
}
