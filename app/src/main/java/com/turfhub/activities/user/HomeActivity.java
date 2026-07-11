package com.turfhub.activities.user;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.turfhub.R;
import com.turfhub.adapters.TurfAdapter;
import com.turfhub.models.Turf;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        EditText etSearch = findViewById(R.id.etSearch);
        etSearch.setFocusable(false);
        etSearch.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, SearchResultsActivity.class));
        });

        findViewById(R.id.llFootball).setOnClickListener(v -> openCategorySearch("Football"));
        findViewById(R.id.llCricket).setOnClickListener(v -> openCategorySearch("Cricket"));
        findViewById(R.id.llBadminton).setOnClickListener(v -> openCategorySearch("Badminton"));

        RecyclerView rvPopularTurfs = findViewById(R.id.rvPopularTurfs);
        rvPopularTurfs.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        
        RecyclerView rvTurfs = findViewById(R.id.rvTurfs);
        rvTurfs.setLayoutManager(new LinearLayoutManager(this));

        com.turfhub.repository.TurfRepository turfRepository = new com.turfhub.repository.TurfRepository();
        
        List<Turf> mockTurfs = new ArrayList<>();
        mockTurfs.add(new Turf("1", "owner1", "Elite Arena", "Best turf in town.", "Downtown, NY", 40.71, -74.00, 45.0, null, null, 4.9f, true));
        mockTurfs.add(new Turf("2", "owner2", "Kickoff Pitch", "Premium synthetic grass.", "Uptown, NY", 40.81, -73.96, 65.0, null, null, 4.7f, true));
        mockTurfs.add(new Turf("3", "owner1", "Goal Post Arena", "Open 24/7.", "Brooklyn, NY", 40.67, -73.94, 40.0, null, null, 4.5f, true));

        TurfAdapter popularAdapter = new TurfAdapter(new ArrayList<>(), turf -> {
            Intent intent = new Intent(HomeActivity.this, TurfDetailsActivity.class);
            intent.putExtra("TURF_EXTRA", turf);
            startActivity(intent);
        });
        rvPopularTurfs.setAdapter(popularAdapter);
        
        com.turfhub.adapters.NearbyTurfAdapter nearbyAdapter = new com.turfhub.adapters.NearbyTurfAdapter(new ArrayList<>(), turf -> {
            Intent intent = new Intent(HomeActivity.this, TurfDetailsActivity.class);
            intent.putExtra("TURF_EXTRA", turf);
            startActivity(intent);
        });
        rvTurfs.setAdapter(nearbyAdapter);
        
        turfRepository.getAvailableTurfs().addOnCompleteListener(task -> {
            if (task.isSuccessful() && task.getResult() != null && !task.getResult().isEmpty()) {
                List<Turf> realTurfs = new ArrayList<>();
                for (com.google.firebase.firestore.DocumentSnapshot doc : task.getResult()) {
                    Turf t = doc.toObject(Turf.class);
                    if (t != null) {
                        t.setId(doc.getId());
                        realTurfs.add(t);
                    }
                }
                popularAdapter.updateData(realTurfs);
                nearbyAdapter.updateData(realTurfs);
            } else {
                // Fallback to mock data if Firestore is empty or fails
                popularAdapter.updateData(mockTurfs);
                nearbyAdapter.updateData(mockTurfs);
                Toast.makeText(HomeActivity.this, "Loaded mock turfs. Add real turfs to Firestore!", Toast.LENGTH_SHORT).show();
            }
        });

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_discover);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_discover) {
                return true;
            } else if (id == R.id.nav_bookings) {
                startActivity(new Intent(HomeActivity.this, MyBookingsActivity.class));
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(HomeActivity.this, ProfileActivity.class));
                return true;
            }
            return id == R.id.nav_home;
        });
    }

    private void openCategorySearch(String category) {
        Intent intent = new Intent(HomeActivity.this, SearchResultsActivity.class);
        intent.putExtra("CATEGORY", category);
        startActivity(intent);
    }
}
