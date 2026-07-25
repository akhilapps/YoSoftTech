package com.yosofttech.yosofttech.subscription;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.View;
import android.widget.Spinner;
import android.widget.Toast;

import com.google.firebase.messaging.FirebaseMessaging;
import com.yosofttech.yosofttech.R;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.topic_main);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("#..ServiceProduct Subscription");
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
                    FirebaseMessaging.getInstance().subscribeToTopic("FOOD");
                    Toast.makeText(getApplicationContext(), "Food Service Subscribed successfully", Toast.LENGTH_LONG).show();
                //}
            }
        });

        findViewById(R.id.button_UnSubscribe).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                /*String topic = spinner.getSelectedItem().toString();
                if (topic.equalsIgnoreCase("Food Services")) {
                */    FirebaseMessaging.getInstance().unsubscribeFromTopic("FOOD");
                    Toast.makeText(getApplicationContext(), "Food Service Un Subscribed successfully", Toast.LENGTH_LONG).show();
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