package com.group4_onlinebookingtour.Model;

public class CityModel {
    private int id;
    private String name;

    public CityModel(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
}