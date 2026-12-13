package com.example.electroniccemetery;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import java.util.ArrayList;
import java.util.List;
import android.content.Intent;

import com.example.electroniccemetery.api.SupabaseApiService;
import com.example.electroniccemetery.api.RetrofitClient;
import com.example.electroniccemetery.adapters.DeceasedAdapter;
import com.example.electroniccemetery.models.Deceased;

public class DeceasedActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DeceasedAdapter adapter;
    private List<Deceased> deceasedList = new ArrayList<>();
    private int graveId;
    private int graveNumber;
    private int plotNumber;
    private int sectionNumber;
    private String cemeteryName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deceased);
        SearchHelper.setupSearchBar(this);

        graveId = getIntent().getIntExtra("grave_id", -1);
        graveNumber = getIntent().getIntExtra("grave_number", -1);
        plotNumber = getIntent().getIntExtra("plot_number", -1);
        sectionNumber = getIntent().getIntExtra("section_number", -1);
        cemeteryName = getIntent().getStringExtra("cemetery_name");

        //Заголовок
        TextView titleTextView = findViewById(R.id.graveTitle);
        titleTextView.setText(cemeteryName + " - Сектор " + sectionNumber +
                " - Участок " + plotNumber + " - Захоронение " + graveNumber);

        recyclerView = findViewById(R.id.deceasedRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new DeceasedAdapter(deceasedList, new DeceasedAdapter.OnDeceasedClickListener() {
            @Override
            public void onDeceasedClick(Deceased deceased) {
                Intent intent = new Intent(DeceasedActivity.this, DeceasedDetailActivity.class);
                intent.putExtra("full_name", deceased.getFullName());
                intent.putExtra("years_of_life", deceased.getYearsOfLife());
                intent.putExtra("description", deceased.getDescription());
                startActivity(intent);
            }

        });
        recyclerView.setAdapter(adapter);

        loadDeceased();

        findViewById(R.id.backButton).setOnClickListener(v -> finish());
    }

    private void loadDeceased() {
        SupabaseApiService apiService = RetrofitClient.getApiService();
        Call<List<Deceased>> call = apiService.getDeceasedByGrave("eq." + graveId);

        call.enqueue(new Callback<List<Deceased>>() {
            @Override
            public void onResponse(Call<List<Deceased>> call, Response<List<Deceased>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    deceasedList.clear();
                    deceasedList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(DeceasedActivity.this, "Ошибка загрузки информации", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Deceased>> call, Throwable t) {
                Toast.makeText(DeceasedActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
            }
        });
    }
}