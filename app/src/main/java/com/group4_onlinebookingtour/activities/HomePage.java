package com.group4_onlinebookingtour.activities;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.group4_onlinebookingtour.fragments.BookingFragment;
import com.group4_onlinebookingtour.fragments.FavouriteFragment;
import com.group4_onlinebookingtour.fragments.HomeFragment;
import com.group4_onlinebookingtour.fragments.ProfileFragment;
import com.group4_onlinebookingtour.R;
import com.group4_onlinebookingtour.fragments.TourFragment;
import com.group4_onlinebookingtour.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomePage extends AppCompatActivity {
    private SessionManager sessionManager;
    private TextView textViewUserName;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Kích hoạt nút Back

        }
        sessionManager = new SessionManager(this);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }


        // Fragment Bottom Navigation
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HomeFragment())
                    .commit();
        }

        bottomNavigationView.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home1) {
                selectedFragment = new HomeFragment();
            } else if (itemId == R.id.nav_tour2) {
                selectedFragment = new TourFragment();
            } else if (itemId == R.id.nav_profile3) {
                selectedFragment = new ProfileFragment();
            } else if (itemId == R.id.nav_booking5) {
                if (sessionManager.isLoggedIn()) {
                    selectedFragment = new BookingFragment();
                } else {
                    Toast.makeText(HomePage.this, "Bạn cần đăng nhập để đặt tour!", Toast.LENGTH_SHORT).show();
                    return false; // Không cho chuyển trang
                }
            } else if (itemId == R.id.nav_favourite3) {
                selectedFragment = new FavouriteFragment();
            }

            if (selectedFragment != null) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }
            return true;
        });
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Quay lại màn hình trước đó
        return true;
    }


}