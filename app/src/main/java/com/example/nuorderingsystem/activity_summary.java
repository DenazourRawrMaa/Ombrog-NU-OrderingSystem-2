package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class activity_summary extends AppCompatActivity {

    TextView txtOrder, txtPrice, txtCustomer;
    Button btnShareOrder, btnLogOut;

    String order;
    int total;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        txtOrder = findViewById(R.id.txtOrder);
        txtPrice = findViewById(R.id.txtPrice);
        txtCustomer = findViewById(R.id.txtCustomer);
        btnShareOrder = findViewById(R.id.btnShareOrder);
        btnLogOut = findViewById(R.id.btnLogOut);


        order = getIntent().getStringExtra("order");
        total = getIntent().getIntExtra("total", 0);
        username = getIntent().getStringExtra("username");

        if (order == null) {
            order = "No order selected";
        }

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtOrder.setText(order);
        txtPrice.setText("Total: ₱" + total + ".00");
        txtCustomer.setText("Customer: " + username);

        btnShareOrder.setOnClickListener(v -> {

            Intent share = new Intent(Intent.ACTION_SEND);

            share.setType("text/plain");

            share.putExtra(Intent.EXTRA_TEXT,
                    "NU Ordering System\n\n" +
                            "Order Summary\n" +
                            order +
                            "\nTotal: ₱" + total + ".00\n" +
                            "Customer: " + username);

            startActivity(Intent.createChooser(
                    share, "Share Order"));
        });

        btnLogOut.setOnClickListener(v -> {

            Intent intent = new Intent(
                    activity_summary.this,
                    MainActivity.class
            );
            startActivity(intent);
        });
    }
}
