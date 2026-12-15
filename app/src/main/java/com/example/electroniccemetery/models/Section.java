package com.example.electroniccemetery.models;

import com.google.gson.annotations.SerializedName;

public class Section {
    @SerializedName("id_section")
    private int id;

    @SerializedName("number_section")
    private int number;

    @SerializedName("id_cemetery")
    private int cemeteryId;

    public Section(int id, int number, int cemeteryId) {
        this.id = id;
        this.number = number;
        this.cemeteryId = cemeteryId;
    }

    public int getId() { return id; }
    public int getNumber() { return number; }
    public int getCemeteryId() { return cemeteryId; }
}
