package com.example.codefesttrain;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashboardActivity extends AppCompatActivity {

    TextView tvDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        SharedPreferences sp = getSharedPreferences("Prefs_Login", MODE_PRIVATE);

        String username = sp.getString("username_prefs", "users");
        tvDashboard = findViewById(R.id.dashboards);
        tvDashboard.setText("Welcome " + username);



    }
}