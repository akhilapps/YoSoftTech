package com.yosofttech.yosofttech.news;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.WebView;
import android.widget.Toast;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.dao.NewsDao;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.model.News;

public class NewsDetailsActivity extends AppCompatActivity {
    private FirebaseAuth firebaseAuth;
    News news;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_webview);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        FirebaseApp.initializeApp(this);
        firebaseAuth = FirebaseAuth.getInstance();

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("News");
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

    private void showInterstitial() {

    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.news_share, menu);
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
            try {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Yo SoftTech");
                String shareMessage = "\n" + news.getUrl() + "\n";

                shareMessage = shareMessage + "\n" + "Hello, I found this news important to share with you." + "";
                shareMessage = shareMessage + "\n" + "Install this app for more information and updates." + "\n";

                shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=com.yosofttech.yosofttech";
                shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
                startActivity(Intent.createChooser(shareIntent, "choose one"));
            } catch (Exception e) {
                //e.toString();
            }
        }
            if (id == R.id.bookmark) {

                if (firebaseAuth.getCurrentUser()!=null) {
                    NewsDao newsDao = new NewsDao();
                    newsDao.addBookMark(news);
                    Toast.makeText(this, "Book Mark Added", Toast.LENGTH_SHORT).show();
                } else {
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(NewsDetailsActivity.this);
                    // Setting Dialog Title
                    alertDialog.setTitle("Login Required..");
                    // Setting Dialog Message
                    alertDialog.setMessage("To save bookmark login is required. Continue login");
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


        }
        return super.onOptionsItemSelected(item);
    }
}
