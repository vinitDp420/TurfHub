package com.turfhub.activities.user;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;
import com.turfhub.R;
import com.turfhub.models.Turf;

public class TurfDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_turf_details);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        Turf turf = (Turf) getIntent().getSerializableExtra("TURF_EXTRA");

        if (turf != null) {
            TextView tvTurfName = findViewById(R.id.tvTurfName);
            TextView tvLocation = findViewById(R.id.tvLocation);
            TextView tvRating = findViewById(R.id.tvRating);
            TextView tvDescription = findViewById(R.id.tvDescription);
            TextView tvPrice = findViewById(R.id.tvPrice);

            tvTurfName.setText(turf.getName());
            tvLocation.setText(turf.getLocation());
            tvRating.setText("⭐ " + turf.getRating() + " (120 reviews)");
            tvDescription.setText(turf.getDescription());
            tvPrice.setText("₹" + turf.getPricePerHour() + "/hr");
        }

        Button btnSelectSlots = findViewById(R.id.btnSelectSlots);
        btnSelectSlots.setOnClickListener(v -> {
            Intent intent = new Intent(TurfDetailsActivity.this, SlotSelectionActivity.class);
            intent.putExtra("TURF_EXTRA", turf);
            startActivity(intent);
        });
    }
}
