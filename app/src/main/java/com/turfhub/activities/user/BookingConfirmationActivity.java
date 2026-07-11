package com.turfhub.activities.user;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.turfhub.R;
import com.turfhub.models.Turf;

public class BookingConfirmationActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_confirmation);

        Turf turf = (Turf) getIntent().getSerializableExtra("TURF_EXTRA");
        double totalPrice = getIntent().getDoubleExtra("TOTAL_PRICE", 0.0);

        if (turf != null) {
            TextView tvTurfName = findViewById(R.id.tvTurfName);
            TextView tvLocation = findViewById(R.id.tvLocation);
            tvTurfName.setText(turf.getName());
            tvLocation.setText(turf.getLocation());
        }

        TextView tvTotal = findViewById(R.id.tvTotal);
        tvTotal.setText("₹" + totalPrice);

        Button btnDownload = findViewById(R.id.btnDownload);
        btnDownload.setOnClickListener(v -> {
            Toast.makeText(this, "Receipt downloading...", Toast.LENGTH_SHORT).show();
        });

        Button btnProceed = findViewById(R.id.btnHome);
        btnProceed.setOnClickListener(v -> {
            Intent intent = new Intent(BookingConfirmationActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
        
        saveBookingToFirestore(turf, totalPrice);
    }
    
    private void saveBookingToFirestore(Turf turf, double totalPrice) {
        com.google.firebase.auth.FirebaseAuth auth = com.google.firebase.auth.FirebaseAuth.getInstance();
        if (auth.getCurrentUser() != null && turf != null) {
            com.turfhub.repository.BookingRepository repo = new com.turfhub.repository.BookingRepository();
            com.turfhub.models.Booking booking = new com.turfhub.models.Booking();
            booking.setUserId(auth.getCurrentUser().getUid());
            booking.setTurfId(turf.getId());
            booking.setOwnerId(turf.getOwnerId());
            booking.setSlotId("mockSlotId"); // TODO: Pass real slot id
            booking.setBookingDate(System.currentTimeMillis());
            booking.setTotalAmount(totalPrice);
            booking.setStatus("CONFIRMED");
            
            repo.createBooking(booking).addOnCompleteListener(task -> {
                if(task.isSuccessful()) {
                    Toast.makeText(this, "Booking saved!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Failed to save booking.", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}
