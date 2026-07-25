package com.yosofttech.yosofttech.news;


import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import com.google.firebase.auth.FirebaseAuth;
import com.yosofttech.yosofttech.MainActivity;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.about.WebViewActivity;
import com.yosofttech.yosofttech.admin.NewsArticleListApprovalActivity;
import com.yosofttech.yosofttech.admin.NewsPaperApprovalListActivity;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.common.DrawerItem;
import com.yosofttech.yosofttech.india.AddStateActivity;
import com.yosofttech.yosofttech.breakingnews.AddBreakingNewsActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.navigation.DrawerItemCustomAdapter;


public class DisplayNewsCenterActivity extends BaseActivity {

    private String[] mNavigationDrawerItemTitles;
    private DrawerLayout mDrawerLayout;
    private ListView mDrawerList;
    Toolbar toolbar;
    private CharSequence mDrawerTitle;
    private CharSequence mTitle;
    private FirebaseAuth auth;
    private String admin;
    String currentNews;
    androidx.appcompat.app.ActionBarDrawerToggle mDrawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.display_new_activity);
        mTitle = mDrawerTitle = getTitle();
        auth = FirebaseAuth.getInstance();
        mNavigationDrawerItemTitles= getResources().getStringArray(R.array.navigation_drawer_items_array);
        mDrawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        mDrawerList = (ListView) findViewById(R.id.left_drawer);
        setupToolbar();


        SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        admin = sharedpreferences.getString("admin",null);
        String name = sharedpreferences.getString("name",null);
         currentNews = sharedpreferences.getString("CA",null);


        if (admin==null) {
            admin =getIntent().getStringExtra("admin");
        }
        System.out.println("admin mmm"+admin);
        System.out.println("adminsplgg"+getIntent().getStringExtra("admin"));
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setTitle("News Center");
        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);
        navigation.setItemIconTintList(null);


        //getSupportActionBar().setIcon(R.drawable.ic_action_info);
        DrawerItemCustomAdapter adapter = new DrawerItemCustomAdapter(this, R.layout.list_view_item_row, DrawerItem.getDrawerItemForIndia(admin));
        mDrawerList.setAdapter(adapter);
        mDrawerList.setOnItemClickListener(new DrawerItemClickListener());
        mDrawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        mDrawerLayout.setDrawerListener(mDrawerToggle);
        setupDrawerToggle();
        Fragment fragment = null;
        fragment = new DisplayNewsFragment();
        if (fragment != null) {
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.content_frame, fragment).commit();
            //mDrawerList.setItemChecked(position, true);
            ///mDrawerList.setSelection(position);
            //setTitle(mNavigationDrawerItemTitles[position]);
            mDrawerLayout.closeDrawer(mDrawerList);
        } else {
            Log.e("DisplaerServiceActivity", "Error in creating fragment");
        }

    }

    private class DrawerItemClickListener implements ListView.OnItemClickListener {

        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            if ("Y".equalsIgnoreCase(admin)) {
                selectItemAdmin(position);
            } else {
                selectItem(position);
            }
        }
    }

    private void selectItem(int position) {
        Log.d("position" , String.valueOf(position));
        Fragment fragment = null;
        switch (position) {
            case 0:
                //Home Page
                //fragment = new ServiceFragment();
                Intent intent = new Intent(this, MainActivity.class);
                intent.putExtra("admin" ,admin);
                startActivity(intent);
               break;
            case 1:
                addNewsPaper();
                break;
            case 2:
                addNewsArticle();
                break;
            default:
                break;
        }
        if (fragment != null) {
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.content_frame, fragment).commit();
            mDrawerList.setItemChecked(position, true);
            mDrawerList.setSelection(position);
            setTitle(mNavigationDrawerItemTitles[position]);
            mDrawerLayout.closeDrawer(mDrawerList);

        } else {
            Log.e("DisplaySellerceActivity", "Error in creating fragment");
        }
    }

    private void selectItemAdmin(int position) {
        Log.d("position" , String.valueOf(position));
        Fragment fragment = null;
        switch (position) {
            case 0:
                //Home
                Intent intent = new Intent(this, MainActivity.class);
                startActivity(intent);
                break;
            case 1:
                //Add State
                intent = new Intent(this, AddStateActivity.class);
                startActivity(intent);
                break;
            case 2:
                //Add news paper
                intent = new Intent(this, AddNewsPaperActivity.class);
                startActivity(intent);
                break;
            case 3:
                //Add news Article
                intent = new Intent(this, AddNewsArticleActivity.class);
                startActivity(intent);
                break;
            case 4:
                //add breaking news
                intent = new Intent(this, AddBreakingNewsActivity.class);
                startActivity(intent);
                break;

            case 5:
                //Add headline
                intent = new Intent(this, HeadLineNewsActivity.class);
                startActivity(intent);
                break;

            case 6:
                intent = new Intent(this, NewsPaperApprovalListActivity.class);
                startActivity(intent);
                break;

            case 7:
                intent = new Intent(this, NewsArticleListApprovalActivity.class);
                startActivity(intent);
                break;

            default:
                break;
        }
        if (fragment != null) {
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.content_frame, fragment).commit();
            mDrawerList.setItemChecked(position, true);
            mDrawerList.setSelection(position);
            setTitle(mNavigationDrawerItemTitles[position]);
            mDrawerLayout.closeDrawer(mDrawerList);

        } else {
            Log.e("DisplaySellerceActivity", "Error in creating fragment");
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (mDrawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        switch (item.getItemId()) {
            case R.id.home:
                //Intent intent = new Intent(this, WelcomeMainActivity_SSO.class);
                //startActivity(intent);
                finish();
                return (true);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void setTitle(CharSequence title) {
        mTitle = title;
        getSupportActionBar().setTitle(mTitle);
    }

    @Override
    protected void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        mDrawerToggle.syncState();
    }

    void setupToolbar(){
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowHomeEnabled(true);
    }

    void setupDrawerToggle(){
        mDrawerToggle = new androidx.appcompat.app.ActionBarDrawerToggle(this,mDrawerLayout,toolbar,R.string.app_name, R.string.app_name);
        //This is necessary to change the icon of the Drawer Toggle upon state change.
        mDrawerToggle.syncState();
    }
    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            //Fragment fragment;
            switch (item.getItemId()) {
                case R.id.current_news:
                    Intent intent = new Intent(getApplicationContext(), WebViewActivity.class);
                    intent.putExtra("url", currentNews);
                    startActivity(intent);
                    return true;
                case R.id.article:
                     intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                    startActivity(intent);
                    return true;
                case R.id.news:
                    intent = new Intent(getApplicationContext(), NewsPaperListActivity.class);
                    startActivity(intent);
                    return true;

            }
            return false;
        }
    };
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.home, menu);
        return true;
    }

    private void addNewsArticle() {

        if (auth.getCurrentUser()!=null) {
            Intent intent = new Intent(getApplicationContext(), AddNewsArticleActivity.class);
            startActivity(intent);
        } else {
            ShowAlert();
        }
        }

    private void addNewsPaper() {

        if (auth.getCurrentUser()!=null) {
            Intent intent = new Intent(getApplicationContext(), AddNewsPaperActivity.class);
            startActivity(intent);
        } else {
            ShowAlert();
        }
    }

        private void ShowAlert() {

            AlertDialog.Builder alertDialog = new AlertDialog.Builder(DisplayNewsCenterActivity.this);
            // Setting Dialog Title
            alertDialog.setTitle("Login Required..");
            // Setting Dialog Message
            alertDialog.setMessage("To post news article login is required. Continue Login");

            // Setting Icon to Dialog
            alertDialog.setIcon(R.mipmap.login);

            // Setting Positive "Yes" Button
            alertDialog.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int which) {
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
