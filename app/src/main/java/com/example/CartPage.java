package com.example;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.fooddelievery.R;

import java.util.List;
import java.util.Locale;

public class CartPage extends AppCompatActivity {
    private static final double DELIVERY_FEE = 20.0;
    private static final double TAX_RATE = 0.05;

    private List<FoodItem> cartItems;
    private RecyclerView recyclerView;
    private CartAdapter adapter;
    private TextView subtotal;
    private TextView delivery;
    private TextView totalTax;
    private TextView totalAmt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cart_page2);

        if (CartManager.isEmpty()) {
            createDummyData();
        }
        cartItems = CartManager.getItems();

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(CartPage.this));

        subtotal = findViewById(R.id.subtotal);
        delivery = findViewById(R.id.delivery);
        totalTax = findViewById(R.id.total_tax);
        totalAmt = findViewById(R.id.total_amt);

        adapter = new CartAdapter(this, cartItems, this::updateOrderSummary);
        recyclerView.setAdapter(adapter);
        updateOrderSummary();

        Button backbuttoncart = findViewById(R.id.back_buttonCart);
        Button trackorderpage = findViewById(R.id.button5);
        trackorderpage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CartPage.this, TrackOrderPage.class);
                startActivity(intent);
                finish();
            }
        });
        backbuttoncart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.ConstraintLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void updateOrderSummary() {
        double sub = CartManager.getSubtotal();
        double del = sub > 0 ? DELIVERY_FEE : 0.0;
        double tax = sub * TAX_RATE;
        double total = sub + del + tax;

        subtotal.setText(String.format(Locale.getDefault(), "Rs %.2f", sub));
        delivery.setText(String.format(Locale.getDefault(), "Rs %.2f", del));
        totalTax.setText(String.format(Locale.getDefault(), "Rs %.2f", tax));
        totalAmt.setText(String.format(Locale.getDefault(), "Rs %.2f", total));
    }

    public void createDummyData() {
        CartManager.addItem(new FoodItem(1, "Pizza", 199, "Delicious pizza with cheese and toppings.", 300, 10, 15));
    }
}