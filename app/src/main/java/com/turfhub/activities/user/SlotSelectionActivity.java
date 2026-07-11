package com.turfhub.activities.user;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.turfhub.R;
import com.turfhub.adapters.DateAdapter;
import com.turfhub.adapters.TimeSlotAdapter;
import com.turfhub.models.Slot;
import com.turfhub.models.Turf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;
import org.json.JSONObject;
import android.widget.Toast;

public class SlotSelectionActivity extends AppCompatActivity implements PaymentResultListener {
    
    private double currentTotal = 0.0;
    private Turf currentTurf = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_slot_selection);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        currentTurf = (Turf) getIntent().getSerializableExtra("TURF_EXTRA");
        if (currentTurf != null) {
            TextView tvTurfName = findViewById(R.id.tvTurfName);
            TextView tvTurfLocation = findViewById(R.id.tvTurfLocation);
            tvTurfName.setText(currentTurf.getName());
            tvTurfLocation.setText(currentTurf.getLocation());
        }

        // Setup Dates
        RecyclerView rvDates = findViewById(R.id.rvDates);
        rvDates.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        List<String> days = Arrays.asList("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN");
        List<String> dates = Arrays.asList("12", "13", "14", "15", "16", "17", "18");
        rvDates.setAdapter(new DateAdapter(days, dates));

        // Setup Slots
        RecyclerView rvTimeSlots = findViewById(R.id.rvTimeSlots);
        double turfPrice = currentTurf != null ? currentTurf.getPricePerHour() : 50.0;
        
        List<Slot> mockSlots = new ArrayList<>();
        mockSlots.add(new Slot("s1", "t1", "06:00 AM", "07:00 AM", false));
        mockSlots.add(new Slot("s2", "t1", "07:00 AM", "08:00 AM", true)); // Booked
        mockSlots.add(new Slot("s3", "t1", "08:00 AM", "09:00 AM", false));
        mockSlots.add(new Slot("s4", "t1", "09:00 AM", "10:00 AM", false));
        mockSlots.add(new Slot("s5", "t1", "10:00 AM", "11:00 AM", false));
        mockSlots.add(new Slot("s6", "t1", "11:00 AM", "12:00 PM", true)); // Booked

        TextView tvTotalPrice = findViewById(R.id.tvTotalPrice);

        TimeSlotAdapter slotAdapter = new TimeSlotAdapter(mockSlots, turfPrice, (count, total) -> {
            currentTotal = total;
            tvTotalPrice.setText("₹" + total);
        });
        rvTimeSlots.setAdapter(slotAdapter);

        Button btnProceed = findViewById(R.id.btnProceed);
        btnProceed.setOnClickListener(v -> {
            if (currentTotal > 0) {
                startPayment();
            } else {
                Toast.makeText(this, "Please select at least one slot", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startPayment() {
        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_placeholder_key"); // Replace with actual Razorpay Key
        checkout.setImage(R.mipmap.ic_launcher);

        try {
            JSONObject options = new JSONObject();
            options.put("name", "TurfHub");
            options.put("description", "Turf Booking Payment");
            options.put("theme.color", "#3399cc");
            options.put("currency", "INR");
            options.put("amount", String.valueOf((int)(currentTotal * 100))); // Amount in paise
            
            checkout.open(SlotSelectionActivity.this, options);
        } catch (Exception e) {
            Toast.makeText(this, "Error in payment: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onPaymentSuccess(String s) {
        Toast.makeText(this, "Payment Successful: " + s, Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(SlotSelectionActivity.this, BookingConfirmationActivity.class);
        if (currentTurf != null) {
            intent.putExtra("TURF_EXTRA", currentTurf);
        }
        intent.putExtra("TOTAL_PRICE", currentTotal);
        startActivity(intent);
    }

    @Override
    public void onPaymentError(int i, String s) {
        Toast.makeText(this, "Payment Failed: " + s, Toast.LENGTH_SHORT).show();
    }
}
