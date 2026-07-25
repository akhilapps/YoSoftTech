package com.yosofttech.yosofttech.admin;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.MenuItem;
import android.webkit.WebView;
import android.widget.Toast;

import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.dao.NewsApprovalDao;
import com.yosofttech.yosofttech.model.News;

public class WorldNewsDetailsApprovalActivity extends AppCompatActivity {

    News news;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_webview_approval);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);


        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("News");
        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);
        navigation.setItemIconTintList(null);

        Bundle data = getIntent().getExtras();
        news = (News) data.getParcelable("news");

        WebView mywebview = (WebView) findViewById(R.id.webView);
        // mywebview.loadUrl("https://www.javatpoint.com/");
        mywebview.getSettings().setJavaScriptEnabled(true);
        mywebview.getSettings().setSupportZoom(true);
        mywebview.getSettings().setBuiltInZoomControls(true);
        mywebview.getSettings().setDisplayZoomControls(true);
        /*String data = "<html><body><h1>Hello, Javatpoint!</h1></body></html>";
        mywebview.loadData(data, "text/html", "UTF-8"); */

        mywebview.loadUrl(news.getUrl());
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            //Fragment fragment;
            switch (item.getItemId()) {
                case R.id.approve_as_document:
                    NewsApprovalDao newsApprovalDao = new NewsApprovalDao();
                    newsApprovalDao.approveWorldNews(news.getNewsId(),"A","D");
                    Toast.makeText(getApplicationContext(), "Approved!", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(WorldNewsDetailsApprovalActivity.this, WorldNewsListApprovalActivity.class);
                    startActivity(i);
                    finish();
                    return true;
                case R.id.reject:
                     newsApprovalDao = new NewsApprovalDao();
                    newsApprovalDao.approveWorldNews(news.getNewsId(),"R",null);
                    Toast.makeText(getApplicationContext(), "Rejected!", Toast.LENGTH_SHORT).show();
                    i = new Intent(WorldNewsDetailsApprovalActivity.this, WorldNewsListApprovalActivity.class);
                    startActivity(i);
                    finish();
                    return true;
                case R.id.approve_as_video:
                    newsApprovalDao = new NewsApprovalDao();
                    newsApprovalDao.approveWorldNews(news.getNewsId(),"A","V");
                    Toast.makeText(getApplicationContext(), "Approved!", Toast.LENGTH_SHORT).show();
                    i = new Intent(WorldNewsDetailsApprovalActivity.this, WorldNewsListApprovalActivity.class);
                    startActivity(i);
                    finish();
                    return true;
            }
            return false;
        }
    };

}
