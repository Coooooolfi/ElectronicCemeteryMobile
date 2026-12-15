package com.example.electroniccemetery.models;

import com.google.gson.annotations.SerializedName;

public class Deceased {
    @SerializedName("id_deceased")
    private int id;

    @SerializedName("id_grave")
    private int graveId;

    @SerializedName("lastname")
    private String lastName;

    @SerializedName("firstname")
    private String firstName;

    @SerializedName("othestvo")
    private String othestvo;

    @SerializedName("birth_date")
    private String birthDate;

    @SerializedName("death_date")
    private String deathDate;

    @SerializedName("description")
    private String description;

    public Deceased(int id, int graveId, String lastName, String firstName,
                    String othestvo, String birthDate, String deathDate, String description) {
        this.id = id;
        this.graveId = graveId;
        this.lastName = lastName;
        this.firstName = firstName;
        this.othestvo = othestvo;
        this.birthDate = birthDate;
        this.deathDate = deathDate;
        this.description = description;
    }

    public int getId() { return id; }
    public int getGraveId() { return graveId; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getOthestvo() { return othestvo; }
    public String getFullName() {
        if (othestvo == null || othestvo.isEmpty()) {
            return (lastName + " " + firstName).trim();
        }
        return (lastName + " " + firstName + " " + othestvo).trim();
    }

    public String getBirthDate() { return birthDate; }
    public String getDeathDate() { return deathDate; }
    public String getDescription() { return description; }
    public String getYearsOfLife() {
        if (birthDate != null && deathDate != null) {
            return birthDate.substring(0, 4) + " - " + deathDate.substring(0, 4);
        }
        return "";
    }
}