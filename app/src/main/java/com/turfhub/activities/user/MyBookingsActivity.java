package com.turfhub.activities.user;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import com.turfhub.R;
import com.turfhub.adapters.BookingAdapter;
import com.turfhub.models.Booking;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MyBookingsActivity extends AppCompatActivity {

    private RecyclerView rvBookings;
    private LinearLayout emptyState;
    private BookingAdapter adapter;
    private List<Booking> allBookings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        rvBookings = findViewById(R.id.rvBookings);
        emptyState = findViewById(R.id.emptyState);

        rvBookings.setLayoutManager(new LinearLayoutManager(this));
        
        adapter = new BookingAdapter(new ArrayList<>());
        rvBookings.setAdapter(adapter);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        tabLayout.addTab(tabLayout.newTab().setText("Upcoming"));
        tabLayout.addTab(tabLayout.newTab().setText("Completed"));
        tabLayout.addTab(tabLayout.newTab().setText("Cancelled"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                filterBookings(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Initialize first tab will happen in loadRealBookings callback
        loadRealBookings(tabLayout);

        // Setup bottom nav
        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_bookings);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_discover) {
                finish(); // Go back to home
                return true;
            } else if (id == R.id.nav_bookings) {
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(MyBookingsActivity.this, ProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void loadMockBookings() {
        allBookings = new ArrayList<>();
        allBookings.add(new Booking("b1", "u1", "t1", "s1", System.currentTimeMillis(), 50.0, "CONFIRMED", "owner1"));
        allBookings.add(new Booking("b2", "u1", "t2", "s2", System.currentTimeMillis(), 60.0, "CONFIRMED", "owner2"));
        allBookings.add(new Booking("b3", "u1", "t1", "s3", System.currentTimeMillis() - 86400000, 50.0, "COMPLETED", "owner1"));
        allBookings.add(new Booking("b4", "u1", "t2", "s4", System.currentTimeMillis() - 172800000, 60.0, "CANCELLED", "owner2"));
    }

    private void loadRealBookings(TabLayout tabLayout) {
        com.google.firebase.auth.FirebaseAuth auth = com.google.firebase.auth.FirebaseAuth.getInstance();
        if (auth.getCurrentUser() != null) {
            com.turfhub.repository.BookingRepository repo = new com.turfhub.repository.BookingRepository();
            repo.getUserBookings(auth.getCurrentUser().getUid()).addOnCompleteListener(task -> {
                if (task.isSuccessful() && task.getResult() != null && !task.getResult().isEmpty()) {
                    allBookings = new ArrayList<>();
                    for (com.google.firebase.firestore.DocumentSnapshot doc : task.getResult()) {
                        Booking b = doc.toObject(Booking.class);
                        if (b != null) {
                            b.setId(doc.getId());
                            allBookings.add(b);
                        }
                    }
                } else {
                    loadMockBookings(); // Fallback if no bookings found or failed
                }
                filterBookings(tabLayout.getSelectedTabPosition());
            });
        } else {
            loadMockBookings();
            filterBookings(tabLayout.getSelectedTabPosition());
        }
    }

    private void filterBookings(int tabPosition) {
        String targetStatus = "";
        if (tabPosition == 0) targetStatus = "CONFIRMED";
        else if (tabPosition == 1) targetStatus = "COMPLETED";
        else if (tabPosition == 2) targetStatus = "CANCELLED";

        String finalTargetStatus = targetStatus;
        List<Booking> filtered = allBookings.stream()
                .filter(b -> b.getStatus().equals(finalTargetStatus))
                .collect(Collectors.toList());

        adapter.setBookings(filtered);

        if (filtered.isEmpty()) {
            rvBookings.setVisibility(View.GONE);
            emptyState.setVisibility(View.VISIBLE);
        } else {
            rvBookings.setVisibility(View.VISIBLE);
            emptyState.setVisibility(View.GONE);
        }
    }
}
