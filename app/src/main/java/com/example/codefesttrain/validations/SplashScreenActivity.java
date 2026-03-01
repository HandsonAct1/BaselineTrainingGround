package com.example.codefesttrain.validations;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.codefesttrain.R;

public class SplashScreenActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);
       new Handler().postDelayed(new Runnable() {
           @Override
           public void run() {
               startActivity(new Intent(SplashScreenActivity.this, LoginActivity.class));
            finish();
               Toast.makeText(SplashScreenActivity.this, "Welcome, please login to continue!", Toast.LENGTH_SHORT).show();
           }
       },3000);
    }

}


