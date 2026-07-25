package com.yosofttech.yosofttech;

import android.Manifest;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.navigation.NavigationView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.about.WebViewActivity;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.app.MyApplication;
import com.yosofttech.yosofttech.app.SplashScreen;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.login.RecyclerItemClickListener;
import com.yosofttech.yosofttech.model.Menu;
import com.yosofttech.yosofttech.model.State;
import com.yosofttech.yosofttech.model.Url;
import com.yosofttech.yosofttech.myprofile.DisplayMyProfileActivity;
import com.yosofttech.yosofttech.news.DisplayNewsCenterActivity;
import com.yosofttech.yosofttech.setup.DisplayISetupAndProjectSettingActivity;
import com.yosofttech.yosofttech.setup.SetupActivity;
import com.yosofttech.yosofttech.share.ShareAppActivity;
import com.yosofttech.yosofttech.welcome.Album;
import com.yosofttech.yosofttech.welcome.AlbumsAdapter;
import com.yosofttech.yosofttech.yosofttech.ContactUsActivity;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends BaseActivity implements  GoogleApiClient.OnConnectionFailedListener
        , NavigationView.OnNavigationItemSelectedListener {
    private static final int PERMISSIONS_REQUEST_PHONE_CALL = 100;
    public static final String MyPREFERENCES = "MyPrefs";
    private RecyclerView recyclerView;
    private AlbumsAdapter adapter;
    private List<Album> albumList;
    private ArrayList<String> product = new ArrayList<String>();
    String[] covers;
    int count;
    private FirebaseAuth auth;
    private TextView address1,societyName;
    private GoogleApiClient mGoogleApiClient;
    List<Menu> menus = new ArrayList<>();
    List<Url> urls = new ArrayList<>();
    String homeUrl,aboutUsUrl,productUrl,serviceUrl,jobUrl,currentUrl,helpUrl;
    String value=null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        auth = FirebaseAuth.getInstance();
        setContentView(R.layout.activity_yosofttech);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        /*BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);
        navigation.setItemIconTintList(null);
        //navigation.setLabelVisibilityMode(LabelVisibilityMode.LABEL_VISIBILITY_LABELED);

        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) navigation.getLayoutParams();
        layoutParams.setBehavior(new BottomNavigationBehavior());*/

        TextView login_name = (TextView) findViewById(R.id.login_name);
        societyName = (TextView) findViewById(R.id.society_name);
        //address1 = (TextView) findViewById(R.id.address);
        //address1.setSelected(true);

        final Button btnLogout = (Button) findViewById(R.id.btn_logout);
        if (auth.getCurrentUser()==null) {
            //btnLogout.setText("Log in");
            value="Login";
        }
        getHeadLines();
        /*Button favourite = (Button) findViewById(R.id.btn_favourite);

        Button search = (Button) findViewById(R.id.btn_search);*/

        setSupportActionBar(toolbar);

        mGoogleApiClient = ((MyApplication) getApplication()).getGoogleApiClient(MainActivity.this, this);

        initCollapsingToolbar();

        getSupportActionBar().setTitle("Yo! SoftTech");
        getSupportActionBar().setSubtitle("            Apps for everyone");

        if (auth.getCurrentUser()!=null) {
            if (auth.getCurrentUser().getDisplayName() == null) {
                login_name.setText("Hi, " + auth.getCurrentUser().getEmail());
            } else {
                login_name.setText("Hi, " + auth.getCurrentUser().getDisplayName());
            }
        }


        //mGoogleApiClient = ((MyApplication) getApplication()).getGoogleApiClient(WelcomeMainActivity_SSO.this, this);


        SharedPreferences sharedpreferences = getSharedPreferences(SplashScreen.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        homeUrl = sharedpreferences.getString("HM",null);
        aboutUsUrl = sharedpreferences.getString("AU",null);
        productUrl = sharedpreferences.getString("PD",null);
        serviceUrl = sharedpreferences.getString("SS",null);
        jobUrl = sharedpreferences.getString("JB",null);
        currentUrl = sharedpreferences.getString("CA",null);
        helpUrl = sharedpreferences.getString("HP",null);


        //Log.d("Admin", admin);
        //sellerAccount = sharedpreferences.getString("sellerAccount",null);
        //final String societyAccess = sharedpreferences.getString("societyAccess",null);
        //getLocationInfo(getLoginUserInfo().getSociety());
        recyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        albumList = new ArrayList<>();
        adapter = new AlbumsAdapter(this, albumList);

        RecyclerView.LayoutManager mLayoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(mLayoutManager);
        recyclerView.addItemDecoration(new GridSpacingItemDecoration(2, dpToPx(10), true));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        recyclerView.setAdapter(adapter);
        getMenu();
        //getUrl();


        try {
            //Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/xrbian-29b96.appspot.com/o/yobachelor%2Fcompany%20logos%2Fcenter_logo1.JPG?alt=media&token=541fcc6d-505a-401f-9aa2-40a6b6e7ccf8").into((ImageView) findViewById(R.id.backdrop));
            //Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/xrbian-29b96.appspot.com/o/yobachelor%2Fcompany%20logos%2Fupdated_Ette1.JPG?alt=media&token=333afbe0-cfe7-420d-a903-f14e02589734").into((ImageView) findViewById(R.id.backdrop));
            Glide.with(this).load("https://firebasestorage.googleapis.com/v0/b/xrbian-29b96.appspot.com/o/yobachelor%2Fcompany%20logos%2Fupdated_Ette2.JPG?alt=media&token=031201b2-d46b-4efe-8567-db01da457eee").into((ImageView) findViewById(R.id.backdrop));


        } catch (Exception e) {
            e.printStackTrace();
        }


        /*FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG)
                        .setAction("Action", null).show();
            }
        });*/


        recyclerView.addOnItemTouchListener(
                new RecyclerItemClickListener(getApplicationContext(), new RecyclerItemClickListener.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, int position) {
                        //Toast.makeText(getApplicationContext(), "State Clicked" + position, Toast.LENGTH_LONG).show();
                        Album cust = albumList.get(position);
                        //Glide.with(getApplicationContext()).load(uploads.get(position).getUrl()).into(R.id.imageView);
                        if (position == 0) {
                            //Products
                            //Intent intent = new Intent(getApplicationContext(), MainActivity_location.class);
                            //Intent intent = new Intent(getApplicationContext(), WebViewActivity.class);
                            //intent.putExtra("url", productUrl);
                            //startActivity(intent);
                        } else if (position == 1) {
                            //Services
                            Intent intent = new Intent(getApplicationContext(), WebViewActivity.class);
                            intent.putExtra("url", serviceUrl);
                            startActivity(intent);
                        }
                        else if (position == 2) {
                            //Food Services
                            Intent intent = new Intent(getApplicationContext(), DisplayNewsCenterActivity.class);
                            startActivity(intent);
                        } else if (position == 3) {
                            //Jobs
                            Intent intent = new Intent(getApplicationContext(), WebViewActivity.class);
                            //intent.putExtra("url", "https://yosofttech.com/hire.html");
                            intent.putExtra("url", jobUrl);
                            startActivity(intent);
                        } else if (position == 4) {
                            viewProfile();
                        } else if (position == 5) {
                            //Food Services
                            Intent intent = new Intent(getApplicationContext(), DisplayISetupAndProjectSettingActivity.class);
                            startActivity(intent);
                        }



                    }
                })
        );


        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setItemIconTintList(null);

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ("Login".equalsIgnoreCase(value)) {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                    startActivity(intent);
                    finish();
                } else {

                    Intent intent = null;
                    Auth.GoogleSignInApi.signOut(mGoogleApiClient).setResultCallback(
                            new ResultCallback<Status>() {
                                @Override
                                public void onResult(Status status) {
                                    Intent i = new Intent(MainActivity.this, MainActivity.class);
                                    startActivity(i);
                                    finish();
                                }
                            });
                        auth.signOut();
                        SharedPreferences settings = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
                        settings.edit().clear().commit();
                        btnLogout.setText("Log in");
                        value="Login";
                }
            }
                                     }
        );

    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    /*@Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }*/

    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {
        // Handle navigation view item clicks here.
        int id = item.getItemId();

        if (id == R.id.about_yosofttech) {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("url", aboutUsUrl);
            startActivity(intent);

        } else if (id == R.id.nav_share) {
            Intent intent = new Intent(this,ShareAppActivity.class);
            startActivity(intent);
        } else if (id == R.id.nav_contact) {
            Intent intent = new Intent(this, ContactUsActivity.class);
            startActivity(intent);
        } else if (id == R.id.terms) {
            Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
            i.putExtra("url", "file:///android_asset/Terms_Conditions.html");
            startActivity(i);
        }
        else if (id == R.id.privacy) {
            Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
            i.putExtra("url", "file:///android_asset/Privacy_Policy.html");
            startActivity(i);
        }

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }

    /**
     * Initializing collapsing toolbar
     * Will show and hide the toolbar title on scroll
     */
    private void initCollapsingToolbar() {
        final CollapsingToolbarLayout collapsingToolbar =
                (CollapsingToolbarLayout) findViewById(R.id.collapsing_toolbar);
        collapsingToolbar.setTitle(" ");
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(R.id.appbar);
        appBarLayout.setExpanded(true);

        // hiding & showing the title when toolbar expanded & collapsed
        appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() {
            boolean isShow = false;
            int scrollRange = -1;

            @Override
            public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
                if (scrollRange == -1) {
                    scrollRange = appBarLayout.getTotalScrollRange();
                }
                if (scrollRange + verticalOffset == 0) {
                    collapsingToolbar.setTitle(getString(R.string.app_name));
                    isShow = true;
                } else if (isShow) {
                    collapsingToolbar.setTitle(" ");
                    isShow = false;
                }
            }
        });
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        // An unresolvable error has occurred and Google APIs (including Sign-In) will not
        // be available.
        Log.d("", "onConnectionFailed:" + connectionResult);
    }

    /**
     * RecyclerView item decoration - give equal margin around grid item
     */
    public class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

        private int spanCount;
        private int spacing;
        private boolean includeEdge;

        public GridSpacingItemDecoration(int spanCount, int spacing, boolean includeEdge) {
            this.spanCount = spanCount;
            this.spacing = spacing;
            this.includeEdge = includeEdge;
        }

        @Override
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            int position = parent.getChildAdapterPosition(view); // item position
            int column = position % spanCount; // item column

            if (includeEdge) {
                outRect.left = spacing - column * spacing / spanCount; // spacing - column * ((1f / spanCount) * spacing)
                outRect.right = (column + 1) * spacing / spanCount; // (column + 1) * ((1f / spanCount) * spacing)

                if (position < spanCount) { // top edge
                    outRect.top = spacing;
                }
                outRect.bottom = spacing; // item bottom
            } else {
                outRect.left = column * spacing / spanCount; // column * ((1f / spanCount) * spacing)
                outRect.right = spacing - (column + 1) * spacing / spanCount; // spacing - (column + 1) * ((1f /    spanCount) * spacing)
                if (position >= spanCount) {
                    outRect.top = spacing; // item top
                }
            }
        }
    }

    /**
     * Converting dp to pixel
     */
    private int dpToPx(int dp) {
        Resources r = getResources();
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, r.getDisplayMetrics()));
    }


    public ArrayList prepareMenu(List<Menu> menus) {
        for (Menu menu : menus) {
            Album a = new Album(menu.getName(), 0, menu.getImageId());
            albumList.add(a);

        }
        adapter.notifyDataSetChanged();
        count = product.size();
        return product;
    }

    /**
     * Adding few albums for testing
     */





    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            //Fragment fragment;
            switch (item.getItemId()) {
                case R.id.about:
                    Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
                    i.putExtra("url", aboutUsUrl);
                    startActivity(i);
                    return true;
                case R.id.symptoms:
                    PackageManager packageManager = getPackageManager();
                     i = new Intent(Intent.ACTION_VIEW);
                    try {
                        String url = "https://api.whatsapp.com/send?phone=+91"+ "7448120418" +"&text=" + URLEncoder.encode("Hello", "UTF-8");
                        i.setPackage("com.whatsapp");
                        i.setData(Uri.parse(url));
                        if (i.resolveActivity(packageManager) != null) {
                            startActivity(i);
                        }
                    } catch (Exception e){
                        e.printStackTrace();
                    }
                    return true;
                case R.id.precautions:
                    Intent email = new Intent(Intent.ACTION_SEND);
                    email.putExtra(Intent.EXTRA_EMAIL, new String[]{ "manager@yosofttech.com"});
                    email.putExtra(Intent.EXTRA_SUBJECT, "");
                    email.putExtra(Intent.EXTRA_TEXT, "");
                    //need this to prompts email client only
                    email.setType("message/rfc822");
                    startActivity(Intent.createChooser(email, "Choose an Email client :"));
                    return true;
                case R.id.myth:
                     i = new Intent(getApplicationContext(), WebViewActivity.class);
                    i.putExtra("url", "https://google.com");
                    startActivity(i);
                    return true;
                case R.id.call:
                    call("+917448120418");
                    return true;
                case R.id.action_play_next:

                    return true;
            }
            return false;
        }
    };

    private void call(String mobile) {
        // Check the SDK version and whether the permission is already granted or not.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.CALL_PHONE}, PERMISSIONS_REQUEST_PHONE_CALL);
        } else {
            //Open call function
            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:" + mobile));
            startActivity(intent);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions,
                                           int[] grantResults) {
        if (requestCode == PERMISSIONS_REQUEST_PHONE_CALL) {
            if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission is granted
                call("+917448120418");
            } else {
                Toast.makeText(this, "Sorry!!! Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void getHeadLines() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference(Constants.STORAGE_PATH_INDIA_STATE_NEWS_HEAD_LINE);
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                Log.i("dataSnapshot", dataSnapshot.toString());
                for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                    Log.i("dataSnapshot1", dataSnapshot1.toString());
                    State value = dataSnapshot1.getValue(State.class);
                    //address1.setText(value.getName() + " . " + value.getDesc() + " . Click to know more..");
                    //address1.setSelected(true);
                }
                //productList.add(notes.get(0).getName());

            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
    }

    private void getMenu() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference(Constants.STORAGE_PATH_MAIN_MENU);
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                Log.i("dataSnapshot", dataSnapshot.toString());
                for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                    Log.i("dataSnapshot1", dataSnapshot1.toString());
                    Menu value = dataSnapshot1.getValue(Menu.class);
                    menus.add(value);
                    //address1.setSelected(true);
                }
                prepareMenu(menus);

            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
    }

    /*private void getUrl() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_COMPANY_URL);
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                Log.i("dataSnapshot", dataSnapshot.toString());
                for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                    Log.i("dataSnapshot1", dataSnapshot1.toString());
                    Url value = dataSnapshot1.getValue(Url.class);
                    urls.add(value);
                }
                //prepareMenu(menus);

            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
    }*/

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.setting, menu);
        return true;
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case R.id.setting:
                isValidLogin();
                return (true);
            case R.id.help:
                Intent intent = new Intent(this, WebViewActivity.class);
                intent.putExtra("url", helpUrl);
                startActivity(intent);
                return true;
        }
        return super.onOptionsItemSelected(item);
    }


    private void isValidLogin() {
        if (auth.getCurrentUser() != null) {
            Intent intent = new Intent(getApplicationContext(), SetupActivity.class);
            startActivity(intent);
        } else {
            alert();
        }
    }

    private void viewProfile() {
        if (auth.getCurrentUser() != null) {
            Intent intent = new Intent(getApplicationContext(), DisplayMyProfileActivity.class);
            startActivity(intent);
        } else {
            alert();
        }
    }
}
