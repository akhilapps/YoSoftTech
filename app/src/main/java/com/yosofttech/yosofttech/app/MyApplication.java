package com.yosofttech.yosofttech.app;

import android.app.Application;
import androidx.appcompat.app.AppCompatActivity;
import timber.log.Timber;

import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.firebase.database.FirebaseDatabase;
import com.onesignal.OneSignal;
import com.yosofttech.yosofttech.BuildConfig;
import com.yosofttech.yosofttech.R;


public class MyApplication extends Application {
    private static final String ONESIGNAL_APP_ID = "78498fc3-dc86-4148-98f3-0bfe7401b49e";
    private GoogleApiClient mGoogleApiClient;
    private GoogleSignInOptions gso;
    public AppCompatActivity activity;
    private static com.yosofttech.yosofttech.app.MyApplication mInstance;
    public GoogleSignInOptions getGoogleSignInOptions(){
        gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestEmail()
                .build();
        return gso;
    }
    public GoogleApiClient getGoogleApiClient(AppCompatActivity activity, GoogleApiClient.OnConnectionFailedListener listener){
        this.activity = activity;
        mGoogleApiClient = new GoogleApiClient.Builder(this)
                .enableAutoManage(this.activity, listener)
                .addApi(Auth.GOOGLE_SIGN_IN_API, getGoogleSignInOptions())
                .build();
        return mGoogleApiClient;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        //FirebaseApp.initializeApp(this);
        FirebaseDatabase.getInstance().setPersistenceEnabled(true);
        mInstance = this;

        OneSignal.setLogLevel(OneSignal.LOG_LEVEL.VERBOSE, OneSignal.LOG_LEVEL.NONE);
        // OneSignal Initialization
        OneSignal.initWithContext(this);
        OneSignal.setAppId(ONESIGNAL_APP_ID);

        if(BuildConfig.DEBUG){
            Timber.plant(new Timber.DebugTree());
        }


        // initialize the AdMob app
    }
    public static com.yosofttech.yosofttech.app.MyApplication getInstance() {
        return mInstance;
    }

}
