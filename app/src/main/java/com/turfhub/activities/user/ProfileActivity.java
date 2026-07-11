package com.turfhub.activities.user;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.turfhub.R;
import com.turfhub.activities.auth.LoginActivity;
import com.turfhub.repository.AuthRepository;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.DocumentSnapshot;
import com.turfhub.models.Booking;
import com.turfhub.repository.BookingRepository;
import java.util.HashSet;
import java.util.Set;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        setupMenuItem(findViewById(R.id.menuEditProfile), "Edit Profile", android.R.drawable.ic_menu_edit);
        setupMenuItem(findViewById(R.id.menuFavorites), "Favorites", android.R.drawable.ic_menu_myplaces);
        setupMenuItem(findViewById(R.id.menuPayment), "Payment Methods", android.R.drawable.ic_menu_sort_by_size);
        setupMenuItem(findViewById(R.id.menuNotifications), "Notifications", android.R.drawable.ic_popup_reminder);
        setupMenuItem(findViewById(R.id.menuHelp), "Help & Support", android.R.drawable.ic_menu_help);

        View btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Logging out...", Toast.LENGTH_SHORT).show();
            new AuthRepository().logout();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        AuthRepository authRepository = new AuthRepository();
        FirebaseUser user = authRepository.getCurrentUser();
        if (user != null) {
            TextView tvUserEmail = findViewById(R.id.tvUserEmail);
            if (tvUserEmail != null) {
                tvUserEmail.setText(user.getEmail());
            }

            FirebaseFirestore.getInstance()
                .collection("users")
                .document(user.getUid())
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        String fullName = documentSnapshot.getString("fullName");
                        if (fullName != null) {
                            TextView tvUserName = findViewById(R.id.tvUserName);
                            if (tvUserName != null) {
                                tvUserName.setText(fullName);
                            }
                        }
                    }
                });

            // Fetch Bookings Data
            BookingRepository bookingRepo = new BookingRepository();
            bookingRepo.getUserBookings(user.getUid()).addOnSuccessListener(queryDocumentSnapshots -> {
                int bookingCount = queryDocumentSnapshots.size();
                Set<String> uniqueTurfs = new HashSet<>();
                
                for (DocumentSnapshot doc : queryDocumentSnapshots.getDocuments()) {
                    Booking booking = doc.toObject(Booking.class);
                    if (booking != null && booking.getTurfId() != null) {
                        uniqueTurfs.add(booking.getTurfId());
                    }
                }
                
                TextView tvBookingsCount = findViewById(R.id.tvBookingsCount);
                TextView tvTurfsVisitedCount = findViewById(R.id.tvTurfsVisitedCount);
                
                if (tvBookingsCount != null) {
                    tvBookingsCount.setText(String.valueOf(bookingCount));
                }
                if (tvTurfsVisitedCount != null) {
                    tvTurfsVisitedCount.setText(String.valueOf(uniqueTurfs.size()));
                }
            });
        }

        BottomNavigationView bottomNav = findViewById(R.id.bottomNavigation);
        bottomNav.setSelectedItemId(R.id.nav_profile);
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
                return true;
            }
            return false;
        });
    }

    private void setupMenuItem(View view, String title, int iconRes) {
        TextView tvTitle = view.findViewById(R.id.tvMenuTitle);
        ImageView ivIcon = view.findViewById(R.id.ivMenuIcon);
        
        tvTitle.setText(title);
        ivIcon.setImageResource(iconRes);
        
        view.setOnClickListener(v -> {
            Toast.makeText(this, "Clicked: " + title, Toast.LENGTH_SHORT).show();
        });
    }
}
