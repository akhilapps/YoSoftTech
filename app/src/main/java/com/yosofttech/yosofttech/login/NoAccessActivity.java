package com.yosofttech.yosofttech.login;




import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.FirebaseAuth;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.MyApplication;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.registration.Confirm;
import com.yosofttech.yosofttech.registration.SignupActivity_SSO;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;


public class NoAccessActivity extends BaseActivity implements GoogleApiClient.OnConnectionFailedListener{
    private GoogleApiClient mGoogleApiClient;
    public final static String TAG = "Contact us";
    private FirebaseAuth firebaseAuth;
    private Activity activity;
    Button btnEmail,btnSMS,btnWhatsup;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_no_access);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //setTitle("#..");
        getSupportActionBar().setSubtitle("No Access");
       // getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_action_back);
        //getSupportActionBar().setIcon(R.drawable.ic_action_email);
        activity = this;
        firebaseAuth = FirebaseAuth.getInstance();
        btnWhatsup = (Button) findViewById(R.id.btn_home);
        mGoogleApiClient = ((MyApplication) getApplication()).getGoogleApiClient(NoAccessActivity.this, this);

        btnWhatsup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                firebaseAuth.signOut();
                Auth.GoogleSignInApi.signOut(mGoogleApiClient).setResultCallback(
                        new ResultCallback<Status>() {
                            @Override
                            public void onResult(Status status) {
                                Intent i = new Intent(NoAccessActivity.this, MainActivity.class);
                                startActivity(i);
                                finish();
                            }
                        });
            }
        });
    }




    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        // An unresolvable error has occurred and Google APIs (including Sign-In) will not
        // be available.
        Log.d("", "onConnectionFailed:" + connectionResult);
    }


    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

}
