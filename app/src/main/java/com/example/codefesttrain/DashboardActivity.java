package com.example.codefesttrain;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.codefesttrain.ui.fragments.HomeFragment;
import com.example.codefesttrain.ui.fragments.ProfileFragment;
import com.example.codefesttrain.ui.fragments.RecordsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        SharedPreferences sp = getSharedPreferences("UserSession", 0);
        if(sp.getBoolean("isLoggedIn", false)){
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new HomeFragment()).commit();
            finish();
        }
        BottomNavigationView navigationView = findViewById(R.id.bottomNavigationView);
        navigationView.setOnItemSelectedListener(item -> {
            int items = item.getItemId();
            if(items == R.id.nav_btn_home) {
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new HomeFragment()).commit();
                return true;
            }
            if(items == R.id.nav_btn_records) {
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new RecordsFragment()).commit();
                return true;
            }
            if(items == R.id.nav_btn_profile) {
                getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new ProfileFragment()).commit();
                return true;
            }
            return false;
        });

    }
}