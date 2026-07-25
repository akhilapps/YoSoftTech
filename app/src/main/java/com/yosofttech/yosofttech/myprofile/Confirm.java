package com.yosofttech.yosofttech.myprofile;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.yosofttech.yosofttech.MainActivity;
import com.yosofttech.yosofttech.R;

public class Confirm extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        setTitle("Confirmation");
        TextView confirm = (TextView) findViewById(R.id.confirm);
        TextView Wa = (TextView) findViewById(R.id.whatsapp_button);
        Wa.setVisibility(View.INVISIBLE);
        //new DownloadFilesTask().execute();
        confirm.setText(getIntent().getStringExtra("Message"));;
        Button login = (Button) findViewById(R.id.login);

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Confirm.this, MainActivity.class);
                startActivity(intent);
            }
        });


    }



    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}





