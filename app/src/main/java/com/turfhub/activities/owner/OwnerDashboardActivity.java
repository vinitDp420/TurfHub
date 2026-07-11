package com.turfhub.activities.owner;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.turfhub.R;

public class OwnerDashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_owner_dashboard);

        com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton fabAddTurf = findViewById(R.id.fabAddTurf);
        fabAddTurf.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(OwnerDashboardActivity.this, AddTurfActivity.class);
            startActivity(intent);
        });
    }
}
