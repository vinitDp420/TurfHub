package com.turfhub.models;

import java.io.Serializable;

public class Booking implements Serializable {
    private String id;
    private String userId;
    private String turfId;
    private String slotId;
    private long bookingDate;
    private double totalAmount;
    private String status; // e.g., "PENDING", "CONFIRMED", "CANCELLED", "COMPLETED"
    private String ownerId;

    public Booking() {}

    public Booking(String id, String userId, String turfId, String slotId, long bookingDate, double totalAmount, String status, String ownerId) {
        this.id = id;
        this.userId = userId;
        this.turfId = turfId;
        this.slotId = slotId;
        this.bookingDate = bookingDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.ownerId = ownerId;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTurfId() { return turfId; }
    public void setTurfId(String turfId) { this.turfId = turfId; }

    public String getSlotId() { return slotId; }
    public void setSlotId(String slotId) { this.slotId = slotId; }

    public long getBookingDate() { return bookingDate; }
    public void setBookingDate(long bookingDate) { this.bookingDate = bookingDate; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }
}
