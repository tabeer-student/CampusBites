
package com.example.campusbites;

import android.os.Bundle;
import android.widget.*;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.NonNull;

public class OrderActivity extends AppCompatActivity {

    int quantity = 1;
    int price = 350;
    private static final String KEY_QUANTITY = "saved_quantity";

    TextView txtQuantity, txtTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (savedInstanceState != null) {
            quantity = savedInstanceState.getInt(KEY_QUANTITY, 1);
        }

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);

        EditText customerName = new EditText(this);
        customerName.setHint(R.string.customer_hint);
        layout.addView(customerName);

        TextView title = new TextView(this);
        title.setText(R.string.order_title);
        title.setTextSize(25);
        layout.addView(title);

        TextView food = new TextView(this);
        food.setText(R.string.burger_name);
        food.setTextSize(20);
        layout.addView(food);

        String foodName = getIntent().getStringExtra("food_name");

        if (foodName != null) {
            food.setText(getString(R.string.food_price_label, foodName));
        }

        Button minus = new Button(this);
        minus.setText(R.string.minus);
        layout.addView(minus);

        txtQuantity = new TextView(this);
        txtQuantity.setTextSize(20);
        layout.addView(txtQuantity);

        Button plus = new Button(this);
        plus.setText(R.string.plus);
        layout.addView(plus);

        txtTotal = new TextView(this);
        txtTotal.setTextSize(22);
        layout.addView(txtTotal);

        Button confirmButton = new Button(this);
        confirmButton.setText(R.string.confirm_order);
        layout.addView(confirmButton);

        minus.setOnClickListener(v -> {
            if (quantity > 1) {
                quantity--;
                updateTotal();
            }
        });

        plus.setOnClickListener(v -> {
            quantity++;
            updateTotal();
        });

        confirmButton.setOnClickListener(v -> {

            String name = customerName.getText().toString().trim();

            if (name.isEmpty()) {
                customerName.setError(getString(R.string.enter_name_error));
                return;
            }

            Intent intent = new Intent(
                    OrderActivity.this,
                    ConfirmationActivity.class
            );

            intent.putExtra("customer_name", name);
            startActivity(intent);
        });

        updateTotal();
        setContentView(layout);
    }

    private void updateTotal() {

        int subtotal = quantity * price;
        double serviceCharge = subtotal * 0.05;
        double grandTotal = subtotal + serviceCharge;

        txtQuantity.setText(
                getString(R.string.quantity_label, quantity)
        );

        txtTotal.setText(
                getString(
                        R.string.total_summary,
                        subtotal,
                        serviceCharge,
                        grandTotal
                )
        );
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_QUANTITY, quantity);
    }
}
