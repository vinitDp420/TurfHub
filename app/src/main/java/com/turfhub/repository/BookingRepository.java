package com.turfhub.repository;

import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;
import com.turfhub.models.Booking;

public class BookingRepository {
    private final FirebaseFirestore db;
    private final CollectionReference bookingsRef;

    public BookingRepository() {
        db = FirebaseFirestore.getInstance();
        bookingsRef = db.collection("bookings");
    }

    public Task<DocumentReference> createBooking(Booking booking) {
        return bookingsRef.add(booking);
    }

    public Task<QuerySnapshot> getUserBookings(String userId) {
        return bookingsRef.whereEqualTo("userId", userId)
                .orderBy("bookingDate", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get();
    }

    public Task<QuerySnapshot> getOwnerBookings(String ownerId) {
        return bookingsRef.whereEqualTo("ownerId", ownerId)
                .orderBy("bookingDate", com.google.firebase.firestore.Query.Direction.DESCENDING)
                .get();
    }
}
