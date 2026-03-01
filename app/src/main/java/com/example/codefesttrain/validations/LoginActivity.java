package com.example.codefesttrain.validations;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.codefesttrain.DashboardActivity;
import com.example.codefesttrain.R;


public class LoginActivity extends AppCompatActivity {
    SharedPreferences sp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        EditText username = findViewById(R.id.etUsername);
        EditText password = findViewById(R.id.etPassword);
        Button login = findViewById(R.id.btnLogin);

        sp = getSharedPreferences("UserSession", 0);
        if(sp.getBoolean("isLoggedIn", false)){
            startActivity(new Intent(LoginActivity.this, DashboardActivity.class));
            finish();
        }
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String usernameText = username.getText().toString();
                String passwordText = password.getText().toString();

                if(usernameText.equals("admin") && passwordText.equals("admin")){
                    sp = getSharedPreferences("UserSession", 0);
                    SharedPreferences.Editor editor = sp.edit();
                    editor.putBoolean("isLoggedIn", true);
                    editor.putString("username", usernameText);
                    editor.putString("password", passwordText);
                    editor.apply();

                    startActivity(new Intent(LoginActivity.this, DashboardActivity.class));
                    finish();
                    Toast.makeText(LoginActivity.this, "Login Succesfully!", Toast.LENGTH_SHORT).show();
                }else if(usernameText.isEmpty() && passwordText.isEmpty()){
                    Toast.makeText(LoginActivity.this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}