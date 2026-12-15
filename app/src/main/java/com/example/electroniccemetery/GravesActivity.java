package com.example.electroniccemetery;

import android.content.Intent;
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

import com.example.electroniccemetery.api.SupabaseApiService;
import com.example.electroniccemetery.api.RetrofitClient;
import com.example.electroniccemetery.adapters.GraveAdapter;
import com.example.electroniccemetery.models.Grave;

public class GravesActivity extends AppCompatActivity implements GraveAdapter.OnGraveClickListener {

    private RecyclerView recyclerView;
    private GraveAdapter adapter;
    private List<Grave> graveList = new ArrayList<>();
    private int plotId;
    private int plotNumber;
    private int sectionNumber;
    private String cemeteryName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_graves);
        SearchHelper.setupSearchBar(this);

        plotId = getIntent().getIntExtra("plot_id", -1);
        plotNumber = getIntent().getIntExtra("plot_number", -1);
        sectionNumber = getIntent().getIntExtra("section_number", -1);
        cemeteryName = getIntent().getStringExtra("cemetery_name");

        //Заголовок
        TextView titleTextView = findViewById(R.id.plotTitle);
        titleTextView.setText(cemeteryName + " - Сектор " + sectionNumber + " - Участок " + plotNumber);

        recyclerView = findViewById(R.id.gravesRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new GraveAdapter(graveList, this);
        recyclerView.setAdapter(adapter);

        loadGraves();

        findViewById(R.id.backButton).setOnClickListener(v -> finish());
    }

    private void loadGraves() {
        SupabaseApiService apiService = RetrofitClient.getApiService();
        Call<List<Grave>> call = apiService.getGravesByPlot("eq." + plotId);

        call.enqueue(new Callback<List<Grave>>() {
            @Override
            public void onResponse(Call<List<Grave>> call, Response<List<Grave>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    graveList.clear();
                    graveList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(GravesActivity.this, "Ошибка загрузки захоронений", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Grave>> call, Throwable t) {
                Toast.makeText(GravesActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onGraveClick(Grave grave) {
        Intent intent = new Intent(this, DeceasedActivity.class);
        intent.putExtra("grave_id", grave.getId());
        intent.putExtra("grave_number", grave.getNumber());
        intent.putExtra("plot_number", plotNumber);
        intent.putExtra("section_number", sectionNumber);
        intent.putExtra("cemetery_name", cemeteryName);
        startActivity(intent);
    }
}