package com.yosofttech.yosofttech.navigation;


import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import com.yosofttech.yosofttech.R;


public class MainActivity extends AppCompatActivity {

    private String[] mNavigationDrawerItemTitles;
    private DrawerLayout mDrawerLayout;
    private ListView mDrawerList;
    Toolbar toolbar;
    private CharSequence mDrawerTitle;
    private CharSequence mTitle;
    androidx.appcompat.app.ActionBarDrawerToggle mDrawerToggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_navigation);
        mTitle = mDrawerTitle = "State Links";
        mNavigationDrawerItemTitles= getResources().getStringArray(R.array.navigation_drawer_items_array);
        mDrawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        mDrawerList = (ListView) findViewById(R.id.left_drawer);
        setupToolbar();
        DataModel[] drawerItem = new DataModel[12];
        drawerItem[0] = new DataModel(R.drawable.ic_launcher_background, "Home");
        drawerItem[1] = new DataModel(R.drawable.ic_launcher_background, "Add State Link");
        drawerItem[2] = new DataModel(R.drawable.ic_launcher_background, "View State Links");
        drawerItem[3] = new DataModel(R.drawable.ic_launcher_background, "Help");
        drawerItem[4] = new DataModel(R.drawable.ic_launcher_background, "Contact us");
        drawerItem[5] = new DataModel(R.drawable.ic_launcher_background, ".....................");
        drawerItem[6] = new DataModel(R.drawable.ic_launcher_background, "Information");
        drawerItem[7] = new DataModel(R.drawable.ic_launcher_background, "Second Hand Mall");
        drawerItem[8] = new DataModel(R.drawable.ic_launcher_background, "Car Pool");
        drawerItem[9] = new DataModel(R.drawable.ic_launcher_background, "Notice Board");
        drawerItem[10] = new DataModel(R.drawable.ic_launcher_background, "Events");
        drawerItem[11] = new DataModel(R.drawable.ic_launcher_background, "Logout");

        //drawerItem[7] = new DataModel(R.drawable.ic_launcher, "Setting");
        //drawerItem[8] = new DataModel(R.drawable.ic_launcher, "Legal");

        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setHomeButtonEnabled(true);

        DrawerItemCustomAdapter adapter = new DrawerItemCustomAdapter(this, R.layout.list_view_item_row, drawerItem);
        mDrawerList.setAdapter(adapter);
        mDrawerList.setOnItemClickListener(new DrawerItemClickListener());
        mDrawerLayout = (DrawerLayout) findViewById(R.id.drawer_layout);
        mDrawerLayout.setDrawerListener(mDrawerToggle);
        setupDrawerToggle();

        Fragment fragment = null;
        fragment = new FixturesFragment();
        if (fragment != null) {
            FragmentManager fragmentManager = getSupportFragmentManager();
            fragmentManager.beginTransaction().replace(R.id.content_frame, fragment).commit();
            //mDrawerList.setItemChecked(position, true);
            ///mDrawerList.setSelection(position);
            //setTitle(mNavigationDrawerItemTitles[position]);
            mDrawerLayout.closeDrawer(mDrawerList);

        } else {
            Log.e("DisplaySellerS", "Error in creating fragment");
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
                fragment = new FixturesFragment();
                //Intent intent = new Intent(FlipCoinActivity.this, WelcomeMainActivity_SSO.class);
                //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
                //intent.putExtra("Message", "Order Successfully Created");
                //startActivity(intent);
                break;
            case 1:
                fragment = new FixturesFragment();
                //intent = new Intent(FlipCoinActivity.this, AddLinkActivity_new.class);
                //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
                //intent.putExtra("Message", "Order Successfully Created");
                //startActivity(intent);
                //fragment = new FixturesFragment();
                break;
            case 2:
                fragment = new FixturesFragment();
                //intent = new Intent(FlipCoinActivity.this, StateListActivity.class);
                //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
                //intent.putExtra("Message", "Order Successfully Created");
                //startActivity(intent);
                //fragment = new ServiceFragment();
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
            Log.e("DisplaySellerSe", "Error in creating fragment");
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (mDrawerToggle.onOptionsItemSelected(item)) {
            return true;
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

}
