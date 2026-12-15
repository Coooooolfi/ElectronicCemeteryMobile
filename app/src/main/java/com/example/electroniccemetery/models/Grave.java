package com.example.electroniccemetery.models;

import com.google.gson.annotations.SerializedName;

public class Grave {
    @SerializedName("id_grave")
    private int id;

    @SerializedName("number_grave")
    private int number;

    @SerializedName("id_plot")
    private int plotId;

    public Grave(int id, int number, int plotId) {
        this.id = id;
        this.number = number;
        this.plotId = plotId;
    }

    public int getId() { return id; }
    public int getNumber() { return number; }
    public int getPlotId() { return plotId; }
}