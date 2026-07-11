package com.turfhub.models;

import java.io.Serializable;

public class Slot implements Serializable {
    private String id;
    private String turfId;
    private String startTime; // Format: "HH:mm"
    private String endTime;   // Format: "HH:mm"
    private boolean isBooked;

    public Slot() {}

    public Slot(String id, String turfId, String startTime, String endTime, boolean isBooked) {
        this.id = id;
        this.turfId = turfId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.isBooked = isBooked;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTurfId() { return turfId; }
    public void setTurfId(String turfId) { this.turfId = turfId; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public boolean isBooked() { return isBooked; }
    public void setBooked(boolean booked) { isBooked = booked; }
}
