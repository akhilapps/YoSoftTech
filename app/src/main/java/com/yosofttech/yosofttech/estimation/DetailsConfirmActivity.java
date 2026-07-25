package com.yosofttech.yosofttech.estimation;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.Manifest;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.webkit.MimeTypeMap;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.business.CatalogueModel;
import com.yosofttech.yosofttech.business.EditCatalogueActivity;
import com.yosofttech.yosofttech.common.Confirm;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import timber.log.Timber;


public class DetailsConfirmActivity extends BaseActivity  {


    private static final String TAG = DetailsConfirmActivity.class.getSimpleName();

    //firebase objects
    private StorageReference storageReference;
    private DatabaseReference mDatabase;
    private EstimationModel estimationModel;
    private Uri filePath=null;
    private FirebaseAuth firebaseAuth;
    private String name,mobile;
    Button btnSubmit;
    EditText txtRequirement;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.estimation_details_activity);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);

        overridePendingTransition(R.animator.lefttorigthin,R.animator.lefttorightout);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        TextView mTitle = (TextView) toolbar.findViewById(R.id.toolbar_title);
        TextView subtitle = (TextView) toolbar.findViewById(R.id.toolbar_right_subtitle);
        TextView amount = (TextView) toolbar.findViewById(R.id.toolbar_amount);
        firebaseAuth = FirebaseAuth.getInstance();
         btnSubmit = (Button) findViewById(R.id.btn_submit);
         txtRequirement = (EditText) findViewById(R.id.txt_requirement);
        String action = getIntent().getStringExtra("action");
        if("SD".equalsIgnoreCase(action)) {
            btnSubmit.setVisibility(View.GONE);
        }

        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Estimation Summary");

        SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        name = sharedpreferences.getString("name", "Guest");
        mobile = sharedpreferences.getString("mobile", "Guest");

        Bundle data = getIntent().getExtras();
        estimationModel = (EstimationModel) data.getParcelable("estimationModel");

        amount.setText("$" + String.valueOf(estimationModel.getTotalAmount()));

        LinearLayout login = (LinearLayout) findViewById(R.id.login);
        LinearLayout login1 = (LinearLayout) findViewById(R.id.login1);
        LinearLayout login2 = (LinearLayout) findViewById(R.id.login2);
        LinearLayout login3 = (LinearLayout) findViewById(R.id.login3);

        LinearLayout design = (LinearLayout) findViewById(R.id.design);
        LinearLayout design1 = (LinearLayout) findViewById(R.id.design1);
        LinearLayout design2 = (LinearLayout) findViewById(R.id.design2);
        LinearLayout design3 = (LinearLayout) findViewById(R.id.design3);

        LinearLayout thirdParty = (LinearLayout) findViewById(R.id.third_party);
        LinearLayout thirdParty1 = (LinearLayout) findViewById(R.id.third_party1);
        LinearLayout thirdParty2 = (LinearLayout) findViewById(R.id.third_party2);
        LinearLayout thirdParty3 = (LinearLayout) findViewById(R.id.third_party3);

        LinearLayout database = (LinearLayout) findViewById(R.id.database);
        LinearLayout database1 = (LinearLayout) findViewById(R.id.database1);
        LinearLayout database2 = (LinearLayout) findViewById(R.id.database2);
        LinearLayout database3 = (LinearLayout) findViewById(R.id.database3);

        LinearLayout notification = (LinearLayout) findViewById(R.id.notification);
        LinearLayout notification1 = (LinearLayout) findViewById(R.id.notification1);
        LinearLayout notification2 = (LinearLayout) findViewById(R.id.notification2);
        LinearLayout notification3 = (LinearLayout) findViewById(R.id.notification3);

        LinearLayout sms = (LinearLayout) findViewById(R.id.sms);
        LinearLayout sms1 = (LinearLayout) findViewById(R.id.sms1);
        LinearLayout sms2 = (LinearLayout) findViewById(R.id.sms2);
        LinearLayout sms3 = (LinearLayout) findViewById(R.id.sms3);

        LinearLayout inapp = (LinearLayout) findViewById(R.id.inapp);
        LinearLayout inapp1 = (LinearLayout) findViewById(R.id.inapp1);
        LinearLayout inapp2 = (LinearLayout) findViewById(R.id.inapp2);
        LinearLayout inapp3 = (LinearLayout) findViewById(R.id.inapp3);

        LinearLayout ads = (LinearLayout) findViewById(R.id.ads);
        LinearLayout ads1 = (LinearLayout) findViewById(R.id.ads1);
        LinearLayout ads2 = (LinearLayout) findViewById(R.id.ads2);
        LinearLayout ads3 = (LinearLayout) findViewById(R.id.ads3);

        Timber.d("estimationModel" + estimationModel);

        if("N".equalsIgnoreCase(estimationModel.getLogin1())
                && "N".equalsIgnoreCase(estimationModel.getLogin2())
                && "N".equalsIgnoreCase(estimationModel.getLogin3())) {
            login.setVisibility(View.GONE);
        } else {

            if("N".equalsIgnoreCase(estimationModel.getLogin1())) {
                login1.setVisibility(View.GONE);
            }
            if("N".equalsIgnoreCase(estimationModel.getLogin2())) {
                login2.setVisibility(View.GONE);
            }
            if("N".equalsIgnoreCase(estimationModel.getLogin3())) {
                login3.setVisibility(View.GONE);
            }
        }
        if("N".equalsIgnoreCase(estimationModel.getDesign1())
                && "N".equalsIgnoreCase(estimationModel.getDesign2())
                && "N".equalsIgnoreCase(estimationModel.getDesign3())) {
            design.setVisibility(View.GONE);
        } else {

            if ("N".equalsIgnoreCase(estimationModel.getDesign1())) {
                design1.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getDesign2())) {
                design2.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getDesign3())) {
                design3.setVisibility(View.GONE);
            }
        }

        if("N".equalsIgnoreCase(estimationModel.getThirdParty1())
                && "N".equalsIgnoreCase(estimationModel.getThirdParty2())
                && "N".equalsIgnoreCase(estimationModel.getThirdParty3())) {
            thirdParty.setVisibility(View.GONE);
        } else {

            if ("N".equalsIgnoreCase(estimationModel.getThirdParty1())) {
                thirdParty1.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getThirdParty2())) {
                thirdParty2.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getThirdParty3())) {
                thirdParty3.setVisibility(View.GONE);
            }
        }

        if("N".equalsIgnoreCase(estimationModel.getDatabase1())
                && "N".equalsIgnoreCase(estimationModel.getDatabase2())
                && "N".equalsIgnoreCase(estimationModel.getDatabase3())) {
            database.setVisibility(View.GONE);
        } else {

            if ("N".equalsIgnoreCase(estimationModel.getDatabase1())) {
                database1.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getDatabase2())) {
                database2.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getDatabase3())) {
                database3.setVisibility(View.GONE);
            }
        }

        if("N".equalsIgnoreCase(estimationModel.getNotification1())
                && "N".equalsIgnoreCase(estimationModel.getNotification2())
                && "N".equalsIgnoreCase(estimationModel.getNotification3())) {
            notification.setVisibility(View.GONE);
        } else {

            if ("N".equalsIgnoreCase(estimationModel.getNotification1())) {
                notification1.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getNotification2())) {
                notification2.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getNotification3())) {
                notification3.setVisibility(View.GONE);
            }
        }

        if("N".equalsIgnoreCase(estimationModel.getSms1())
                && "N".equalsIgnoreCase(estimationModel.getSms2())
                && "N".equalsIgnoreCase(estimationModel.getSms3())) {
            sms.setVisibility(View.GONE);
        } else {

            if ("N".equalsIgnoreCase(estimationModel.getSms1())) {
                sms1.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getSms2())) {
                sms2.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getSms3())) {
                sms3.setVisibility(View.GONE);
            }
        }

        if("N".equalsIgnoreCase(estimationModel.getInAppPurchase1())
                && "N".equalsIgnoreCase(estimationModel.getInAppPurchase2())
                && "N".equalsIgnoreCase(estimationModel.getInAppPurchase3())) {
            inapp.setVisibility(View.GONE);
        } else {
            if ("N".equalsIgnoreCase(estimationModel.getInAppPurchase1())) {
                inapp1.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getInAppPurchase2())) {
                inapp2.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getInAppPurchase3())) {
                inapp3.setVisibility(View.GONE);
            }
        }
        if("N".equalsIgnoreCase(estimationModel.getEarning1())
                && "N".equalsIgnoreCase(estimationModel.getEarning2())
                && "N".equalsIgnoreCase(estimationModel.getEarning3())) {
            ads.setVisibility(View.GONE);
        } else {

            if ("N".equalsIgnoreCase(estimationModel.getEarning1())) {
                ads1.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getEarning2())) {
                ads2.setVisibility(View.GONE);
            }
            if ("N".equalsIgnoreCase(estimationModel.getEarning3())) {
                ads3.setVisibility(View.GONE);
            }
        }
        txtRequirement.setText(estimationModel.getRequirement());

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String requirement = txtRequirement.getText().toString();
                if(firebaseAuth.getCurrentUser()==null) {
                    Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                    intent.putExtra("estimationModel",estimationModel);
                    startActivity(intent);
                } else {
                    estimationModel.setCreatedDate(getCurrentDate());
                    estimationModel.setCustomerName(name);
                    estimationModel.setMobileNumber(mobile);
                    estimationModel.setRequirement(requirement);

                 estimationModel.setCreatedBy(firebaseAuth.getCurrentUser().getEmail());
                 createEstimation(estimationModel);
                }

            }
        });





    }


    private boolean createEstimation(EstimationModel estimationModel) {
        //mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_PRODUCT);
        //mDatabase.keepSynced(true);
        if (filePath != null) {
            //displaying progress dialog while image is uploading
            final ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setTitle("Uploading");
            //progressDialog.show();
            //getting the storage reference
            final StorageReference sRef = storageReference.child(Constants.STORAGE_PATH_PROJECT_ESTIMATION + estimationModel.getDatabase1() + "." + getFileExtension(filePath));

            UploadTask uploadTask = sRef.putFile(filePath);
            //adding the file to reference
            Task<Uri> urlTask = uploadTask.continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
                @Override
                public Task<Uri> then(@NonNull Task<UploadTask.TaskSnapshot> task) throws Exception {
                    if (!task.isSuccessful()) {
                        throw task.getException();
                    }
                    // Continue with the task to get the download URL
                    return sRef.getDownloadUrl();
                }
            }).addOnCompleteListener(new OnCompleteListener<Uri>() {
                @Override
                public void onComplete(@NonNull Task<Uri> task) {
                    if (task.isSuccessful()) {
                        Uri downloadUri = task.getResult();
                        System.out.println("Upload " + downloadUri);
                        //Toast.makeText(mActivity, "Successfully uploaded", Toast.LENGTH_SHORT).show();
                        if (downloadUri != null) {
                            String photoStringLink = downloadUri.toString(); //YOU WILL GET THE DOWNLOAD URL HERE !!!!
                            //estimationModel.setCatalogueImage(photoStringLink);
                            mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_PROJECT_ESTIMATION);
                            String menuID = mDatabase.push().getKey();
                            estimationModel.setEstimationId(menuID);
                            mDatabase.child(menuID).setValue(estimationModel);
                            Intent intent = new Intent(DetailsConfirmActivity.this, Confirm.class);
                            intent.putExtra("estimationModel",estimationModel);
                            startActivity(intent);
                        }

                    } else {
                        // Handle failures
                        // ...
                    }
                }
            });
        } else {
            mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_PROJECT_ESTIMATION);

            String menuID = mDatabase.push().getKey();
            estimationModel.setEstimationId(menuID);

            mDatabase.child(menuID).setValue(estimationModel);
            Intent intent = new Intent(DetailsConfirmActivity.this, Confirm.class);
            intent.putExtra("estimationModel",estimationModel);
            intent.putExtra("Message","Your App estimation successfully sent. Our consulting team will contact you soon");
            startActivity(intent);
        }
        return true;
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    public String getFileExtension(Uri uri) {
        ContentResolver cR = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(cR.getType(uri));
    }
}