
package com.example.campusbites;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class InfoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 30);

        TextView title = new TextView(this);
        title.setText(R.string.cafe_title);
        title.setTextSize(28);
        title.setPadding(0, 0, 0, 25);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText(R.string.cafe_info);
        info.setTextSize(18);
        layout.addView(info);

        Button callButton = new Button(this);
        callButton.setText(R.string.call_cafe);
        layout.addView(callButton);

        callButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse(getString(R.string.phone_number)));
            startActivity(intent);
        });

        Button shareButton = new Button(this);
        shareButton.setText(R.string.share_cafe);
        layout.addView(shareButton);

        shareButton.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.setType("text/plain");
            intent.putExtra(
                    Intent.EXTRA_TEXT,
                    getString(R.string.share_cafe_message)
            );
            startActivity(
                    Intent.createChooser(
                            intent,
                            getString(R.string.share_chooser)
                    )
            );
        });

        setContentView(layout);
    }
}
