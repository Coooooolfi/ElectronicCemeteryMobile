package com.example.electroniccemetery.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;
import java.util.List;

import com.example.electroniccemetery.models.Cemetery;
import com.example.electroniccemetery.models.Section;
import com.example.electroniccemetery.models.Plot;
import com.example.electroniccemetery.models.Grave;
import com.example.electroniccemetery.models.Deceased;

public interface SupabaseApiService {

    //Кладбища
    @GET("cemeteries")
    Call<List<Cemetery>> getCemeteries();

    //Секции кладбища
    @GET("cemeteries_sections")
    Call<List<Section>> getSectionsByCemetery(@Query("id_cemetery") String condition);

    //Участки секций
    @GET("plots")
    Call<List<Plot>> getPlotsBySection(@Query("id_section") String sectionId);

    //Захоронения
    @GET("graves")
    Call<List<Grave>> getGravesByPlot(@Query("id_plot") String filter);

    //Умершие
    @GET("deceased")
    Call<List<Deceased>> getDeceasedByGrave(@Query("id_grave") String filter);

    // Поиск умерших по ФИО
    @GET("deceased")
    Call<List<Deceased>> searchDeceasedByFio(@Query("or") String orFilter);
}