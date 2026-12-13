package com.example.electroniccemetery;

import android.app.Activity;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SearchHelper {
    public static void setupSearchBar(Activity activity) {
        EditText searchEditText = activity.findViewById(R.id.searchEditText);
        Button searchButton = activity.findViewById(R.id.searchButton);

        if (searchEditText != null && searchButton != null) {
            searchButton.setOnClickListener(v -> {
                String query = searchEditText.getText().toString().trim();
                if (query.isEmpty()) {
                    Toast.makeText(activity, "Введите ФИО для поиска", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent(activity, SearchResultsActivity.class);
                intent.putExtra("search_query", query);
                activity.startActivity(intent);
            });
        }
    }
}
