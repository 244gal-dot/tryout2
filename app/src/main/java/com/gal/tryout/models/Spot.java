package com.gal.tryout.models;

public class Spot {
    private String id;
    private String name;
    private String city;
    private int windSpeed; // knots
    private int windGusts; // knots
    private String windDirection; // e.g., "צפון-מערב (NW)"
    private int windDegree; // 0-360
    private String conditionStatus; // e.g., "מעולה לגלישה 🏄‍♂️", "בינוני", "חזק מאוד"
    private double latitude;
    private double longitude;

    public Spot(String id, String name, String city, int windSpeed, int windGusts, String windDirection, int windDegree, String conditionStatus, double latitude, double longitude) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.windSpeed = windSpeed;
        this.windGusts = windGusts;
        this.windDirection = windDirection;
        this.windDegree = windDegree;
        this.conditionStatus = conditionStatus;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public int getWindSpeed() { return windSpeed; }
    public void setWindSpeed(int windSpeed) { this.windSpeed = windSpeed; }

    public int getWindGusts() { return windGusts; }
    public void setWindGusts(int windGusts) { this.windGusts = windGusts; }

    public String getWindDirection() { return windDirection; }
    public void setWindDirection(String windDirection) { this.windDirection = windDirection; }

    public int getWindDegree() { return windDegree; }
    public void setWindDegree(int windDegree) { this.windDegree = windDegree; }

    public String getConditionStatus() { return conditionStatus; }
    public void setConditionStatus(String conditionStatus) { this.conditionStatus = conditionStatus; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
}
