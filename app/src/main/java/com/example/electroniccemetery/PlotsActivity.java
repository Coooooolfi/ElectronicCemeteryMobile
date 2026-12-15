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
import com.example.electroniccemetery.adapters.PlotAdapter;
import com.example.electroniccemetery.models.Plot;

public class PlotsActivity extends AppCompatActivity implements PlotAdapter.OnPlotClickListener {

    private RecyclerView recyclerView;
    private PlotAdapter adapter;
    private List<Plot> plotList = new ArrayList<>();
    private int sectionId;
    private int sectionNumber;
    private String cemeteryName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plots);
        SearchHelper.setupSearchBar(this);

        sectionId = getIntent().getIntExtra("section_id", -1);
        sectionNumber = getIntent().getIntExtra("section_number", -1);
        cemeteryName = getIntent().getStringExtra("cemetery_name");

        //Заголовок
        TextView titleTextView = findViewById(R.id.sectionTitle);
        titleTextView.setText(cemeteryName + " - Сектор " + sectionNumber);

        recyclerView = findViewById(R.id.plotsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new PlotAdapter(plotList, this);
        recyclerView.setAdapter(adapter);

        loadPlots();

        findViewById(R.id.backButton).setOnClickListener(v -> finish());
    }

    private void loadPlots() {
        SupabaseApiService apiService = RetrofitClient.getApiService();

        Call<List<Plot>> call = apiService.getPlotsBySection("eq." + sectionId);

        call.enqueue(new Callback<List<Plot>>() {
            @Override
            public void onResponse(Call<List<Plot>> call, Response<List<Plot>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    plotList.clear();
                    plotList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    Toast.makeText(PlotsActivity.this, "Ошибка загрузки участков", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Plot>> call, Throwable t) {
                Toast.makeText(PlotsActivity.this, "Ошибка сети", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onPlotClick(Plot plot) {
        Intent intent = new Intent(this, GravesActivity.class);
        intent.putExtra("plot_id", plot.getId());
        intent.putExtra("plot_number", plot.getNumber());
        intent.putExtra("section_number", sectionNumber);
        intent.putExtra("cemetery_name", cemeteryName);
        startActivity(intent);
    }
}