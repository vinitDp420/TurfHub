package com.turfhub.activities.user;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.turfhub.R;
import com.turfhub.adapters.TurfAdapter;
import com.turfhub.models.Turf;
import java.util.ArrayList;
import java.util.List;

public class SearchResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_results);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rvSearchResults = findViewById(R.id.rvSearchResults);
        rvSearchResults.setLayoutManager(new LinearLayoutManager(this));

        String category = getIntent().getStringExtra("CATEGORY");
        if (category != null) {
            android.widget.EditText etSearch = findViewById(R.id.etSearch);
            if (etSearch != null) {
                etSearch.setText(category);
            }
        }

        TurfAdapter adapter = new TurfAdapter(new ArrayList<>(), turf -> {
            Intent intent = new Intent(SearchResultsActivity.this, TurfDetailsActivity.class);
            intent.putExtra("TURF_EXTRA", turf);
            startActivity(intent);
        });
        rvSearchResults.setAdapter(adapter);

        if (category != null && !category.isEmpty()) {
            new com.turfhub.repository.TurfRepository().getTurfsByCategory(category)
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    List<Turf> realTurfs = new ArrayList<>();
                    for (com.google.firebase.firestore.DocumentSnapshot doc : queryDocumentSnapshots.getDocuments()) {
                        Turf t = doc.toObject(Turf.class);
                        if (t != null) {
                            t.setId(doc.getId());
                            realTurfs.add(t);
                        }
                    }
                    if (realTurfs.isEmpty()) {
                        Toast.makeText(this, "No " + category + " turfs found.", Toast.LENGTH_SHORT).show();
                    }
                    adapter.updateData(realTurfs);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to load turfs.", Toast.LENGTH_SHORT).show();
                });
        }

        ExtendedFloatingActionButton fabMap = findViewById(R.id.fabMap);
        fabMap.setOnClickListener(v -> Toast.makeText(this, "Map View opening...", Toast.LENGTH_SHORT).show());

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_discover);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_discover) {
                Intent intent = new Intent(this, HomeActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
                return true;
            } else if (id == R.id.nav_bookings) {
                Intent intent = new Intent(this, MyBookingsActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
                return true;
            } else if (id == R.id.nav_profile) {
                Intent intent = new Intent(this, ProfileActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
                return true;
            }
            return false;
        });
    }
}
