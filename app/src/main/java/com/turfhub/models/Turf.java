package com.turfhub.models;

import java.io.Serializable;
import java.util.List;

public class Turf implements Serializable {
    private String id;
    private String ownerId;
    private String name;
    private String description;
    private String location;
    private double latitude;
    private double longitude;
    private double pricePerHour;
    private List<String> sportsCategories;
    private List<String> imageUrls;
    private float rating;
    private boolean isAvailable;

    public Turf() {}

    public Turf(String id, String ownerId, String name, String description, String location, double latitude, double longitude, double pricePerHour, List<String> sportsCategories, List<String> imageUrls, float rating, boolean isAvailable) {
        this.id = id;
        this.ownerId = ownerId;
        this.name = name;
        this.description = description;
        this.location = location;
        this.latitude = latitude;
        this.longitude = longitude;
        this.pricePerHour = pricePerHour;
        this.sportsCategories = sportsCategories;
        this.imageUrls = imageUrls;
        this.rating = rating;
        this.isAvailable = isAvailable;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }

    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }

    public double getPricePerHour() { return pricePerHour; }
    public void setPricePerHour(double pricePerHour) { this.pricePerHour = pricePerHour; }

    public List<String> getSportsCategories() { return sportsCategories; }
    public void setSportsCategories(List<String> sportsCategories) { this.sportsCategories = sportsCategories; }

    public List<String> getImageUrls() { return imageUrls; }
    public void setImageUrls(List<String> imageUrls) { this.imageUrls = imageUrls; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
}
