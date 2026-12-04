package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {

    TextView txtOrder, txtPrice, txtCustomer;
    Button btnShareOrder;

    String order;
    String price;
    String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        // CONNECT XML
        txtOrder = findViewById(R.id.txtOrder);
        txtPrice = findViewById(R.id.txtPrice);

        btnShareOrder = findViewById(R.id.btnShareOrder);

        // GET DATA
        order = getIntent().getStringExtra("order");
        int total = getIntent().getIntExtra("total", 0);
        username = getIntent().getStringExtra("username");

        // IF NULL
        if (order == null || order.isEmpty()) {
            order = "No order selected";
        }

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        // CONVERT PRICE
        price = String.format(java.util.Locale.US, "%.2f", (double) total);

        // DISPLAY RECEIPT
        txtOrder.setText(order);
        txtPrice.setText("Price: ₱" + price);
        txtCustomer.setText("Customer: " + username);

        // IMPLICIT INTENT - SHARE ORDER
        btnShareOrder.setOnClickListener(v -> {

            Intent share = new Intent(Intent.ACTION_SEND);

            share.setType("text/plain");

            share.putExtra(Intent.EXTRA_TEXT,
                    "NU Ordering System\n\n" +
                            "Order Summary\n" +
                            order +
                            "\nPrice: ₱" + price +
                            "\nCustomer: " + username);

            startActivity(Intent.createChooser(
                    share,
                    "Share Order"
            ));

        });
    }
}
