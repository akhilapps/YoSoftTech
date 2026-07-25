package com.yosofttech.yosofttech.myprofile;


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

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.firebase.auth.FirebaseAuth;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.MyApplication;
import com.yosofttech.yosofttech.bookmark.BookMarkListActivity;
import com.yosofttech.yosofttech.link.LinkListActivity;
import com.yosofttech.yosofttech.login.LoginActivity;
import com.yosofttech.yosofttech.navigation.DataModel;
import com.yosofttech.yosofttech.navigation.DrawerItemCustomAdapter;


public class DisplayMyProfileActivity extends BaseActivity implements  GoogleApiClient.OnConnectionFailedListener {

    private String[] mNavigationDrawerItemTitles;
    private DrawerLayout mDrawerLayout;
    private ListView mDrawerList;
    Toolbar toolbar;
    private CharSequence mDrawerTitle;
    private CharSequence mTitle;
    private FirebaseAuth auth;
    androidx.appcompat.app.ActionBarDrawerToggle mDrawerToggle;
    private String admin,possessionType;
    GoogleApiClient mGoogleApiClient;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_navigation_profile);
        mTitle = mDrawerTitle =getTitle();
        mNavigationDrawerItemTitles= getResources().getStringArray(R.array.navigation_drawer_items_array);
        mDrawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        mDrawerList = (ListView) findViewById(R.id.left_drawer);
        setupToolbar();
        auth = FirebaseAuth.getInstance();

        SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        admin = sharedpreferences.getString("admin",null);
        possessionType = sharedpreferences.getString("possessionType",null);
        DataModel[] drawerItem;

            drawerItem = new DataModel[1];
            drawerItem[0] = new DataModel(R.mipmap.home, "Home");


        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setHomeButtonEnabled(true);

        //getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_action_sidelink);
        getSupportActionBar().setTitle("My Profile");

        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);
        navigation.setItemIconTintList(null);


        //getSupportActionBar().setIcon(R.drawable.ic_action_group_link_1);
         mGoogleApiClient = ((MyApplication) getApplication()).getGoogleApiClient(DisplayMyProfileActivity.this, this);

        DrawerItemCustomAdapter adapter = new DrawerItemCustomAdapter(this, R.layout.list_view_item_row, drawerItem);
        mDrawerList.setAdapter(adapter);
        mDrawerList.setOnItemClickListener(new DrawerItemClickListener());
        mDrawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        mDrawerLayout.setDrawerListener(mDrawerToggle);
        setupDrawerToggle();
        Fragment fragment = null;
        fragment = new MyProfileFragment();
        if (fragment != null) {
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.content_frame, fragment).commit();
            //mDrawerList.setItemChecked(position, true);
            ///mDrawerList.setSelection(position);
            //setTitle(mNavigationDrawerItemTitles[position]);
            mDrawerLayout.closeDrawer(mDrawerList);

        } else {
            Log.e("DisplaySellerServiceA", "Error in creating fragment");
        }
    }

    private class DrawerItemClickListener implements ListView.OnItemClickListener {

        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectItem(position);
        }

    }

    private void selectItem(int position) {

        Fragment fragment = null;
        switch (position) {
            case 0:
                //Go to Dash Board
                fragment = new MyProfileFragment();
                //Intent intent = new Intent(this, WelcomeMainActivity_SSO.class);
                //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
                //intent.putExtra("Message", "Order Successfully Created");
                //startActivity(intent);
                finish();
                break;
            case 1:
                /**
                 * My Order list Display
                 */
                fragment = new MyProfileFragment();
                //intent = new Intent(this, MyOrderListActivity.class);
                //startActivity(intent);
                finish();
                break;
            case 3:
                //Add Group Link
                fragment = new MyProfileFragment();
                //intent = new Intent(DisplayMyProfileActivity.this, VehicleActivity.class);
                //intent = new Intent(this, MyServiceListActivity.class);
                //startActivity(intent);
                finish();

                break;
            case 4:
                fragment = new MyProfileFragment();
                //intent = new Intent(this, MyProductListActivity.class);
                //startActivity(intent);
                finish();
                break;
            case 5:
                // Display Group Link
                fragment = new MyProfileFragment();
                //intent = new Intent(this, MyProductListActivity.class);
                //startActivity(intent);
                finish();
                break;

                case 6:
                //Display Service
                fragment = new MyProfileFragment();
                //intent = new Intent(this, GroupListPrivateActivity.class);
                //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
                //intent.putExtra("Message", "Order Successfully Created");
                //startActivity(intent);
                //fragment = new ServiceFragment();
                finish();
                break;
            case 8:
                //Display Call
                fragment = new MyProfileFragment();
                //intent = new Intent(DisplayMyProfileActivity.this, SettingActivity.class);
                //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
                //intent.putExtra("Message", "Order Successfully Created");
                //startActivity(intent);
                //fragment = new ServiceFragment();
                finish();
                break;
            case 9:
                //Display notice Board
                fragment = new MyProfileFragment();
                //intent = new Intent(DisplayMyProfileActivity.this, DisplayNoticeBoardActivity.class);
                //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
                //intent.putExtra("Message", "Order Successfully Created");
                //startActivity(intent);
                //fragment = new ServiceFragment();
                finish();
                break;
            case 10:
                //Display notice Board
                fragment = new MyProfileFragment();
                //intent = new Intent(DisplayMyProfileActivity.this, DisplayContactusActivity.class);
                //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
                //intent.putExtra("Message", "Order Successfully Created");
                //startActivity(intent);
                //fragment = new ServiceFragment();
                finish();
                break;

            case 11:
                auth = FirebaseAuth.getInstance();
                auth.signOut();
                fragment = new MyProfileFragment();
                //intent = new Intent(DisplayMyProfileActivity.this, LoginActivity_Single_Sign_in.class);
                //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
                //intent.putExtra("Message", "Order Successfully Created");
                //startActivity(intent);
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
            Log.e("DisplaySellerServic", "Error in creating fragment");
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
                ///intent.putExtra("order",order);
               // startActivity(intent);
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
        mDrawerToggle = new androidx.appcompat.app.ActionBarDrawerToggle(this,mDrawerLayout,toolbar,R.string.notice, R.string.notice);
        //This is necessary to change the icon of the Drawer Toggle upon state change.
        mDrawerToggle.syncState();
    }
    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        // An unresolvable error has occurred and Google APIs (including Sign-In) will not
        // be available.
        Log.d("", "onConnectionFailed:" + connectionResult);
    }

    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            //Fragment fragment;
            switch (item.getItemId()) {
                case R.id.menu_call:
                    Intent intent = new Intent(DisplayMyProfileActivity.this,EditProfileActivity.class);
                    startActivity(intent);
                    return true;
                case R.id.link:
                    intent = new Intent(getApplicationContext(), LinkListActivity.class);
                    startActivity(intent);
                    return true;
                case R.id.bookmark:
                    intent = new Intent(getApplicationContext(), BookMarkListActivity.class);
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
