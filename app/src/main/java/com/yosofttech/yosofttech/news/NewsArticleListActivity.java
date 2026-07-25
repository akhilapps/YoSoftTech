package com.yosofttech.yosofttech.news;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.drawable.Drawable;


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
import com.yosofttech.yosofttech.dao.NewsDao;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.login.RecyclerItemClickListener;
import com.yosofttech.yosofttech.model.News;
import com.yosofttech.yosofttech.model.State;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class NewsArticleListActivity extends BaseActivity {

    public final static String TAG = "StateListActivity";

    private Activity activity;
    @BindView(R.id.note_recycler_view)
    RecyclerView recyclerView;
    private FirebaseAuth firebaseAuth;
    List<News> news;
    private FirebaseAuth auth;
    List<News> stateNews;
    State state;
    String stateName="";

    String statePreference1,statePreference2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        final TextView msg = (TextView) findViewById(R.id.message123);



        SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        statePreference1 = sharedpreferences.getString("statePreference1",null);
        statePreference2 = sharedpreferences.getString("statePreference2",null);

        System.out.println("statePreference1" + statePreference1);
        System.out.println("statePreference2" + statePreference2);

        NewsDao newsDao = new NewsDao();
        newsDao.getAllState();
        System.out.println("newsDao.getAllState()" + newsDao.getAllState());
        final Button pref1 = (Button) findViewById(R.id.pref1);

        final Button pref2 = (Button) findViewById(R.id.pref2);

        final Button all = (Button) findViewById(R.id.all);
        final Button mh = (Button) findViewById(R.id.mh);
        final Button mp = (Button) findViewById(R.id.mp);
        final Button up = (Button) findViewById(R.id.up);
        final Button wb = (Button) findViewById(R.id.wb);
        final Button tn = (Button) findViewById(R.id.tn);
        final Button rj = (Button) findViewById(R.id.rj);
        final Button ka = (Button) findViewById(R.id.ka);
        final Button gj = (Button) findViewById(R.id.gj);
        final Button ap = (Button) findViewById(R.id.ap);
        final Button or = (Button) findViewById(R.id.or);
        final Button tg = (Button) findViewById(R.id.tg);
        final Button kl = (Button) findViewById(R.id.kl);
        final Button jh = (Button) findViewById(R.id.jh);
        final Button as = (Button) findViewById(R.id.as);
        final Button pb = (Button) findViewById(R.id.pb);
        final Button cg = (Button) findViewById(R.id.cg);
        final Button hr = (Button) findViewById(R.id.hr);
        final Button dl = (Button) findViewById(R.id.dl);
        final Button jk = (Button) findViewById(R.id.jk);
        final Button uk = (Button) findViewById(R.id.uk);
        final Button hp = (Button) findViewById(R.id.hp);
        final Button tr = (Button) findViewById(R.id.tr);
        final Button ml = (Button) findViewById(R.id.ml);
        final Button mn = (Button) findViewById(R.id.mn);
        final Button nl = (Button) findViewById(R.id.nl);
        final Button ga = (Button) findViewById(R.id.ga);
        final Button ar = (Button) findViewById(R.id.ar);
        final Button py = (Button) findViewById(R.id.py);
        final Button mz = (Button) findViewById(R.id.mz);
        final Button ch = (Button) findViewById(R.id.ch);
        final Button sk = (Button) findViewById(R.id.sk);
        final Button an = (Button) findViewById(R.id.an);
        final Button dn = (Button) findViewById(R.id.dh);
        final Button dd = (Button) findViewById(R.id.dd);
        final Button ld = (Button) findViewById(R.id.ld);
        final Button lk = (Button) findViewById(R.id.lk);













        activity = this;
        ButterKnife.bind(this);
        //linkTypeStatus = "D";



        //ActionBar().setHomeAsUpIndicator(R.drawable.ic_yourindicator);
       // getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_action_back);
        getSupportActionBar().setTitle("News Article");
        getSupportActionBar().setSubtitle("National");


        FirebaseApp.initializeApp(this);
        firebaseAuth = FirebaseAuth.getInstance();
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        final String type = getIntent().getStringExtra("type");
        news = new ArrayList<>();
        System.out.println("ssssssssssssss" + getIntent().getStringExtra("state"));
        FirebaseDatabase database = FirebaseDatabase.getInstance();


        if (statePreference1 != null && statePreference1.length()>0) {
            pref1.setText(getStateDescription(statePreference1));
        }
        if (statePreference2 != null && statePreference2.length()>0 ) {
            pref2.setText(getStateDescription(statePreference2));
        }
        System.out.println("getIntent() state " + getIntent().getStringExtra("state"));


        if (getIntent().getStringExtra("state")==null) {
            if (statePreference1 != null) {
                stateName = statePreference1;
                getSupportActionBar().setSubtitle(getStateDescription(stateName));
            }
        }else if ("All".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName = "";
            getSupportActionBar().setSubtitle("National");
        } else if ("MH".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="MH";
            getSupportActionBar().setSubtitle("Maharashtra");
        } else if ("MP".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="MP";
            getSupportActionBar().setSubtitle("Madhya Pradesh");
        } else if ("UP".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="UP";
            getSupportActionBar().setSubtitle("Uttar Pradesh");
        }
        else if ("WB".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="WB";
            getSupportActionBar().setSubtitle("West Bengal");
        } else if ("TN".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="TN";
            getSupportActionBar().setSubtitle("Tamil Nadu");
        } else if ("RJ".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="RJ";
            getSupportActionBar().setSubtitle("Rajasthan");
        } else if ("KA".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="KA";
            getSupportActionBar().setSubtitle("Karnataka");
        }

        else if ("GJ".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="GJ";
            getSupportActionBar().setSubtitle("Gujarat");
        } else if ("AP".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="AP";
            getSupportActionBar().setSubtitle("Andhra Pradesh");
        } else if ("OR".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="OR";
            getSupportActionBar().setSubtitle("Odisha");
        } else if ("TG".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="TG";
            getSupportActionBar().setSubtitle("Telangana");
        } else if ("KL".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="KL";
            getSupportActionBar().setSubtitle("Kerala");
        } else if ("JH".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="JH";
            getSupportActionBar().setSubtitle("Jharkhand");
        } else if ("AS".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="AS";
            getSupportActionBar().setSubtitle("Assam");
        } else if ("PB".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="PB";
            getSupportActionBar().setSubtitle("Punjab");
        }


        else if ("CG".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="CG";
            getSupportActionBar().setSubtitle("Chhattisgarh");
        } else if ("HR".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="HR";
            getSupportActionBar().setSubtitle("Haryana");
        } else if ("DL".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="DL";
            getSupportActionBar().setSubtitle("Delhi");
        } else if ("JK".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="JK";
            getSupportActionBar().setSubtitle("Jammu and Kashmir");
        }


        else if ("UK".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="UK";
            getSupportActionBar().setSubtitle("Uttarakhand");
        } else if ("HP".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="HP";
            getSupportActionBar().setSubtitle("Himachal Pradesh");
        } else if ("TR".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="TR";
            getSupportActionBar().setSubtitle("Tripura");
        } else if ("ML".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="ML";
            getSupportActionBar().setSubtitle("Meghalaya");
        }

        else if ("MN".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="MN";
            getSupportActionBar().setSubtitle("Manipur");
        } else if ("NL".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="NL";
            getSupportActionBar().setSubtitle("Nagaland");
        } else if ("GA".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="GA";
            getSupportActionBar().setSubtitle("Goa");
        } else if ("AR".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="AR";
            getSupportActionBar().setSubtitle("Arunachal Pradesh");
        }

        else if ("PY".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="PY";
            getSupportActionBar().setSubtitle("Puducherry");
        } else if ("MZ".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="MZ";
            getSupportActionBar().setSubtitle("Mizoram");
        } else if ("CH".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="CH";
            getSupportActionBar().setSubtitle("Chandigarh");
        } else if ("SK".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="SK";
            getSupportActionBar().setSubtitle("Sikkim");
        }

        else if ("AN".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="AN";
            getSupportActionBar().setSubtitle("Andaman and Nicobar Islands");
        } else if ("DN".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="DN";
            getSupportActionBar().setSubtitle("Dadra and Nagar Haveli");
        } else if ("DD".equalsIgnoreCase(getIntent().getStringExtra("state"))) {
            stateName="DD";
            getSupportActionBar().setSubtitle("Daman and Diu");
        } else if ("LD".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="LD";
            System.out.println("getIntent() state " + getIntent().getStringExtra("state"));
            getSupportActionBar().setSubtitle("Lakshadweep");
        } else if ("LK".equalsIgnoreCase(getIntent().getStringExtra("state"))){
            stateName="LK";
            System.out.println("getIntent() state " + getIntent().getStringExtra("state"));
            getSupportActionBar().setSubtitle("Ladakh");
        }



        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_NEWS_ARTICLE);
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
                    if("A".equalsIgnoreCase(value.getStatus()) && stateName.equalsIgnoreCase(value.getStateShortName())) {
                        news.add(value);
                    }
                }
                    Collections.reverse(news);
                    NewsListAdapter noteListAdapter = new NewsListAdapter(news, activity);
                    recyclerView.setAdapter(noteListAdapter);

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


        recyclerView.addOnItemTouchListener(
                new RecyclerItemClickListener(getApplicationContext(), new RecyclerItemClickListener.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, int position) {
                        //Toast.makeText(getApplicationContext(), "ServiceProduct Clicked" + position, Toast.LENGTH_LONG).show();
                        //Glide.with(getApplicationContext()).load(uploads.get(position).getUrl()).into(R.id.imageView);
                        Intent intent = new Intent(getApplicationContext(), NewsDetailsActivity.class);
                        if(state!=null) {
                            intent.putExtra("news", stateNews.get(position));
                        } else {
                            intent.putExtra("news", news.get(position));
                        }
                        startActivity(intent);
                        // TODO Handle item click
                    }
                })
        );

        pref1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  statePreference1);
                startActivity(intent);
                finish();
            }
        });
        pref2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  statePreference2);
                startActivity(intent);
                finish();
            }
        });
        all.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "All");
                startActivity(intent);
                finish();
            }
        });
        mh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "MH");
                startActivity(intent);
                finish();
            }
        });


        mp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "MP");
                startActivity(intent);
                finish();
            }
        });

        up.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "UP");
                startActivity(intent);
                finish();
            }
        });
        wb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "WB");
                startActivity(intent);
                finish();
            }
        });

        tn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "TN");
                startActivity(intent);
                finish();
            }
        });
        rj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "RJ");
                startActivity(intent);
                finish();
            }
        });

        ka.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "KA");
                startActivity(intent);
                finish();
            }
        });
        gj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "GJ");
                startActivity(intent);
                finish();
            }
        });
        ap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "AP");
                startActivity(intent);
                finish();
            }
        });
        or.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "OR");
                startActivity(intent);
                finish();
            }
        });

        tg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "TG");
                startActivity(intent);
                finish();
            }
        });
        kl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "KL");
                startActivity(intent);
                finish();
            }
        });

        jh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "JH");
                startActivity(intent);
                finish();
            }
        });
        as.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "AS");
                startActivity(intent);
                finish();
            }
        });

        pb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "PB");
                startActivity(intent);
                finish();
            }
        });
        cg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "CG");
                startActivity(intent);
                finish();
            }
        });
        hr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "HR");
                startActivity(intent);
                finish();
            }
        });
        dl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "DL");
                startActivity(intent);
                finish();
            }
        });

        jk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "JK");
                startActivity(intent);
                finish();
            }
        });
        uk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "UK");
                startActivity(intent);
                finish();
            }
        });

        hp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "HP");
                startActivity(intent);
                finish();
            }
        });
        tr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "TR");
                startActivity(intent);
                finish();
            }
        });

        ml.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "ML");
                startActivity(intent);
                finish();
            }
        });
        mn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "MN");
                startActivity(intent);
                finish();
            }
        });
        nl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "NL");
                startActivity(intent);
                finish();
            }
        });
        ga.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "GA");
                startActivity(intent);
                finish();
            }
        });

        ar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "AR");
                startActivity(intent);
                finish();
            }
        });
        py.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "PY");
                startActivity(intent);
                finish();
            }
        });


        mz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "MZ");
                startActivity(intent);
                finish();
            }
        });

        ch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "CH");
                startActivity(intent);
                finish();
            }
        });
        sk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "SK");
                startActivity(intent);
                finish();
            }
        });
        an.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "AN");
                startActivity(intent);
                finish();
            }
        });
        dn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "DN");
                startActivity(intent);
                finish();
            }
        });

        dd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "DD");
                startActivity(intent);
                finish();
            }
        });
        ld.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "LD");
                startActivity(intent);
                finish();
            }
        });

        lk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                intent.putExtra("state",  "LK");
                startActivity(intent);
                finish();
            }
        });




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
        if (id == R.id.news) {

            if (firebaseAuth.getCurrentUser()!=null) {
                    Intent intent = new Intent(getApplicationContext(), AddNewsArticleActivity.class);
                    startActivity(intent);
                } else {



                AlertDialog.Builder alertDialog = new AlertDialog.Builder(NewsArticleListActivity.this);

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
    private String getStateDescription(String stateCode) {

        if ("UP".equalsIgnoreCase(stateCode)) {
            return "Uttar Pradesh";
        }
        if ("MH".equalsIgnoreCase(stateCode)) {
            return "Maharashtra";
        }
        if ("BH".equalsIgnoreCase(stateCode)) {
            return "Bihar";
        }
        if ("WB".equalsIgnoreCase(stateCode)) {
            return "West Bengal";
        }
        if ("MP".equalsIgnoreCase(stateCode)) {
            return "Madhya Pradesh";
        }
        if ("TN".equalsIgnoreCase(stateCode)) {
            return "Tamil Nadu";
        }
        if ("RJ".equalsIgnoreCase(stateCode)) {
            return "Rajasthan";
        }
        if ("KA".equalsIgnoreCase(stateCode)) {
            return "Karnataka";
        }
        if ("GJ".equalsIgnoreCase(stateCode)) {
            return "Gujarat";
        }
        if ("AP".equalsIgnoreCase(stateCode)) {
            return "Andhra Pradesh";
        }
        if ("OR".equalsIgnoreCase(stateCode)) {
            return "Odisha";
        }
        if ("TG".equalsIgnoreCase(stateCode)) {
            return "Telangana";
        }
        if ("KL".equalsIgnoreCase(stateCode)) {
            return "Kerala";
        }
        if ("JR".equalsIgnoreCase(stateCode)) {
            return "Jharkhand";
        }
        if ("AS".equalsIgnoreCase(stateCode)) {
            return "Assam";
        }
        if ("PB".equalsIgnoreCase(stateCode)) {
            return "Punjab";
        }

        if ("CG".equalsIgnoreCase(stateCode)) {
            return "Chhattisgarh";
        }
        if ("HR".equalsIgnoreCase(stateCode)) {
            return "Haryana";
        }
        if ("UK".equalsIgnoreCase(stateCode)) {
            return "Uttarakhand";
        }
        if ("HP".equalsIgnoreCase(stateCode)) {
            return "Himachal Pradesh";
        }
        if ("TR".equalsIgnoreCase(stateCode)) {
            return "Tripura";
        }
        if ("ML".equalsIgnoreCase(stateCode)) {
            return "Meghalaya";
        }
        if ("MN".equalsIgnoreCase(stateCode)) {
            return "Manipur";
        }
        if ("NL".equalsIgnoreCase(stateCode)) {
            return "Nagaland";
        }
        if ("GA".equalsIgnoreCase(stateCode)) {
            return "Goa";
        }
        if ("AR".equalsIgnoreCase(stateCode)) {
            return "Arunachal Pradesh";
        }
        if ("MZ".equalsIgnoreCase(stateCode)) {
            return "Mizoram";
        }
        if ("SK".equalsIgnoreCase(stateCode)) {
            return "Sikkim";
        }
        if ("DL".equalsIgnoreCase(stateCode)) {
            return "Delhi";
        }
        if ("JK".equalsIgnoreCase(stateCode)) {
            return "Jammu and Kashmir";
        }
        if ("PY".equalsIgnoreCase(stateCode)) {
            return "Puducherry";
        }
        if ("CH".equalsIgnoreCase(stateCode)) {
            return "Chandigarh";
        }

        if ("DH".equalsIgnoreCase(stateCode)) {
            return "Dadra and Nagar Haveli and Daman and Diu";
        }
        if ("AN".equalsIgnoreCase(stateCode)) {
            return "Andaman and Nicobar Islands";
        }
        if ("LK".equalsIgnoreCase(stateCode)) {
            return "Ladakh";
        }
        if ("LD".equalsIgnoreCase(stateCode)) {
            return "Lakshadweep";
        }

        return null;
    }
}
