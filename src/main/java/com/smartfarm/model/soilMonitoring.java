package com.smartfarm.model;

public class soilMonitoring {
    private int id;
    private String soilType;
    private double moistureLevel;
    private double pHLevel;
    private String location;

    public soilMonitoring(int id, String soilType, double moistureLevel, double pHLevel, String location) {
        this.id = id;
        this.soilType = soilType;
        this.moistureLevel = moistureLevel;
        this.pHLevel = pHLevel;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSoilType() {
        return soilType;
    }

    public void setSoilType(String soilType) {
        this.soilType = soilType;
    }

    public double getMoistureLevel() {
        return moistureLevel;
    }

    public void setMoistureLevel(double moistureLevel) {
        this.moistureLevel = moistureLevel;
    }

    public double getPHLevel() {
        return pHLevel;
    }

    public void setPHLevel(double pHLevel) {
        this.pHLevel = pHLevel;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
