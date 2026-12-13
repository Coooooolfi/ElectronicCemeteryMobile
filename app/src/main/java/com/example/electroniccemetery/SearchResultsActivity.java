package com.example.electroniccemetery;
import com.example.electroniccemetery.models.Deceased;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.electroniccemetery.adapters.DeceasedAdapter;
import com.example.electroniccemetery.api.RetrofitClient;
import com.example.electroniccemetery.api.SupabaseApiService;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SearchResultsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DeceasedAdapter adapter;
    private List<Deceased> results = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_results);

        SearchHelper.setupSearchBar(this);

        String query = getIntent().getStringExtra("search_query");
        TextView title = findViewById(R.id.searchTitle);
        title.setText("Поиск: " + (query != null ? query : ""));

        recyclerView = findViewById(R.id.searchRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new DeceasedAdapter(results, deceased -> {
            Intent intent = new Intent(SearchResultsActivity.this, DeceasedDetailActivity.class);
            intent.putExtra("full_name", deceased.getFullName());
            intent.putExtra("years_of_life", deceased.getYearsOfLife());
            intent.putExtra("description", deceased.getDescription());
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        if (query != null && !query.isEmpty()) {
            performSearch(query);
        }

        findViewById(R.id.backButton).setOnClickListener(v -> finish());
    }

    private void performSearch(String query) {
        String filter = "(lastname.ilike.*" + query + "*,firstname.ilike.*" + query + "*,othestvo.ilike.*" + query + "*)";
        SupabaseApiService apiService = RetrofitClient.getApiService();

        apiService.searchDeceasedByFio(filter).enqueue(new Callback<List<Deceased>>() {
            @Override
            public void onResponse(Call<List<Deceased>> call, Response<List<Deceased>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    results.clear();
                    results.addAll(response.body());
                    adapter.notifyDataSetChanged();
                    if (results.isEmpty()) {
                        Toast.makeText(SearchResultsActivity.this, "Ничего не найдено", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(SearchResultsActivity.this, "Ошибка поиска", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Deceased>> call, Throwable t) {
                Log.e("SEARCH_DEBUG", "Error: " + t.getMessage());
                Toast.makeText(SearchResultsActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
