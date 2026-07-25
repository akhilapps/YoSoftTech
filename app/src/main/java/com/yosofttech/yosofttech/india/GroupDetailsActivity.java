package com.yosofttech.yosofttech.india;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.RatingBar;
import android.widget.RatingBar.OnRatingBarChangeListener;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.database.DatabaseReference;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.model.State;


/**
 * Created by AKHILESHAkhil on 15-12-2017.
 */

public class GroupDetailsActivity extends BaseActivity {

    private static final int PERMISSIONS_REQUEST_PHONE_CALL = 100;
    private static String[] PERMISSIONS_PHONECALL = {Manifest.permission.CALL_PHONE};
    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static String[] PERMISSIONS_STORAGE = {
            Manifest.permission.ACCESS_FINE_LOCATION};
    // GPSTracker class
    String mobile,serviceId;
    private RatingBar ratingBar;
    private TextView txtRatingValue;
    private String approval,vendorId;
    String name,online,serviceName;
    String longitude,latitude;
    String mobile1;
    State group;
    private DatabaseReference mDatabase;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.group_detail_layout);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);
        //set the back (up) button
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //verifyStoragePermissions(this);
        //find all our view components
        TextView inputProductName = (TextView) findViewById(R.id.product_name);
        TextView inputProductDetails = (TextView) findViewById(R.id.product_details);
        TextView inputPrice = (TextView) findViewById(R.id.price);
        TextView inputOfferPrice = (TextView) findViewById(R.id.offer_price);
        TextView inputExp = (TextView) findViewById(R.id.exp);
        Button viewJobDetailsBtn = (Button) findViewById(R.id.btn_view_job_details);
        Button downloadJobDetailsBtn = (Button) findViewById(R.id.btn_download_job_details);

        BottomNavigationView navigation = (BottomNavigationView) findViewById(R.id.navigation);
        navigation.setOnNavigationItemSelectedListener(mOnNavigationItemSelectedListener);
        navigation.setItemIconTintList(null);
        //collect our intent and populate our layout
        Intent intent = getIntent();

        Bundle data = getIntent().getExtras();
        group = (State) data.getParcelable("group");
        String image = group.getImageId();
        if (image != null) {
            /*FirebaseStorage storage = FirebaseStorage.getInstance();
            StorageReference storageRef = storage.getReferenceFromUrl(image);

            try {
                final File localFile = File.createTempFile("images", "jpg");
                storageRef.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                        Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                        //imageView.setImageBitmap(bitmap);

                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception exception) {
                    }
                });
            } catch (IOException e) {

                e.printStackTrace();
            }*/
        }
        inputProductName.setText(group.getName());
        //inputProductDetails.setText(group.getDesc());
        inputPrice.setText(group.getCreatedDate());

        viewJobDetailsBtn.setVisibility(View.INVISIBLE);
        viewJobDetailsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d("jobOpening.getImageId()" ,group.getImageId());
                //Intent intent = new Intent(getApplicationContext(), WebViewCareerActivity.class);
                //intent.putExtra("url", group.getImageId());
                //intent.putExtra("whatsapp", Constants.STATUS_NO);
                //startActivity(intent);
            }
        });
        downloadJobDetailsBtn.setVisibility(View.INVISIBLE);
        /*downloadJobDetailsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                DownloadManager downloadManager = (DownloadManager)getSystemService(Context.DOWNLOAD_SERVICE);
                Uri uri = Uri.parse(jobOpening.getImageId());
                DownloadManager.Request request = new DownloadManager.Request(uri);
                request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);
                request.setTitle(jobOpening.getPositionTitle());
                Long reference = downloadManager.enqueue(request);
            }
        });*/
    }

    private BottomNavigationView.OnNavigationItemSelectedListener mOnNavigationItemSelectedListener
            = new BottomNavigationView.OnNavigationItemSelectedListener() {

        @Override
        public boolean onNavigationItemSelected(@NonNull MenuItem item) {
            //Fragment fragment;
            switch (item.getItemId()) {
                case R.id.home:
                    //Intent intent = new Intent(getApplicationContext(), ApplyJobServiceActivity.class);
                    //intent.putExtra("Message", "Product Request has been approved");
                    //intent.putExtra("whatsapp", Constants.STATUS_NO);
                   //startActivity(intent);
                    return true;
                case R.id.symptoms:
                    //Intent intent = new Intent(getApplicationContext(), FixtureListActivity.class);
                    //intent.putExtra("groupId", group.getGroupId());
                    //startActivity(intent);

                    return true;
                case R.id.myth:
                    // intent = new Intent(getApplicationContext(), CreateTeamActivity.class);
                   // intent.putExtra("groupId", group.getGroupId());
                   // startActivity(intent);
                    return true;
                case R.id.call:
                    //intent = new Intent(getApplicationContext(), GroupTeamListActivity.class);
                   // intent.putExtra("groupId", group.getGroupId());
                   // startActivity(intent);
                    return true;

            }
            return false;
        }
    };

    public void addListenerOnRatingBar() {

        /*ratingBar = (RatingBar) findViewById(R.id.ratingBar);
        txtRatingValue = (TextView) findViewById(R.id.txtRatingValue);*/

        //if rating value is changed,
        //display the current rating value in the result (textview) automatically
        ratingBar.setOnRatingBarChangeListener(new OnRatingBarChangeListener() {
            public void onRatingChanged(RatingBar ratingBar, float rating,
                                        boolean fromUser) {
                txtRatingValue.setText(String.valueOf(rating));
            }
        });
    }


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
                call(mobile);
            } else {
                Toast.makeText(this, "Sorry!!! Permission Denied", Toast.LENGTH_SHORT).show();
            }
        }
    }



    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        if (Constants.STATUS_YES.equalsIgnoreCase(online)) {
            MenuInflater menuInflater = getMenuInflater();
            //menuInflater.inflate(R.menu.online_shop, menu);
    }

        return true;
    }

    /**
     * Complaint Handling for Individual menu item selected
     * Identify single menu item by it's id
     * */
    @Override
    public boolean onOptionsItemSelected(MenuItem item)
    {
        switch (item.getItemId()) {
            case R.id.action_add_favourite:
               // Intent intent = new Intent(getApplicationContext(), DisplayOnlineProductsActivity.class);
                //intent.putExtra("shopName", serviceName);
                //intent.putExtra("serviceId", serviceId);
               // startActivity(intent);
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}

