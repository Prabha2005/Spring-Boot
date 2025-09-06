package com.county.CountryData.model;

import jakarta.validation.constraints.*;

public class Department {
    @NotNull
    private int id;

    @NotNull
    @NotBlank
    @Size(min = 1, max = 30)
    private String name;
    
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }



}
