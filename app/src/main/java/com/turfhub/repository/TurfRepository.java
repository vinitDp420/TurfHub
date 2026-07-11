package com.turfhub.repository;

import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

public class TurfRepository {
    private final FirebaseFirestore firestore;

    public TurfRepository() {
        firestore = FirebaseFirestore.getInstance();
    }

    public Task<QuerySnapshot> getAvailableTurfs() {
        return firestore.collection("turfs")
                .whereEqualTo("available", true)
                .get();
    }

    public Task<com.google.firebase.firestore.DocumentReference> createTurf(com.turfhub.models.Turf turf) {
        return firestore.collection("turfs").add(turf);
    }

    public Task<QuerySnapshot> getTurfsByCategory(String category) {
        return firestore.collection("turfs")
                .whereEqualTo("available", true)
                .whereArrayContains("sportsCategories", category)
                .get();
    }
}
