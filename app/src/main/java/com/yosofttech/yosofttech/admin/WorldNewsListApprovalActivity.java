package com.yosofttech.yosofttech.admin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.login.RecyclerItemClickListener;
import com.yosofttech.yosofttech.model.News;
import com.yosofttech.yosofttech.model.State;
import com.yosofttech.yosofttech.news.AddNewsArticleActivity;
import com.yosofttech.yosofttech.news.NewsListAdapter;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class WorldNewsListApprovalActivity extends BaseActivity {

    public final static String TAG = "StateListActivity";

    private Activity activity;
    @BindView(R.id.note_recycler_view)
    RecyclerView recyclerView;
    private FirebaseAuth firebaseAuth;
    List<News> news;
    List<News> stateNews;
    State state;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        final TextView msg = (TextView) findViewById(R.id.message123);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //ActionBar().setHomeAsUpIndicator(R.drawable.ic_yourindicator);
       // getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_action_back);
        getSupportActionBar().setTitle("World News Approval");
        activity = this;
        ButterKnife.bind(this);

        FirebaseApp.initializeApp(this);
        firebaseAuth = FirebaseAuth.getInstance();
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        final String type = getIntent().getStringExtra("type");
        news = new ArrayList<>();
        FirebaseDatabase database = FirebaseDatabase.getInstance();


        Bundle data = getIntent().getExtras();
        if(data!=null) {
            state = (State) data.getParcelable("state");
        }

        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_WORLD_NEWS);
        Log.i("myRef",myRef.toString());
        SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
       final String society = sharedpreferences.getString("society",null);
        myRef.addValueEventListener(new ValueEventListener() {

            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                Log.i("dataSnapshot",dataSnapshot.toString());
                int allCases=0;
                for(DataSnapshot dataSnapshot1 :dataSnapshot.getChildren()){
                    Log.i("dataSnapshot1",dataSnapshot1.toString());
                    News value = dataSnapshot1.getValue(News.class);
                    if("P".equalsIgnoreCase(value.getStatus())) {
                        news.add(value);
                    }
                }
                if (state!=null  ) {
                    stateNews = new ArrayList<>();
                    for (int i=0;i<news.size();i++) {
                        if (state.getStateId().equalsIgnoreCase(news.get(i).getStateId())) {
                            stateNews.add(news.get(i));
                        }
                    }
                    NewsListAdapter noteListAdapter = new NewsListAdapter(stateNews, activity);
                    recyclerView.setAdapter(noteListAdapter);
                } else {
                    NewsListAdapter noteListAdapter = new NewsListAdapter(news, activity);
                    recyclerView.setAdapter(noteListAdapter);
                }

                if (news.size()==0) {
                    msg.setText("No data for approval");
                } else {
                    msg.setText("");
                }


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
                        Intent intent = new Intent(getApplicationContext(), WorldNewsDetailsApprovalActivity.class);
                        intent.putExtra("news",  news.get(position));
                        startActivity(intent);
                        finish();
                        // TODO Handle item click
                    }
                })
        );
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

     @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.news, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();
        //noinspection SimplifiableIfStatement
        if (id == R.id.news) {
            Intent intent = new Intent(getApplicationContext(), AddNewsArticleActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

}
