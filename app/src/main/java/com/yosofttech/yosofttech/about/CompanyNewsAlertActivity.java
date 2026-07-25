package com.yosofttech.yosofttech.about;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.View;
import android.widget.Spinner;

import com.google.firebase.messaging.FirebaseMessaging;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.registration.Confirm;
import com.yosofttech.yosofttech.subscription.Constants;

public class CompanyNewsAlertActivity extends AppCompatActivity {

    Spinner spinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.topic_main);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("News Subscription");
        //getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_action_back);
        //getSupportActionBar().setIcon(R.drawable.ic_action_offer);
        //auth = FirebaseAuth.getInstance();
        //spinner = findViewById(R.id.spinnerTopics);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            NotificationManager mNotificationManager =
                    (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel mChannel = new NotificationChannel(Constants.CHANNEL_ID, Constants.CHANNEL_NAME, importance);
            mChannel.setDescription(Constants.CHANNEL_DESCRIPTION);
            mChannel.enableLights(true);
            mChannel.setLightColor(Color.RED);
            mChannel.enableVibration(true);
            mChannel.setVibrationPattern(new long[]{100, 200, 300, 400, 500, 400, 300, 200, 400});
            mNotificationManager.createNotificationChannel(mChannel);
        }

        findViewById(R.id.buttonSubscribe).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

               /* String topic = spinner.getSelectedItem().toString();
                if (topic.equalsIgnoreCase("Food Services")) {*/
                FirebaseMessaging.getInstance().subscribeToTopic("CompanyNews");
                //Toast.makeText(getApplicationContext(), "News Service Subscribed successfully", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(CompanyNewsAlertActivity.this, Confirm.class);
                intent.putExtra("Message", "News service subscribed successfully");
                startActivity(intent);
                finish();

                //}
            }
        });

        findViewById(R.id.button_UnSubscribe).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                /*String topic = spinner.getSelectedItem().toString();
                if (topic.equalsIgnoreCase("Food Services")) {
                */
                FirebaseMessaging.getInstance().unsubscribeFromTopic("CompanyNews");
                //Toast.makeText(getApplicationContext(), "News Service Un Subscribed successfully", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(CompanyNewsAlertActivity.this, Confirm.class);
                intent.putExtra("Message", "News service un-subscribed successfully");
                startActivity(intent);
                finish();
                //}
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
