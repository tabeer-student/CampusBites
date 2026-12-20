
package com.example.campusbites;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class OrderFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);

        TextView title = new TextView(requireContext());
        title.setText(R.string.my_orders);
        title.setTextSize(26);
        layout.addView(title);

        TextView message = new TextView(requireContext());
        message.setText("Your Orders\n\nNo orders placed yet.\n\nVisit our Food Menu to place an order.");
        message.setTextSize(18);
        message.setPadding(0, 40, 0, 20);
        layout.addView(message);

        return layout;
    }
}
