package com.example.electroniccemetery.models;

import com.google.gson.annotations.SerializedName;

public class Plot {
    @SerializedName("id_plot")
    private int id;

    @SerializedName("number_plot")
    private int number;

    @SerializedName("id_section")
    private int sectionId;

    public Plot(int id, int number, int sectionId) {
        this.id = id;
        this.number = number;
        this.sectionId = sectionId;
    }

    public int getId() { return id; }
    public int getNumber() { return number; }
    public int getSectionId() { return sectionId; }
}