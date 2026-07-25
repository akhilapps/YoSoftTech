package com.yosofttech.yosofttech.home1;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.Log;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;


import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.about.WebViewActivity;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.MyApplication;
import com.yosofttech.yosofttech.business.BusinessHomeActivity;
import com.yosofttech.yosofttech.customer.CustomerHomeActivity;
import com.yosofttech.yosofttech.guest.GuestHomeActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.login.NoAccessActivity;
import com.yosofttech.yosofttech.yosofttech.ContactUsActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import timber.log.Timber;

public class MainActivity extends BaseActivity implements GoogleApiClient.OnConnectionFailedListener,
        NavigationView.OnNavigationItemSelectedListener{

    BottomNavigationView navigation;
    Toolbar toolbar;
    Spinner spinner;
    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    String society = null;
    String societyId = null;
    String androidId=null,profileType,appAdmin,loggedInStatus;
    List<String> folderList = new ArrayList<>();
    private FirebaseAuth firebaseAuth;
    private GoogleApiClient mGoogleApiClient;
    String filterBy = "AZ";
    TextView toolbar_msg;
    String themeName;
    private BottomAppBar botAppBar;
    SharedPreferences sharedpreferences;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_yosofttech_app);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);
        FirebaseApp.initializeApp(this);
        //getHeadLines();
        //ForceUpdateChecker.with(this).onUpdateNeeded(this).check();


        toolbar = (Toolbar) findViewById(R.id.toolbar);
        TextView mTitle = (TextView) toolbar.findViewById(R.id.toolbar_title);
        TextView subtitle = (TextView) toolbar.findViewById(R.id.toolbar_right_subtitle);
        TextView toolbarModeMoon = (TextView) toolbar.findViewById(R.id.toolbar_mode_moon);
        TextView toolbarModeSun = (TextView) toolbar.findViewById(R.id.toolbar_mode_sun);
        mTitle.setText("YoSoftTech");
        toolbar.setTitle("");
        setSupportActionBar(toolbar);
        sharedpreferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        themeName = sharedpreferences.getString("ThemeName", "Default");
        // editor.
        society = sharedpreferences.getString("society", null);
        societyId = sharedpreferences.getString("societyId", null);
        androidId = sharedpreferences.getString("androidId", null);
        profileType = sharedpreferences.getString("profileType", null);
        appAdmin = sharedpreferences.getString("admin", null);
        loggedInStatus = sharedpreferences.getString("loggedInStatus", null);

        botAppBar = findViewById(R.id.bottom_app_bar);


        //  attach menu to your BottomAppBar
        botAppBar.replaceMenu(R.menu.bottom_app_bar_menu);

        botAppBar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() {
            @Override
            public boolean onMenuItemClick(MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.action_sync:
                        Toast.makeText(MainActivity.this, "Clicked sync menu item", Toast.LENGTH_SHORT).show();
                        return true;
                    case R.id.action_my_catalogue:
                        if(firebaseAuth.getCurrentUser()!=null && "Y".equalsIgnoreCase(appAdmin)) {
                            Intent intent = new Intent(getApplicationContext(), BusinessHomeActivity.class);
                            startActivity(intent);
                            /*Intent intent = new Intent(getApplicationContext(), PaypalMainActivity.class);
                            intent.putExtra("email",email);
                            startActivity(intent);*/
                        } else if (firebaseAuth.getCurrentUser()==null) {
                            Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                            startActivity(intent);
                        }
                        return true;
                }
                return false;
            }
        });


        FloatingActionButton fabCreateCatalogue = (FloatingActionButton) findViewById(R.id.fab_login);
        fabCreateCatalogue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (firebaseAuth.getCurrentUser() == null) {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                    startActivity(intent);
                }else {
                    if ("P".equalsIgnoreCase(loggedInStatus)) {
                        Intent intent = new Intent(getApplicationContext(), NoAccessActivity.class);
                        startActivity(intent);
                    } else if("A".equalsIgnoreCase(loggedInStatus) && "Y".equalsIgnoreCase(appAdmin)) {
                        Intent intent = new Intent(getApplicationContext(), CustomerHomeActivity.class);
                        startActivity(intent);
                    } else if("A".equalsIgnoreCase(loggedInStatus) && "G".equalsIgnoreCase(profileType)) {
                        Intent intent = new Intent(getApplicationContext(), GuestHomeActivity.class);
                        startActivity(intent);
                    }
                }
            }
        });





        Timber.d("themeNameTop" +  themeName);

        if (themeName.equalsIgnoreCase("NightMode")) {
            toolbarModeMoon.setVisibility(View.GONE);
            toolbarModeSun.setVisibility(View.VISIBLE);
        }  else  {
            toolbarModeSun.setVisibility(View.GONE);
            toolbarModeMoon.setVisibility(View.VISIBLE);
        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setItemIconTintList(null);

        View headerView = navigationView.getHeaderView(0);
        TextView navUsername = (TextView) headerView.findViewById(R.id.logged_in_user);
        navUsername.setText("Login as guest");


        firebaseAuth = FirebaseAuth.getInstance();

        //firebaseAuth.getCurrentUser().getPhoneNumber();

        if (firebaseAuth.getCurrentUser() != null) {
            if (firebaseAuth.getCurrentUser().getDisplayName() == null) {
                navUsername.setText("Login as " + firebaseAuth.getCurrentUser().getEmail());
            } else {
                navUsername.setText("Login as " + firebaseAuth.getCurrentUser().getDisplayName());
            }
            //navUsername.setText("Login as " + firebaseAuth.getCurrentUser().getPhoneNumber());


        }
        mGoogleApiClient = ((MyApplication) getApplication()).getGoogleApiClient(MainActivity.this, this);




        //facebookUsrId = sharedpreferences.getString("facebookUsrId", null);

        loadFragment(new Home1Fragment(), societyId, filterBy);


        navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(MenuItem menuItem) {
                int id = menuItem.getItemId();
                if (id == R.id.navigation_customer) {
                    if (firebaseAuth.getCurrentUser() == null) {
                        Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                        startActivity(intent);
                    }else {
                        if ("P".equalsIgnoreCase(loggedInStatus)) {
                            Intent intent = new Intent(getApplicationContext(), NoAccessActivity.class);
                            startActivity(intent);
                            return true;
                        } else {
                            Intent intent = new Intent(getApplicationContext(), CustomerHomeActivity.class);
                            startActivity(intent);
                            return true;
                        }
                    }

                } else if (id == R.id.navigation_emp) {
                    if (firebaseAuth.getCurrentUser() == null) {
                        Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                        startActivity(intent);
                    }else {
                        if ("P".equalsIgnoreCase(loggedInStatus)) {
                            Intent intent = new Intent(getApplicationContext(), NoAccessActivity.class);
                            startActivity(intent);
                            return true;
                        } else {
                            Intent intent = new Intent(getApplicationContext(), BusinessHomeActivity.class);
                            startActivity(intent);
                            return true;
                        }

                    }
                } /*else if (id == R.id.navigation_catalogue) {
                    Intent intent = new Intent(getApplicationContext(), MyCatalogueListActivity.class);
                    startActivity(intent);
                    return true;
                }*/
                return true;
            }
        });


        toolbarModeMoon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!"NightMode".equalsIgnoreCase(themeName)) {
                    AppCompatDelegate
                            .setDefaultNightMode(
                                    AppCompatDelegate
                                            .MODE_NIGHT_YES);
                    setTheme("NightMode");

                } else {
                    AppCompatDelegate
                            .setDefaultNightMode(
                                    AppCompatDelegate
                                            .MODE_NIGHT_NO);
                    setTheme("Default");

                }

            }
        });


        toolbarModeSun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!"NightMode".equalsIgnoreCase(themeName)) {
                    AppCompatDelegate
                            .setDefaultNightMode(
                                    AppCompatDelegate
                                            .MODE_NIGHT_YES);
                    setTheme("NightMode");
                } else {
                    AppCompatDelegate
                            .setDefaultNightMode(
                                    AppCompatDelegate
                                            .MODE_NIGHT_NO);
                    setTheme("Default");
                }

            }
        });





    }

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.about_yosofttech) {
            Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
            i.putExtra("url", "https://yosofttech.com/about_yosofttech.html");
            startActivity(i);
        } else if (id == R.id.nav_share) {
            shareApp();
        } else if (id == R.id.nav_update) {
            updateApp();
        } else if (id == R.id.nav_more) {
            moreApps();
        } else if (id == R.id.nav_contact) {
            Intent intent = new Intent(this, ContactUsActivity.class);
            startActivity(intent);
       /* }   else if (id == R.id.rate_us) {
                Intent intent = new Intent(this, com.yosofttech.foodieapp.rateusapi.MainActivity.class);
                startActivity(intent);*/
        } else if (id == R.id.terms) {
            Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
            i.putExtra("url", "file:///android_asset/Terms_Conditions.html");
            startActivity(i);
        }
        else if (id == R.id.privacy) {
            Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
            i.putExtra("url", "file:///android_asset/Privacy_Policy.html");
            startActivity(i);
       /* } else if (id == R.id.logout) {
            Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
            i.putExtra("url", "file:///android_asset/Privacy_Policy.html");
            startActivity(i);*/
        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    public void loadFragment(Fragment fragment, String societyId, String filterBy) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.frame_container, fragment);
        Bundle b = new Bundle();
        b.putString("societyId", societyId);
        b.putString("filterBy", filterBy);
        fragment.setArguments(b);
        transaction.commit();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        //getMenuInflater().inflate(R.menu.login, menu);
        if (firebaseAuth.getCurrentUser() != null) {
            menu.add(1, 1, 1, menuIconWithText(getResources().getDrawable(R.drawable.ic_baseline_login_24), "LogOut"));
        } else {
            menu.add(1, 1, 1, menuIconWithText(getResources().getDrawable(R.drawable.ic_baseline_login_24), "Login"));
        }
        menu.add(1, 2, 2, menuIconWithText(getResources().getDrawable(R.drawable.ic_share_black_24dp), "Share App"));
        return true;
    }

    private CharSequence menuIconWithText(Drawable r, String title) {

        r.setBounds(0, 0, r.getIntrinsicWidth(), r.getIntrinsicHeight());
        SpannableString sb = new SpannableString("    " + title);
        if("Login".equalsIgnoreCase(title)) {
            sb.setSpan(new ForegroundColorSpan(Color.BLACK), 0, 9, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        if("Logout".equalsIgnoreCase(title)) {
            sb.setSpan(new ForegroundColorSpan(Color.BLACK), 0, 10, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        if("Share App".equalsIgnoreCase(title)) {
            sb.setSpan(new ForegroundColorSpan(Color.BLACK), 0, 13, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        }
        ImageSpan imageSpan = new ImageSpan(r, ImageSpan.ALIGN_BOTTOM);
        sb.setSpan(imageSpan, 0, 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

        return sb;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        Intent intent = null;
        switch (item.getItemId()) {
            case 1:
                if (firebaseAuth.getCurrentUser() == null) {
                    intent = new Intent(this, LoginActivity_Single_Sign_in.class);
                    startActivity(intent);
                } else {
                    firebaseAuth.signOut();
                    Auth.GoogleSignInApi.signOut(mGoogleApiClient).setResultCallback(
                            new ResultCallback<Status>() {
                                @Override
                                public void onResult(Status status) {
                                    Intent i = new Intent(MainActivity.this, MainActivity.class);
                                    startActivity(i);
                                }
                            });

                   /* GraphRequest delPermRequest = new GraphRequest(AccessToken.getCurrentAccessToken(), "/"+ facebookUsrId+ "/permissions/", null, HttpMethod.DELETE, new GraphRequest.Callback() {
                        @Override
                        public void onCompleted(GraphResponse graphResponse) {
                            if(graphResponse!=null){
                                FacebookRequestError error =graphResponse.getError();
                                if(error!=null){
                                    Log.e("", error.toString());
                                }else {
                                    finish();
                                }
                            }
                        }
                    });
                    Log.d("","Executing revoke permissions with graph path" + delPermRequest.getGraphPath());
                    delPermRequest.executeAsync();*/

                }
                return (true);

            case 2:
                shareApp();
                return (true);

            /*case 3:
                if (firebaseAuth.getCurrentUser() == null) {
                    intent = new Intent(this, LoginActivity_Single_Sign_in.class);
                    intent.putExtra("action", "CA");
                    startActivity(intent);
                    finish();
                } else {
                    intent = new Intent(this, DisplayMyProfileActivity.class);
                    startActivity(intent);
                }
                return (true);
            case 13:
                if (firebaseAuth.getCurrentUser() == null) {
                    intent = new Intent(this, LoginActivity_Single_Sign_in.class);
                    intent.putExtra("action", "SA");
                    startActivity(intent);
                } else {
                    intent = new Intent(this, SellerWelcomeActivity.class);
                    //intent = new Intent(this, SubscriptionActivity.class);
                    startActivity(intent);
                }
                return (true);
            case 5:
                societyDialog();
                return (true);
            case 6:
                productPricing();
                return (true);
            case 7:
                intent = new Intent(getApplicationContext(), WebViewActivity.class);
                intent.putExtra("url", "file:///android_asset/Refund_Policy.html");
                startActivity(intent);
                return true;
            case 8:
                Intent i = new Intent(Intent.ACTION_SEND);
                try {
                    String url = "https://play.google.com/store/apps/details?id=com.yosofttech.foodieapp";
                    intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                } catch (Exception e){
                    e.printStackTrace();

                }
                return (true);
            case 9:
                if (firebaseAuth.getCurrentUser() == null) {
                    intent = new Intent(this, LoginActivity_Single_Sign_in.class);
                    startActivity(intent);
                    finish();
                } else {
                    intent = new Intent(getApplicationContext(), EventListActivity.class);
                    intent.putExtra("societyId", societyId);
                    startActivity(intent);
                }
                return true;
            case 10:
                if (firebaseAuth.getCurrentUser() == null) {
                    intent = new Intent(this, LoginActivity_Single_Sign_in.class);
                    startActivity(intent);
                    finish();
                } else {
                    intent = new Intent(getApplicationContext(), AddNotificationActivity.class);
                    intent.putExtra("societyId", societyId);
                    startActivity(intent);
                }
                return true;
            case 11:
                if (firebaseAuth.getCurrentUser() == null) {
                    intent = new Intent(this, LoginActivity_Single_Sign_in.class);
                    startActivity(intent);
                    finish();
                } else {
                    intent = new Intent(getApplicationContext(), AddContactActivity.class);
                    intent.putExtra("societyId", societyId);
                    startActivity(intent);
                }
                return true;

            case 12:
                if (firebaseAuth.getCurrentUser() == null) {
                    intent = new Intent(this, LoginActivity_Single_Sign_in.class);
                    startActivity(intent);
                    finish();
                } else {
                    intent = new Intent(getApplicationContext(), FoodVendorListShareActivity.class);
                    intent.putExtra("societyId", societyId);
                    startActivity(intent);
                }
                return true;*/



        }
        return super.onOptionsItemSelected(item);
    }





    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        // An unresolvable error has occurred and Google APIs (including Sign-In) will not
        // be available.
        Log.d("", "onConnectionFailed:" + connectionResult);
    }

    @Override
    public boolean onSupportNavigateUp() {
        Toast.makeText(getApplicationContext(), "Want to close this app", Toast.LENGTH_LONG).show();
        return true;
    }

    private void shareApp() {
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());
        verifyStoragePermissions(this);
        Bitmap bitmap = BitmapFactory.decodeResource(getResources(),R.mipmap.new_logo);
        try {
            Uri uri = getLocalBitmapUri(bitmap);
            ArrayList<Uri> imageUris = new ArrayList<Uri>();
            imageUris.add(uri); // Add your image URIs here
            //imageUris.add(uri);
            Intent shareIntent = new Intent();
            shareIntent.setAction(Intent.ACTION_SEND_MULTIPLE);
            //Add text and then Image URI
            String shareMessage = "\nHello,\n" +
                    "\n" + "Recommending YoSoftTech Mobile App to for Customers and Company Employees.\n\n";
            shareMessage = shareMessage + "https://play.google.com/store/apps/details?id=com.yosofttech.yosofttech";
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);
            shareIntent.putParcelableArrayListExtra(Intent.EXTRA_STREAM, imageUris);
            shareIntent.setType("image/*");
            shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(shareIntent);
        } catch (android.content.ActivityNotFoundException ex) {
            //ToastHelper.MakeShortText("Whatsapp have not been installed.");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }



    private void redirectStore(String updateUrl) {
        final Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(updateUrl));
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }

    @Override
    public void onBackPressed() {
    }

    private void updateApp() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        try {
            String url =
                    "https://play.google.com/store/apps/details?id=com.yosofttech.yosofttech";

            intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void moreApps() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        try {

            String url =
                    "https://play.google.com/store/apps/developer?id=YoSoftTech";
            intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
        } catch (Exception e){
            e.printStackTrace();

        }
    }

    public static void verifyStoragePermissions(Context context) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && context.checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions((Activity) context,
                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                    REQUEST_EXTERNAL_STORAGE);

        }
    }

    public Uri getLocalBitmapUri(Bitmap bmp) {
        Uri bmpUri = null;
        try {
            File file =  new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "share_image_" + System.currentTimeMillis() + ".png");
            FileOutputStream out = new FileOutputStream(file);
            bmp.compress(Bitmap.CompressFormat.PNG, 90, out);
            out.close();
            bmpUri = Uri.fromFile(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return bmpUri;
    }

    public void setTheme(String name) {
        // Create preference to store theme name
        SharedPreferences preferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString("ThemeName", name);
        editor.apply();
    }
}