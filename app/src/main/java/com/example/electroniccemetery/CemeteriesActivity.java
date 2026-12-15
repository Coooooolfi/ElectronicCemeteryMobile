package com.example.electroniccemetery;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;
import android.util.Log;
import java.io.IOException;

import com.example.electroniccemetery.api.SupabaseApiService;
import com.example.electroniccemetery.api.RetrofitClient;
import com.example.electroniccemetery.adapters.CemeteryAdapter;
import com.example.electroniccemetery.models.Cemetery;

public class CemeteriesActivity extends AppCompatActivity implements CemeteryAdapter.OnCemeteryClickListener {

    private RecyclerView recyclerView;
    private CemeteryAdapter adapter;
    private List<Cemetery> cemeteryList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cemeteries);
        SearchHelper.setupSearchBar(this);

        recyclerView = findViewById(R.id.cemeteriesRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CemeteryAdapter(cemeteryList, this);
        recyclerView.setAdapter(adapter);

        loadCemeteries();

        findViewById(R.id.backButton).setOnClickListener(v -> finish());
    }

    private void loadCemeteries() {
        SupabaseApiService apiService = RetrofitClient.getApiService();
        Call<List<Cemetery>> call = apiService.getCemeteries();

        call.enqueue(new Callback<List<Cemetery>>() {
            @Override
            public void onResponse(Call<List<Cemetery>> call, Response<List<Cemetery>> response) {
                Log.d("SUPABASE_DEBUG", "Response code: " + response.code());
                Log.d("SUPABASE_DEBUG", "Response message: " + response.message());

                if (response.isSuccessful() && response.body() != null) {
                    Log.d("SUPABASE_DEBUG", "Data loaded: " + response.body().size() + " cemeteries");
                    for (Cemetery cemetery : response.body()) {
                        Log.d("SUPABASE_DEBUG", "Cemetery: " + cemetery.getName() + " - " + cemetery.getAddress());
                    }

                    cemeteryList.clear();
                    cemeteryList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Log.e("SUPABASE_DEBUG", "Error: " + response.code() + " - " + response.message());
                    if (response.errorBody() != null) {
                        try {
                            Log.e("SUPABASE_DEBUG", "Error body: " + response.errorBody().string());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    Toast.makeText(CemeteriesActivity.this, "Ошибка загрузки данных", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Cemetery>> call, Throwable t) {
                Log.e("SUPABASE_DEBUG", "Network error: " + t.getMessage());
                t.printStackTrace();
                Toast.makeText(CemeteriesActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onCemeteryClick(Cemetery cemetery) {
        Log.d("CEMETERY_CLICK", "Clicked cemetery ID: " + cemetery.getId() + ", Name: " + cemetery.getName());

        Intent intent = new Intent(this, SectionsActivity.class);
        intent.putExtra("cemetery_id", cemetery.getId());
        intent.putExtra("cemetery_name", cemetery.getName());
        startActivity(intent);
    }
}