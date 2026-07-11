package com.turfhub.models;

import java.io.Serializable;

public class Favorite implements Serializable {
    private String id;
    private String userId;
    private String turfId;
    private long addedAt;

    public Favorite() {}

    public Favorite(String id, String userId, String turfId, long addedAt) {
        this.id = id;
        this.userId = userId;
        this.turfId = turfId;
        this.addedAt = addedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTurfId() { return turfId; }
    public void setTurfId(String turfId) { this.turfId = turfId; }

    public long getAddedAt() { return addedAt; }
    public void setAddedAt(long addedAt) { this.addedAt = addedAt; }
}
