package com.yosofttech.yosofttech.login;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings.Secure;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;

import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.OptionalPendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.app.MyApplication;
import com.yosofttech.yosofttech.app.SplashScreen;
import com.yosofttech.yosofttech.fingerprint.FingerprintActivity;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.registration.LoginUserModel;
import com.yosofttech.yosofttech.registration.SignupActivity_SSO;

import androidx.annotation.NonNull;


public class LoginActivity_Single_Sign_in_27072021 extends BaseActivity implements  AdapterView.OnItemSelectedListener,View.OnClickListener,GoogleApiClient.OnConnectionFailedListener {

    private FirebaseAuth auth;
    String first_name;
    public static final String MyPREFERENCES = "MyPrefs";
    //private AdView mAdView;
    //Google sign in
    private static final String TAG = "";
    private static final int RC_SIGN_IN = 007;
    private GoogleApiClient mGoogleApiClient;
    private ProgressDialog mProgressDialog;
    //Google sign in
    private SignInButton btnSignIn;
    private String personPhotoUrl;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        /*FacebookSdk.sdkInitialize(getApplicationContext());
        FacebookSdk.setApplicationId("284550358831982");*/



         String android_id = Secure.getString(getApplicationContext().getContentResolver(),
                Secure.ANDROID_ID);
        requestWindowFeature(Window.FEATURE_NO_TITLE);

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_login_single_sign_in);

        btnSignIn = (SignInButton) findViewById(R.id.btn_sign_in);
        btnSignIn.setOnClickListener(this);

        auth = FirebaseAuth.getInstance();
        //Google sign in
        GoogleSignInOptions gso = ((MyApplication) getApplication()).getGoogleSignInOptions();
        mGoogleApiClient = ((MyApplication) getApplication()).getGoogleApiClient(LoginActivity_Single_Sign_in_27072021.this, this);

        // Customizing G+ button
        btnSignIn.setSize(SignInButton.SIZE_STANDARD);
        btnSignIn.setScopes(gso.getScopeArray());
        //Google sign in



    }

    @Override
    public void onPause() {

        super.onPause();
    }

    @Override
    public void onResume() {
        super.onResume();

    }

    @Override
    public void onDestroy() {

        super.onDestroy();
    }
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
    /**
     * This is first call back method to google sign in method
     */
    private void signIn() {
        if (chkNetworkConnection()==true) {
            Intent signInIntent = Auth.GoogleSignInApi.getSignInIntent(mGoogleApiClient);
            //Toast.makeText(getApplicationContext(), "no network connectivity!", Toast.LENGTH_SHORT).show();
            startActivityForResult(signInIntent, RC_SIGN_IN);
        }else  {
            //Toast.makeText(getApplicationContext(), "no network connectivity!", Toast.LENGTH_SHORT).show();
            DialogInterface.OnClickListener dialogClickListener = new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    switch (which) {
                        case DialogInterface.BUTTON_POSITIVE:
                            getLoginInfo("akhil.chourasiya1@gmail.com");
                            break;

                        case DialogInterface.BUTTON_NEGATIVE:
                            //No button clicked
                            break;
                    }
                }
            };
            AlertDialog.Builder builder = new AlertDialog.Builder(LoginActivity_Single_Sign_in_27072021.this);
            builder.setMessage("No Network ?.You Still want to login?").setPositiveButton("Yes", dialogClickListener)
                    .setNegativeButton("No", dialogClickListener).show();
        }
    }
    private void signOut() {
        Auth.GoogleSignInApi.signOut(mGoogleApiClient).setResultCallback(
                new ResultCallback<Status>() {
                    @Override
                    public void onResult(Status status) {
                        updateUI(false);
                    }
                });
    }

    private void revokeAccess() {
        Auth.GoogleSignInApi.revokeAccess(mGoogleApiClient).setResultCallback(
                new ResultCallback<Status>() {
                    @Override
                    public void onResult(Status status) {
                        updateUI(false);
                    }
                });
    }

    /**
     * This is second call back to handle
     * @param result
     */
    private void handleSignInResult(GoogleSignInResult result) {
        System.out.println("Before Login");
        if (result.isSuccess()) {
            System.out.println("Auth success");
            // Signed in successfully, show authenticated UI.
            GoogleSignInAccount acct = result.getSignInAccount();
            final String personName = acct.getDisplayName();
            if (acct.getPhotoUrl()!=null) {
                personPhotoUrl = acct.getPhotoUrl().toString();
            }
            final String email = acct.getEmail();
            auth.signInWithEmailAndPassword(email, "123456")
                    .addOnCompleteListener(LoginActivity_Single_Sign_in_27072021.this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            // If sign in fails, display a message to the user. If sign in succeeds
                            // the auth state listener will be notified and logic to handle the
                            // signed in user can be handled in the listener.
                            //progressBar.setVisibility(View.GONE);
                            if (!task.isSuccessful()) {
                                Intent intent = new Intent(LoginActivity_Single_Sign_in_27072021.this, SignupActivity_SSO.class);
                                intent.putExtra("name", personName);
                                intent.putExtra("email", email);
                                intent.putExtra("photo", personPhotoUrl);
                                startActivity(intent);
                                finish();
                            } else {
                                System.out.println("To get the Login information");
                                getLoginInfo(email,auth.getCurrentUser().getUid());
                                //applicationSetup();
                            }
                        }
                    });

            SharedPreferences sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedpreferences.edit();
            editor.putString("name", personName);
            editor.putString("email", email);
            editor.putString("personPhotoUrl", personPhotoUrl);
            editor.commit();
        } else {
            // Signed out, show unauthenticated UI.
            updateUI(false);
        }
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();

        switch (id) {
            case R.id.btn_sign_in:
                signIn();
                break;
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // Result returned from launching the Intent from GoogleSignInApi.getSignInIntent(...);
        if (requestCode == RC_SIGN_IN) {
            GoogleSignInResult result = Auth.GoogleSignInApi.getSignInResultFromIntent(data);
            handleSignInResult(result);
        }
    }
    @Override
    protected void onStart() {
        super.onStart();
        if (chkNetworkConnection()==true) {
        mGoogleApiClient.connect();
        OptionalPendingResult<GoogleSignInResult> opr = Auth.GoogleSignInApi.silentSignIn(mGoogleApiClient);
        if (opr.isDone()) {
            Log.d("TAG", "Got cached sign-in");
            GoogleSignInResult result = opr.get();
            handleSignInResult(result);
        } else {
            opr.setResultCallback(new ResultCallback<GoogleSignInResult>() {
                @Override
                public void onResult(GoogleSignInResult googleSignInResult) {
                    //hideProgressDialog();
                    handleSignInResult(googleSignInResult);
                }
            });
        }
        }
        //Toast.makeText(getApplicationContext(), "no network connectivity!", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        // An unresolvable error has occurred and Google APIs (including Sign-In) will not
        // be available.
        Log.d("uu", "onConnectionFailed:" + connectionResult);
    }

    public void showProgressDialog() {
        if (mProgressDialog == null) {
            mProgressDialog = new ProgressDialog(this);
            mProgressDialog.setMessage("loading");
            mProgressDialog.setIndeterminate(true);
        }

        mProgressDialog.show();
    }

    public void hideProgressDialog() {
        if (mProgressDialog != null && mProgressDialog.isShowing()) {
            mProgressDialog.hide();
        }
    }

    private void updateUI(boolean isSignedIn) {
        if (isSignedIn) {
            btnSignIn.setVisibility(View.GONE);
        } else {
            btnSignIn.setVisibility(View.VISIBLE);
        }
    }

    public boolean getLoginInfo(final String mail) {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        final DatabaseReference myRef = database.getReference(Constants.DATABASE_PATH_USER_MASTER);
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for (DataSnapshot messageSnapshot : dataSnapshot.getChildren()) {
                    //messageSnapshot.getRef().setValue(null);
                    final String email = (String) messageSnapshot.child("email").getValue();
                    //Log.i("Databas_user email", email);
                    if (mail.equalsIgnoreCase(email)) {
                        final String admin = (String) messageSnapshot.child("adminRole").getValue();
                        final String city = (String) messageSnapshot.child("city").getValue();
                        final String society = (String) messageSnapshot.child("society").getValue();
                        final String mobile = (String) messageSnapshot.child("mobile").getValue();
                        final String name = (String) messageSnapshot.child("name").getValue();
                        final String societyAccess = (String) messageSnapshot.child("societyAccess").getValue();
                        final String statePreference1 = (String) messageSnapshot.child("statePreference1").getValue();
                        final String statePreference2 = (String) messageSnapshot.child("statePreference2").getValue();
                        final String fingurePrintAuth = (String) messageSnapshot.child("fingurePrintAuth").getValue();
                        final String language = (String) messageSnapshot.child("language").getValue();
                        SharedPreferences sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedpreferences.edit();
                        editor.putString("admin", admin);
                        editor.putString("city", city);
                        editor.putString("society", society);
                        editor.putString("mobile", mobile);
                        editor.putString("name", name);
                        editor.putString("societyAccess", societyAccess);
                        editor.putString("statePreference1", statePreference1);
                        editor.putString("statePreference2", statePreference2);
                        editor.putString("fingurePrintAuth", fingurePrintAuth);
                        editor.putString("loggedInStatus", fingurePrintAuth);

                        editor.commit();
                        Intent intent;
                        if ("N".equalsIgnoreCase(fingurePrintAuth)) {
                             intent = new Intent(LoginActivity_Single_Sign_in_27072021.this, SplashScreen.class);
                        } else {
                             intent = new Intent(LoginActivity_Single_Sign_in_27072021.this, FingerprintActivity.class);
                        }
                        intent.putExtra("email", email);
                        intent.putExtra("admin", admin);
                        startActivity(intent);
                        //LocaleHelper.setLocale(LoginActivity_Single_Sign_in.this, language);
                        finish();
                    }
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
            }

        });
        return true;
    }



    public boolean getLoginInfo(final String mail,String uid) {
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference();
        Query query = myRef.child(Constants.DATABASE_PATH_USER_MASTER).child(uid);
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                LoginUserModel user = (LoginUserModel) dataSnapshot.getValue(LoginUserModel.class);
                SharedPreferences sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedpreferences.edit();
                editor.putString("admin", user.getAdminRole());
                editor.putString("loggedInStatus", user.getStatus());
                editor.commit();
                if ("P".equalsIgnoreCase(user.getStatus())) {
                    Intent intent = new Intent(LoginActivity_Single_Sign_in_27072021.this, NoAccessActivity.class);
                    startActivity(intent);
                    finish();
                    return;
                }
                Intent intent = new Intent(LoginActivity_Single_Sign_in_27072021.this, MainActivity.class);
                startActivity(intent);
                //LocaleHelper.setLocale(LoginActivity_Single_Sign_in.this, language);
                finish();
            }


            @Override
            public void onCancelled(DatabaseError databaseError) {
            }

        });
        return true;
    }


    public boolean applicationSetup() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        final DatabaseReference myRef = database.getReference("COMPANY_URL");
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                for (DataSnapshot messageSnapshot : dataSnapshot.getChildren()) {
                    //messageSnapshot.getRef().setValue(null);
                        final String shortName = (String) messageSnapshot.child("shortName").getValue();
                        final String url = (String) messageSnapshot.child("url").getValue();
                        SharedPreferences sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor = sharedpreferences.edit();
                        editor.putString(shortName, url);
                        editor.commit();
                    }
                }
            @Override
            public void onCancelled(DatabaseError databaseError) {
            }

        });
        return true;
    }

    public boolean delete() {
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        final DatabaseReference myRef = database.getReference("Locations");
        myRef.setValue(null);
        return true;
    }


}
