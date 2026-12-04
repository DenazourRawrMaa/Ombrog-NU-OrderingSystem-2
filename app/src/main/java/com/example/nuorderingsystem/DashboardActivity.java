package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    CheckBox checkBox1, checkBox2, checkBox3;
    CheckBox checkBox4, checkBox5, checkBox6, checkBox7;
    CheckBox checkBox8, checkBox9;

    Button btnShare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // DISPLAY USERNAME
        TextView txtWelcome = findViewById(R.id.txtWelcome);

        String receivedUsername = getIntent().getStringExtra("username");

        final String username;

        if (receivedUsername == null || receivedUsername.isEmpty()) {
            username = "Guest";
        } else {
            username = receivedUsername;
        }

        txtWelcome.setText("-- Welcome, " + username + "! --");

        // CHECKBOXES
        checkBox1 = findViewById(R.id.checkBox1);
        checkBox2 = findViewById(R.id.checkBox2);
        checkBox3 = findViewById(R.id.checkBox3);

        checkBox4 = findViewById(R.id.checkBox4);
        checkBox5 = findViewById(R.id.checkBox5);
        checkBox6 = findViewById(R.id.checkBox6);
        checkBox7 = findViewById(R.id.checkBox7);

        checkBox8 = findViewById(R.id.checkBox8);
        checkBox9 = findViewById(R.id.checkBox9);

        btnShare = findViewById(R.id.btnShare);

        btnShare.setOnClickListener(v -> {

            int total = 0;
            String order = "";

            // JOLLIBEE
            if (checkBox1.isChecked()) {
                total += 99;
                order += "🍗 Chickenjoy with Rice - ₱99 - Jollibee\n";
            }

            if (checkBox2.isChecked()) {
                total += 85;
                order += "🍝 Jolly Spaghetti - ₱85 - Jollibee\n";
            }

            if (checkBox3.isChecked()) {
                total += 75;
                order += "🍔 Yumburger - ₱75 - Jollibee\n";
            }

            // MCDO
            if (checkBox4.isChecked()) {
                total += 199;
                order += "🍔 Big Mac - ₱199 - McDonald's\n";
            }

            if (checkBox5.isChecked()) {
                total += 99;
                order += "🍗 McChicken with Rice - ₱99 - McDonald's\n";
            }

            if (checkBox6.isChecked()) {
                total += 199;
                order += "🍟 BFF Fries - ₱199 - McDonald's\n";
            }

            if (checkBox7.isChecked()) {
                total += 29;
                order += "🍦 Sundae - ₱29 - McDonald's\n";
            }

            // KFC
            if (checkBox8.isChecked()) {
                total += 129;
                order += "🍗 Chicken with Rice - ₱129 - KFC\n";
            }

            if (checkBox9.isChecked()) {
                total += 259;
                order += "🍔 Zinger Burger - ₱259 - KFC\n";
            }

            // CHECK IF EMPTY
            if (total == 0) {

                Toast.makeText(
                        DashboardActivity.this,
                        "Please select at least one product first!",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                // GO TO SUMMARY ACTIVITY
                Intent intent = new Intent(
                        DashboardActivity.this,
                        activity_summary.class
                );

                intent.putExtra("order", order);
                intent.putExtra("total", total);
                intent.putExtra("username", username);

                startActivity(intent);
            }

        });
    }
}
