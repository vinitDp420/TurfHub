package com.turfhub.activities.owner;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.turfhub.R;
import com.turfhub.models.Turf;
import com.turfhub.repository.TurfRepository;
import java.util.ArrayList;
import java.util.List;

public class AddTurfActivity extends AppCompatActivity {

    private EditText etTurfName, etTurfLocation, etPricePerHour, etTurfDescription;
    private CheckBox cbFootball, cbCricket, cbBadminton;
    private Button btnAddTurf;
    private TurfRepository turfRepository;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_turf);

        turfRepository = new TurfRepository();
        mAuth = FirebaseAuth.getInstance();

        etTurfName = findViewById(R.id.etTurfName);
        etTurfLocation = findViewById(R.id.etTurfLocation);
        etPricePerHour = findViewById(R.id.etPricePerHour);
        etTurfDescription = findViewById(R.id.etTurfDescription);
        cbFootball = findViewById(R.id.cbFootball);
        cbCricket = findViewById(R.id.cbCricket);
        cbBadminton = findViewById(R.id.cbBadminton);
        btnAddTurf = findViewById(R.id.btnAddTurf);

        btnAddTurf.setOnClickListener(v -> addTurf());
    }

    private void addTurf() {
        String name = etTurfName.getText().toString().trim();
        String location = etTurfLocation.getText().toString().trim();
        String priceStr = etPricePerHour.getText().toString().trim();
        String description = etTurfDescription.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(location) || TextUtils.isEmpty(priceStr)) {
            Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price = Double.parseDouble(priceStr);
        String ownerId = mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : "mockOwnerId";

        Turf turf = new Turf();
        turf.setName(name);
        turf.setLocation(location);
        turf.setPricePerHour(price);
        turf.setDescription(description);
        turf.setOwnerId(ownerId);
        turf.setAvailable(true);
        List<String> categories = new ArrayList<>();
        if (cbFootball.isChecked()) categories.add("Football");
        if (cbCricket.isChecked()) categories.add("Cricket");
        if (cbBadminton.isChecked()) categories.add("Badminton");
        turf.setSportsCategories(categories);
        turf.setRating(5.0f); // Default rating
        // Set coordinates to 0.0 for now, could be fetched via Geocoding
        turf.setLatitude(0.0);
        turf.setLongitude(0.0);

        turfRepository.createTurf(turf).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(this, "Turf listed successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to add turf.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
