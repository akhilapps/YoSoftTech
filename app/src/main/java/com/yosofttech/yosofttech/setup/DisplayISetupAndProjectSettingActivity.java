package com.yosofttech.yosofttech.setup;


import android.content.Context;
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
import com.yosofttech.yosofttech.admin.NewsArticleListApprovalActivity;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.common.DrawerItem;
import com.yosofttech.yosofttech.hospital.HospitalListActivity;
import com.yosofttech.yosofttech.news.DisplayNewsFragment;
import com.yosofttech.yosofttech.india.UpdateStateCasesActivity;
import com.yosofttech.yosofttech.breakingnews.AddBreakingNewsActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.navigation.DrawerItemCustomAdapter;
import com.yosofttech.yosofttech.news.AddNewsArticleActivity;
import com.yosofttech.yosofttech.news.HeadLineNewsActivity;
import com.yosofttech.yosofttech.news.NewsArticleListActivity;


public class DisplayISetupAndProjectSettingActivity extends BaseActivity {

    private String[] mNavigationDrawerItemTitles;
    private DrawerLayout mDrawerLayout;
    private ListView mDrawerList;
    Toolbar toolbar;
    private CharSequence mDrawerTitle;
    private CharSequence mTitle;
    private FirebaseAuth auth;
    private String admin;
    androidx.appcompat.app.ActionBarDrawerToggle mDrawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.display_project_setting_activity);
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
        System.out.println("adminadminadminadmin"+admin);

        if (admin==null) {
            admin =getIntent().getStringExtra("admin");
        }
        System.out.println("admin mmm"+admin);
        System.out.println("adminsplgg"+getIntent().getStringExtra("admin"));
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setHomeButtonEnabled(true);
        getSupportActionBar().setTitle("Coronavirus (COVID-19)");
        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);
        navigation.setItemIconTintList(null);


        //getSupportActionBar().setIcon(R.drawable.ic_action_info);
        DrawerItemCustomAdapter adapter = new DrawerItemCustomAdapter(this, R.layout.list_view_item_row, DrawerItem.getDrawerItemSetting(admin));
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
                //View All Food Service
                //fragment = new ServiceFragment();
                intent = new Intent(this, AddNewsArticleActivity.class);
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

    private void selectItemAdmin(int position) {
        Log.d("position" , String.valueOf(position));
        Fragment fragment = null;
        switch (position) {
            case 0:
                //Home Page
                //fragment = new ServiceFragment();
                Intent intent = new Intent(this, MainActivity.class);
                startActivity(intent);
                break;
            case 1:
                //View All Food Service
                //fragment = new ServiceFragment();
                intent = new Intent(this, SetupActivity.class);
                startActivity(intent);
                break;
            case 2:
                //View All Food Service
                //fragment = new ServiceFragment();
                intent = new Intent(this, UpdateStateCasesActivity.class);
                startActivity(intent);
                break;
            case 3:
                intent = new Intent(this, AddNewsArticleActivity.class);
                startActivity(intent);
                break;
            case 4:
                intent = new Intent(this, AddBreakingNewsActivity.class);
                startActivity(intent);
                break;

            case 5:
                intent = new Intent(this, HeadLineNewsActivity.class);
                startActivity(intent);
                break;

            case 6:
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
               /* case R.id.state_wise:
                    //Intent intent = new Intent(getApplicationContext(), StateListActivity.class);
                    //startActivity(intent);
                    return true;*/
                case R.id.hospital_list:
                    Intent intent = new Intent(getApplicationContext(), HospitalListActivity.class);
                    startActivity(intent);
                    return true;
                case R.id.news:
                    intent = new Intent(getApplicationContext(), NewsArticleListActivity.class);
                    startActivity(intent);
                    return true;

            }
            return false;
        }
    };
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        //getMenuInflater().inflate(R.menu.home, menu);
        return true;
    }
}
