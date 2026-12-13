package com.example.electroniccemetery;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DeceasedDetailActivity extends AppCompatActivity {

    private TextView fullNameTextView;
    private TextView yearsOfLifeTextView;
    private TextView descriptionTextView;
    private Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deceased_detail);

        initViews();

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String fullName = extras.getString("full_name", "");
            String yearsOfLife = extras.getString("years_of_life", "");
            String description = extras.getString("description", "");

            displayDeceasedInfo(fullName, yearsOfLife, description);
        }

        backButton.setOnClickListener(v -> finish());
    }

    private void initViews() {
        fullNameTextView = findViewById(R.id.fullNameTextView);
        yearsOfLifeTextView = findViewById(R.id.yearsOfLifeTextView);
        descriptionTextView = findViewById(R.id.descriptionTextView);
        backButton = findViewById(R.id.backButton);
    }

    private void displayDeceasedInfo(String fullName, String yearsOfLife, String description) {
        fullNameTextView.setText(fullName);
        yearsOfLifeTextView.setText(yearsOfLife);

        if (description == null || description.isEmpty()) {
            descriptionTextView.setText("Информация отсутствует");
        } else {
            descriptionTextView.setText(description);
        }
    }
}