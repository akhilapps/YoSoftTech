package com.yosofttech.yosofttech.registration;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.auth.FirebaseAuth;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.estimation.DetailsConfirmActivity;
import com.yosofttech.yosofttech.estimation.EstimationModel;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.news.AddNewsPaperActivity;

public class Confirm extends AppCompatActivity {

    String loginType;
    EstimationModel estimationModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirm);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
        //getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //getSupportActionBar().setIcon(R.mipmap.abvp);
        TextView confirm = (TextView) findViewById(R.id.confirm);

        Button whatsapp = (Button) findViewById(R.id.whatsapp_button);
        whatsapp.setVisibility(View.INVISIBLE);
        //new DownloadFilesTask().execute();
        confirm.setText(getIntent().getStringExtra("Message"));

        loginType = getIntent().getStringExtra("loginType");
        Bundle data = getIntent().getExtras();
        if (data != null) {
            estimationModel = (EstimationModel) data.getParcelable("estimationModel");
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
                if ("G".equalsIgnoreCase(loginType) && estimationModel!=null) {
                    Intent intent = new Intent(Confirm.this, DetailsConfirmActivity.class);
                    intent.putExtra("estimationModel",estimationModel);
                    startActivity(intent);
                    finish();
                    return;
                } else {
                    FirebaseAuth fAuth = FirebaseAuth.getInstance();
                    fAuth.signOut();
                    Intent intent = new Intent(Confirm.this, MainActivity.class);
                    startActivity(intent);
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





