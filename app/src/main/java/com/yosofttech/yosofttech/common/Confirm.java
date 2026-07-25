package com.yosofttech.yosofttech.common;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.link.LinkListActivity;
import com.yosofttech.yosofttech.news.AddNewsArticleActivity;
import com.yosofttech.yosofttech.news.AddNewsPaperActivity;

public class Confirm extends AppCompatActivity {

    String action;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        TextView confirm = (TextView) findViewById(R.id.confirm);

        Button whatsapp = (Button) findViewById(R.id.whatsapp_button);
        whatsapp.setVisibility(View.INVISIBLE);
        //new DownloadFilesTask().execute();
        confirm.setText(getIntent().getStringExtra("Message"));

        action = getIntent().getStringExtra("action");

        if ("news".equalsIgnoreCase(action)) {
            whatsapp.setVisibility(View.VISIBLE);
            whatsapp.setText("Add more News Paper");
        } else if ("article".equalsIgnoreCase(action)) {
            whatsapp.setVisibility(View.VISIBLE);
            whatsapp.setText("Add more News Article");
        } else if ("link".equalsIgnoreCase(action)) {
            whatsapp.setVisibility(View.VISIBLE);
            whatsapp.setText("View Links");
        }
        final String mobileNo = getIntent().getStringExtra("mobileNo");

        Button login = (Button) findViewById(R.id.login);

        /*databaseArtists = FirebaseDatabase.getInstance().getReference("users");
        Log.i("databaseArtists",databaseArtists.toString());
        databaseArtists.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {

                //clearing the previous artist list
                //artists.clear();
                artists = new ArrayList<>();
                //iterating through all the nodes
                for (DataSnapshot postSnapshot : dataSnapshot.getChildren()) {
                    //getting artist
                    Log.i("postSnapshot" ,postSnapshot.toString());
                    User artist = postSnapshot.getValue(User.class);
                    //adding artist to the list
                    artists.add(artist);
                }
                Log.i("artists" ,artists.toString());
                //creating adapter
                //ArtistList artistAdapter = new ArtistList(SellerMainActivity.this, artists);
                //attaching adapter to the listview
                //listViewArtists.setAdapter(artistAdapter);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {

            }
        });*/



        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Confirm.this, MainActivity.class);
                startActivity(intent);
            }
        });

        whatsapp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ("news".equalsIgnoreCase(action)) {
                    Intent intent = new Intent(getApplicationContext(), AddNewsPaperActivity.class);
                    startActivity(intent);
                    finish();
                } else if ("article".equalsIgnoreCase(action)) {
                    Intent intent = new Intent(getApplicationContext(), AddNewsArticleActivity.class);
                    startActivity(intent);
                    finish();
                } else if ("link".equalsIgnoreCase(action)) {
                    Intent intent = new Intent(getApplicationContext(), LinkListActivity.class);
                    startActivity(intent);
                    finish();
                }
            }
        });


    }



    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}





