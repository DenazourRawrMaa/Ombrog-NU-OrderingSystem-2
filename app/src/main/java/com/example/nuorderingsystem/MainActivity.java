package com.example.nuorderingsystem;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText edtUsername = findViewById(R.id.edtUsername);
        EditText edtPassword = findViewById(R.id.edtPassword);
        Button btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> {

            String username = edtUsername.getText().toString().trim();
            String password = edtPassword.getText().toString();

            if (username.isEmpty() && password.isEmpty()) {

                Toast.makeText(MainActivity.this,
                        "Please enter your username and password!",
                        Toast.LENGTH_SHORT).show();

            } else if (username.isEmpty()) {

                Toast.makeText(MainActivity.this,
                        "Please enter your username!",
                        Toast.LENGTH_SHORT).show();

            } else if (password.isEmpty()) {

                Toast.makeText(MainActivity.this,
                        "Please enter your password!",
                        Toast.LENGTH_SHORT).show();

            } else if (username.equals("Denzo") && password.equals("123")) {

                Toast.makeText(MainActivity.this,
                        "Welcome to National University Manila, "
                                + username + "! Enjoy your NU experience!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        MainActivity.this,
                        DashboardActivity.class
                );

                intent.putExtra("username", username);
                startActivity(intent);

            } else {

                Toast.makeText(MainActivity.this,
                        "Incorrect Username or Password",
                        Toast.LENGTH_SHORT).show();
            }

        });
    }
}
