
package com.example.campusbites;

import android.os.Bundle;
import android.widget.*;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    String[] foods = {
            "Burger - Rs. 350",
            "Pizza - Rs. 500",
            "Sandwich - Rs. 250",
            "Fries - Rs. 200",
            "Biryani - Rs. 300",
            "Zinger - Rs. 400",
            "Pasta - Rs. 350",
            "Cold Drink - Rs. 100"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 30, 25, 30);

        TextView title = new TextView(this);
        title.setText(R.string.menu_title);
        title.setTextSize(25);
        layout.addView(title);

        for (String food : foods) {
            TextView item = new TextView(this);
            item.setText(food);
            item.setTextSize(20);
            item.setPadding(10, 15, 10, 15);
            layout.addView(item);
        }

        Button orderButton = new Button(this);
        orderButton.setText(R.string.order_button);
        orderButton.setBackgroundResource(R.drawable.button_background);
        layout.addView(orderButton);

        orderButton.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, OrderActivity.class);
            intent.putExtra("food_name", "Burger");
            startActivity(intent);
        });

        setContentView(layout);
    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        menu.add(0, 1, 0, "About");
        menu.add(0, 2, 1, "Share Order");
        menu.add(0, 3, 2, "Clear Cart");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {

        if (item.getItemId() == 1) {
            Toast.makeText(this, "CampusBites Food App", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (item.getItemId() == 2) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Order from CampusBites!");
            startActivity(Intent.createChooser(shareIntent, "Share Order"));
            return true;
        }

        if (item.getItemId() == 3) {
            Toast.makeText(this, "Cart cleared!", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
