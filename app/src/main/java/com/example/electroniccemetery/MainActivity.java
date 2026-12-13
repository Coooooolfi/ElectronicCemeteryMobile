package com.example.electroniccemetery;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button visitorButton = findViewById(R.id.visitorButton);
        visitorButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CemeteriesActivity.class);
            startActivity(intent);
        });
    }
}