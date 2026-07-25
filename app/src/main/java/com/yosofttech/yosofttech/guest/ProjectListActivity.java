package com.yosofttech.yosofttech.guest;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.bookmark.BookMarkDetailsActivity;
import com.yosofttech.yosofttech.estimation.DetailsConfirmActivity;
import com.yosofttech.yosofttech.estimation.EstimationActivity;
import com.yosofttech.yosofttech.estimation.EstimationListAdapter;
import com.yosofttech.yosofttech.estimation.EstimationModel;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.login.RecyclerItemClickListener;
import com.yosofttech.yosofttech.model.News;
import com.yosofttech.yosofttech.model.State;
import com.yosofttech.yosofttech.news.DisplayNewsCenterActivity;
import com.yosofttech.yosofttech.news.NewsListAdapter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;

public class ProjectListActivity extends BaseActivity {

    public final static String TAG = "StateListActivity";

    private Activity activity;
    @BindView(R.id.note_recycler_view)
    RecyclerView recyclerView;
    private FirebaseAuth firebaseAuth;
    List<News> news;
    private FirebaseAuth auth;
    List<News> stateNews;
    State state;
    ArrayList<EstimationModel> estimationActivities = new ArrayList<>();
    String stateName="";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.project_list_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        final TextView msg = (TextView) findViewById(R.id.message123);
        final Button all = (Button) findViewById(R.id.all);
        final Button mh = (Button) findViewById(R.id.mh);
        activity = this;
        ButterKnife.bind(this);
        //linkTypeStatus = "D";



        //ActionBar().setHomeAsUpIndicator(R.drawable.ic_yourindicator);
       // getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_action_back);
        getSupportActionBar().setTitle("App Estimation List");
        //getSupportActionBar().setSubtitle("National");


        FirebaseApp.initializeApp(this);
        firebaseAuth = FirebaseAuth.getInstance();
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        final String type = getIntent().getStringExtra("type");
        news = new ArrayList<>();
        FirebaseDatabase database = FirebaseDatabase.getInstance();

       /* if (getIntent().getStringExtra("state")==null) {
            stateName="";
            getSupportActionBar().setSubtitle("National");
        } else if ("MH".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="MH";
            getSupportActionBar().setSubtitle("Maharashtra");
        } else if ("D".equalsIgnoreCase(getIntent().getStringExtra("videoType"))){
            stateName="D";
        }*/

        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference();
        Query query = myRef.child(Constants.DATABASE_PATH_PROJECT_ESTIMATION).orderByChild("createdBy").equalTo(firebaseAuth.getCurrentUser().getEmail());

        query.addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                for(DataSnapshot dataSnapshot1 :dataSnapshot.getChildren()){
                    EstimationModel estimationModel = dataSnapshot1.getValue(EstimationModel.class);
                    estimationActivities.add(estimationModel);
                }
                Collections.reverse(estimationActivities);
                EstimationListAdapter noteListAdapter = new EstimationListAdapter(estimationActivities, activity);
                    recyclerView.setAdapter(noteListAdapter);

                //recyclerView.notifyAll();

            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });


        recyclerView.addOnItemTouchListener(
                new RecyclerItemClickListener(getApplicationContext(), new RecyclerItemClickListener.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, int position) {
                        //Toast.makeText(getApplicationContext(), "ServiceProduct Clicked" + position, Toast.LENGTH_LONG).show();
                        //Glide.with(getApplicationContext()).load(uploads.get(position).getUrl()).into(R.id.imageView);
                        Intent intent = new Intent(getApplicationContext(), DetailsConfirmActivity.class);
                        intent.putExtra("estimationModel", estimationActivities.get(position));
                        intent.putExtra("action", "SD");

                        startActivity(intent);
                        // TODO Handle item click
                    }
                })
        );

        /*all.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), BookMarkListActivity.class);
                startActivity(intent);
                finish();
            }
        });
        mh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), BookMarkListActivity.class);
                intent.putExtra("state",  "MH");
                startActivity(intent);
                finish();
            }
        });
*/


    }



    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

     @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.add_home, menu);

         //menu.add(0, 1, 1, menuIconWithText(getResources().getDrawable(R.mipmap.refer), "Share"));
         //menu.add(0, 2, 2, menuIconWithText(getResources().getDrawable(R.mipmap.add_user), getResources().getString(R.string.action_add_user)));
         //menu.add(0, 3, 3, menuIconWithText(getResources().getDrawable(R.mipmap.switch_profile), getResources().getString(R.string.action_switch_profile)));
         //menu.add(0, 4, 4, menuIconWithText(getResources().getDrawable(R.mipmap.logout), getResources().getString(R.string.action_sign_out)));


        return true;
    }

    private CharSequence menuIconWithText(Drawable r, String title) {

        r.setBounds(0, 0, r.getIntrinsicWidth(), r.getIntrinsicHeight());
        SpannableString sb = new SpannableString("    " + title);
        ImageSpan imageSpan = new ImageSpan(r, ImageSpan.ALIGN_BOTTOM);
        sb.setSpan(imageSpan, 0, 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        return sb;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();
        //noinspection SimplifiableIfStatement
        if (id == R.id.add) {
            Intent intent = new Intent(getApplicationContext(), EstimationActivity.class);
            startActivity(intent);
            return true;
        }
        if (id == R.id.home) {
            Intent intent = new Intent(getApplicationContext(), MainActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
    @Override
    public void onPause() {

        super.onPause();
    }

    @Override
    public void onResume() {
        super.onResume();

    }

    @Override
    public void onDestroy() {

        super.onDestroy();
    }
}
