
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

public class MenuFragment extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);

        TextView title = new TextView(requireContext());
        title.setText(R.string.menu_title);
        title.setTextSize(26);
        layout.addView(title);

        String[] foods = {
                "Burger - Rs. 350",
                "Pizza - Rs. 500",
                "Fries - Rs. 200",
                "Biryani - Rs. 300"
        };

        for (String food : foods) {
            TextView item = new TextView(requireContext());
            item.setText(food);
            item.setTextSize(20);
            item.setPadding(0, 25, 0, 25);
            layout.addView(item);
        }

        return layout;
    }
}
