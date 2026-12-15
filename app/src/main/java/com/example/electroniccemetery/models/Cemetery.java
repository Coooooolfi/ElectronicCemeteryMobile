package com.example.electroniccemetery.models;

import com.google.gson.annotations.SerializedName;

public class Cemetery {
    @SerializedName("id_cemetery")
    private int id;

    @SerializedName("name_cemetery")
    private String name;

    @SerializedName("address")
    private String address;

    public Cemetery(int id, String name, String address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getAddress() { return address; }
}