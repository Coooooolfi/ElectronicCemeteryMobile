package com.example.electroniccemetery;

import android.util.Log;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.example.electroniccemetery.api.SupabaseApiService;
import com.example.electroniccemetery.api.RetrofitClient;
import com.example.electroniccemetery.adapters.SectionAdapter;
import com.example.electroniccemetery.models.Section;

public class SectionsActivity extends AppCompatActivity implements SectionAdapter.OnSectionClickListener {

    private RecyclerView recyclerView;
    private SectionAdapter adapter;
    private List<Section> sectionList = new ArrayList<>();
    private int cemeteryId;
    private String cemeteryName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sections);
        SearchHelper.setupSearchBar(this);

        cemeteryId = getIntent().getIntExtra("cemetery_id", -1);
        cemeteryName = getIntent().getStringExtra("cemetery_name");

        Log.d("SECTIONS_ACTIVITY", "Received cemeteryId: " + cemeteryId + ", cemeteryName: " + cemeteryName);

        //Заголовок
        TextView titleTextView = findViewById(R.id.cemeteryTitle);
        titleTextView.setText(cemeteryName);

        recyclerView = findViewById(R.id.sectionsRecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        adapter = new SectionAdapter(sectionList, this);
        recyclerView.setAdapter(adapter);

        loadSections();

        findViewById(R.id.backButton).setOnClickListener(v -> finish());
    }

    private void loadSections() {
        Log.d("LOAD_SECTIONS", "Loading sections for cemeteryId: " + cemeteryId);

        SupabaseApiService apiService = RetrofitClient.getApiService();

        Call<List<Section>> call = apiService.getSectionsByCemetery("eq." + cemeteryId);

        call.enqueue(new Callback<List<Section>>() {
            @Override
            public void onResponse(Call<List<Section>> call, Response<List<Section>> response) {
                Log.d("SECTIONS_RESPONSE", "Code: " + response.code() + ", Success: " + response.isSuccessful());

                if (response.isSuccessful() && response.body() != null) {
                    Log.d("SECTIONS_DATA", "Loaded " + response.body().size() + " sections");
                    sectionList.clear();
                    sectionList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Log.e("SECTIONS_ERROR", "Error: " + response.message());
                    if (response.errorBody() != null) {
                        try {
                            Log.e("SECTIONS_ERROR", "Error body: " + response.errorBody().string());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    Toast.makeText(SectionsActivity.this, "Ошибка загрузки секций", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Section>> call, Throwable t) {
                Log.e("SECTIONS_NETWORK", "Error: " + t.getMessage());
                Toast.makeText(SectionsActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onSectionClick(Section section) {
        Intent intent = new Intent(this, PlotsActivity.class);
        intent.putExtra("section_id", section.getId());
        intent.putExtra("section_number", section.getNumber());
        intent.putExtra("cemetery_name", cemeteryName);
        startActivity(intent);
    }
}