package com.yosofttech.yosofttech.news;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.recyclerview.widget.DefaultItemAnimator;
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
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.login.RecyclerItemClickListener;
import com.yosofttech.yosofttech.model.News;
import com.yosofttech.yosofttech.model.State;
import com.yosofttech.yosofttech.util.PaginationAdapter;
import com.yosofttech.yosofttech.util.PaginationScrollListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class NewsListActivity extends BaseActivity {

    public final static String TAG = "StateListActivity";

    private Activity activity;
    @BindView(R.id.note_recycler_view)
    RecyclerView recyclerView;
    PaginationAdapter adapter;
    private FirebaseAuth firebaseAuth;
    List<News> news;
    private FirebaseAuth auth;
    List<News> stateNews;
    State state;
    private static final int PAGE_START = 0;
    private boolean isLoading = false;
    private boolean isLastPage = false;
    private int TOTAL_PAGES = 1;
    private int currentPage = PAGE_START;
    LinearLayoutManager linearLayoutManager;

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
        getSupportActionBar().setTitle("News Article");
        activity = this;
        ButterKnife.bind(this);




        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(linearLayoutManager);

        recyclerView.setItemAnimator(new DefaultItemAnimator());

        FirebaseApp.initializeApp(this);
        firebaseAuth = FirebaseAuth.getInstance();
        recyclerView.setHasFixedSize(true);
        //recyclerView.setLayoutManager(new LinearLayoutManager(activity));

        recyclerView.setAdapter(adapter);

        recyclerView.addOnScrollListener(new PaginationScrollListener(linearLayoutManager) {
            @Override
            protected void loadMoreItems() {
                isLoading = true;
                currentPage += 1;

                // mocking network delay for API call
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        loadNextPage();
                    }
                }, 1000);
            }

            @Override
            public int getTotalPageCount() {
                return TOTAL_PAGES;
            }

            @Override
            public boolean isLastPage() {
                return isLastPage;
            }

            @Override
            public boolean isLoading() {
                return isLoading;
            }
        });

        // mocking network delay for API call
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                loadFirstPage();
            }
        }, 1000);



        final String type = getIntent().getStringExtra("type");
        news = new ArrayList<>();
        FirebaseDatabase database = FirebaseDatabase.getInstance();


        Bundle data = getIntent().getExtras();
        if(data!=null) {
            state = (State) data.getParcelable("state");
        }

        /*DatabaseReference myRef = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_STATE_NEWS);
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
                    if("A".equalsIgnoreCase(value.getStatus())) {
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

                    Collections.reverse(stateNews);

                    NewsListAdapter noteListAdapter = new NewsListAdapter(stateNews, activity);
                    recyclerView.setAdapter(noteListAdapter);
                } else {
                    Collections.reverse(news);
                    NewsListAdapter noteListAdapter = new NewsListAdapter(news, activity);
                    recyclerView.setAdapter(noteListAdapter);
                }

                if (news.size()==0) {
                    msg.setText("Your State is Empty");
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
*/

        recyclerView.addOnItemTouchListener(
                new RecyclerItemClickListener(getApplicationContext(), new RecyclerItemClickListener.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, int position) {
                        //Toast.makeText(getApplicationContext(), "ServiceProduct Clicked" + position, Toast.LENGTH_LONG).show();
                        //Glide.with(getApplicationContext()).load(uploads.get(position).getUrl()).into(R.id.imageView);
                        Intent intent = new Intent(getApplicationContext(), NewsDetailsActivity.class);
                        intent.putExtra("news",  news.get(position));
                        startActivity(intent);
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

            if (firebaseAuth.getCurrentUser()!=null) {
                    Intent intent = new Intent(getApplicationContext(), AddNewsArticleActivity.class);
                    startActivity(intent);
                } else {



                AlertDialog.Builder alertDialog = new AlertDialog.Builder(NewsListActivity.this);

                // Setting Dialog Title
                alertDialog.setTitle("Login Required..");

                // Setting Dialog Message
                alertDialog.setMessage("To post news article login is required. Continue Login");

                // Setting Icon to Dialog
                alertDialog.setIcon(R.mipmap.login);

                // Setting Positive "Yes" Button
                alertDialog.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog,int which) {
                        Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                        startActivity(intent);
                        finish();
                    }
                });
                // Setting Negative "NO" Button
                alertDialog.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        // Write your code here to invoke NO event
                        //Toast.makeText(getApplicationContext(), "You clicked on NO", Toast.LENGTH_SHORT).show();
                        dialog.cancel();
                    }
                });

                // Showing Alert Message
                alertDialog.show();
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void loadFirstPage() {
        Log.d("hh", "loadFirstPage: ");
        DatabaseReference reference = FirebaseDatabase.getInstance().getReference();
        Query query = reference.child(Constants.DATABASE_PATH_INDIA_NEWS_ARTICLE);
        //Query query = reference.child("uploads").orderByChild("creationDate");
        query.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for (DataSnapshot messageSnapshot : dataSnapshot.getChildren()) {
                    News value = messageSnapshot.getValue(News.class);
                    if ("A".equalsIgnoreCase(value.getStatus())) {
                        news.add(value);
                    }

                    Collections.reverse(news);

                }

                adapter = new PaginationAdapter(news,activity);
                recyclerView.setAdapter(adapter);
                //adapter.notifyDataSetChanged();
                if (news.size()>5) {
                    TOTAL_PAGES = news.size() / 5;
                }
                List<News> post = News.createPost(adapter.getItemCount(),news);
                //progressBar.setVisibility(View.GONE);
                adapter.addAll(post);
                if (currentPage <= TOTAL_PAGES) adapter.addLoadingFooter();
                else isLastPage = true;
            }
            @Override
            public void onCancelled(DatabaseError databaseError) {
            }}
        );
    }



    private void loadNextPage() {
        Log.d("kk", "loadNextPage: " + currentPage);
        List<News> post = News.createPost(adapter.getItemCount(),news);
        adapter.removeLoadingFooter();
        isLoading = false;
        adapter.addAll(post);
        if (currentPage != TOTAL_PAGES) adapter.addLoadingFooter();
        else isLastPage = true;
    }
}
