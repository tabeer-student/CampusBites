
package com.example.campusbites;

import android.os.Bundle;
import android.widget.*;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.content.pm.PackageManager;
import android.Manifest;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.core.app.NotificationCompat;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    private ActivityResultLauncher<String> notificationPermissionLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        notificationPermissionLauncher =
                registerForActivityResult(
                        new ActivityResultContracts.RequestPermission(),
                        isGranted -> {
                            if (isGranted) {
                                showNotification();
                            }
                        }
                );

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);

        TextView title = new TextView(this);

        String customerName = getIntent().getStringExtra("customer_name");

        if (customerName == null || customerName.trim().isEmpty()) {
            customerName = getString(R.string.default_customer);
        }

        title.setText(
                getString(R.string.confirmation_title, customerName)
        );

        title.setTextSize(28);
        layout.addView(title);

        TextView message = new TextView(this);
        message.setText(R.string.confirmation_message);
        message.setTextSize(20);
        layout.addView(message);

        Button backButton = new Button(this);
        backButton.setText(R.string.back_home);
        layout.addView(backButton);

        backButton.setOnClickListener(v -> finish());

        setContentView(layout);

        requestNotificationPermission();
    }

    private void requestNotificationPermission() {

        if (Build.VERSION.SDK_INT >= 33) {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED) {

                notificationPermissionLauncher.launch(
                        Manifest.permission.POST_NOTIFICATIONS
                );

            } else {
                showNotification();
            }

        } else {
            showNotification();
        }
    }

    private void showNotification() {

        String channelId = "campusbites_channel";

        NotificationManager manager =
                (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel = new NotificationChannel(
                    channelId,
                    getString(R.string.notification_channel_name),
                    NotificationManager.IMPORTANCE_DEFAULT
            );

            manager.createNotificationChannel(channel);
        }

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(this, channelId)
                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle(getString(R.string.notification_title))
                        .setContentText(getString(R.string.notification_message))
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                        .setAutoCancel(true);

        manager.notify(1, builder.build());
    }
}
