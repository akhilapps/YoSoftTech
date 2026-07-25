package com.yosofttech.yosofttech.login;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.TextView;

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
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.about.WebViewActivity;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.app.MyApplication;
import com.yosofttech.yosofttech.app.SplashScreen;
import com.yosofttech.yosofttech.business.BusinessHomeActivity;
import com.yosofttech.yosofttech.customer.CustomerHomeActivity;
import com.yosofttech.yosofttech.estimation.DetailsConfirmActivity;
import com.yosofttech.yosofttech.estimation.EstimationModel;
import com.yosofttech.yosofttech.fingerprint.FingerprintActivity;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.registration.LoginUserModel;
import com.yosofttech.yosofttech.registration.SignupActivity_SSO;

import androidx.annotation.NonNull;
import timber.log.Timber;


public class LoginActivity_Single_Sign_in extends BaseActivity implements  AdapterView.OnItemSelectedListener,View.OnClickListener, GoogleApiClient.OnConnectionFailedListener {

    private FirebaseAuth auth;
    String first_name;
    public static final String MyPREFERENCES = "MyPrefs";

    //Google sign in
    private static final String TAG = "";
    private static final int RC_SIGN_IN = 007;
    private GoogleApiClient mGoogleApiClient;
    private ProgressDialog mProgressDialog;
    //Google sign in
    private SignInButton btnSignIn;
    private String personPhotoUrl;
    String user;
    String action;
    String personName;
    String email,catalogueType;
    Button btnGoogle;
    String loginType="G";
    EstimationModel estimationModel=null;
    Button empGoogle,guestGoogle;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        /*FacebookSdk.sdkInitialize(getApplicationContext());
        FacebookSdk.setApplicationId("284550358831982");*/

        requestWindowFeature(Window.FEATURE_NO_TITLE);

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_login_single_sign_in);

        Bundle data = getIntent().getExtras();
        if (data != null) {
            estimationModel = (EstimationModel) data.getParcelable("estimationModel");
        }
        action = getIntent().getStringExtra("action");
        catalogueType = getIntent().getStringExtra("catalogueType");



        btnSignIn = (SignInButton) findViewById(R.id.btn_sign_in);
        btnGoogle = (Button) findViewById(R.id.cust_google);
        empGoogle = (Button) findViewById(R.id.emp_google);
        guestGoogle = (Button) findViewById(R.id.guest_google);

        btnSignIn.setOnClickListener(this);
        btnGoogle.setOnClickListener(this);
        empGoogle.setOnClickListener(this);
        guestGoogle.setOnClickListener(this);
        /*otp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), OTPLoginActivity.class);
                startActivity(intent);

            }
        });
*/
        ClickableSpan clickableSpanCompany = new ClickableSpan() {
            @Override
            public void onClick(View textView) {
                Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
                i.putExtra("url", "https://yosofttech.com");
                startActivity(i);
            }
            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);

            }
        };

        TextView txtCross = (TextView) findViewById(R.id.close);
        txtCross.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        /*ClickableSpan clickableSpanPP = new ClickableSpan() {
            @Override
            public void onClick(View textView) {
                Intent i = new Intent(getApplicationContext(), com.yosofttech.yomeal.about.WebViewActivity.class);
                i.putExtra("url", "file:///android_asset/Privacy_Policy.html");
                startActivity(i);
            }
            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);

            }
        };

        ClickableSpan clickableSpanTerm = new ClickableSpan() {
            @Override
            public void onClick(View textView) {
                Intent i = new Intent(getApplicationContext(), com.yosofttech.yomeal.about.WebViewActivity.class);
                i.putExtra("url", "file:///android_asset/Terms_Conditions.html");
                startActivity(i);
            }
            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);

            }
        };*/

        SpannableString company = new SpannableString("www.yosofttech.com");
        company.setSpan(clickableSpanCompany, 0, 18, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        TextView txtCompany = (TextView) findViewById(R.id.company);
        txtCompany.setText(company);
        txtCompany.setMovementMethod(LinkMovementMethod.getInstance());


        /*SpannableString spanPP = new SpannableString("Privacy Policy");
        spanPP.setSpan(clickableSpanPP, 0, 14, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        TextView pp = (TextView) findViewById(R.id.pp);
        pp.setText(spanPP);
        pp.setMovementMethod(LinkMovementMethod.getInstance());

        SpannableString spanTC = new SpannableString("Terms and Conditions");
        spanTC.setSpan(clickableSpanTerm, 0, 20, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        TextView tc = (TextView) findViewById(R.id.tc);
        tc.setText(spanTC);
        tc.setMovementMethod(LinkMovementMethod.getInstance());*/


        auth = FirebaseAuth.getInstance();
        //Google sign in
        GoogleSignInOptions gso = ((MyApplication) getApplication()).getGoogleSignInOptions();
        mGoogleApiClient = ((MyApplication) getApplication()).getGoogleApiClient(LoginActivity_Single_Sign_in.this, this);

        // Customizing G+ button
        btnSignIn.setSize(SignInButton.SIZE_WIDE);
        //btnSignIn.setBackgroundColor(Color.BLUE);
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
            Intent signInIntent = Auth.GoogleSignInApi.getSignInIntent(mGoogleApiClient);
            //Toast.makeText(getApplicationContext(), "no network connectivity!", Toast.LENGTH_SHORT).show();
            startActivityForResult(signInIntent, RC_SIGN_IN);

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
        if (result.isSuccess()) {
            // Signed in successfully, show authenticated UI.
            GoogleSignInAccount acct = result.getSignInAccount();
            personName = acct.getDisplayName();
            if (acct.getPhotoUrl()!=null) {
                personPhotoUrl = acct.getPhotoUrl().toString();
            }
            email = acct.getEmail();
            System.out.println("emailemailemail" + email);
            auth.signInWithEmailAndPassword(email, "123456")
                    .addOnCompleteListener(LoginActivity_Single_Sign_in.this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            // If sign in fails, display a message to the user. If sign in succeeds
                            // the auth state listener will be notified and logic to handle the
                            // signed in user can be handled in the listener.
                            //progressBar.setVisibility(View.GONE);
                            if (!task.isSuccessful()) {
                                System.out.println("failed" + email);
                                Intent intent = new Intent(LoginActivity_Single_Sign_in.this, SignupActivity_SSO.class);
                                intent.putExtra("name", personName);
                                intent.putExtra("email", email);
                                intent.putExtra("photo", personPhotoUrl);
                                intent.putExtra("catalogueType", catalogueType);
                                intent.putExtra("loginType",loginType);
                                intent.putExtra("estimationModel",estimationModel);

                                startActivity(intent);
                                finish();
                            } else {
                                getLoginInfo(email,auth.getCurrentUser().getUid());
                                //delete();
                            }
                        }
                    });

            SharedPreferences sharedpreferences = getSharedPreferences(MyPREFERENCES, Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedpreferences.edit();
            editor.putString("name", personName);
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
            case R.id.cust_google:
                loginType="C";
                signIn();
                break;
            case R.id.emp_google:
                 loginType="E";
                signIn();
                break;
            case R.id.guest_google:
                loginType="G";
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
            mProgressDialog.setMessage("Loading");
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
                editor.putString("profileType", user.getProfileType());
                editor.commit();
                Timber.d("useruser%s",user);

                if (estimationModel!=null) {
                    Intent intent = new Intent(LoginActivity_Single_Sign_in.this, DetailsConfirmActivity.class);
                    intent.putExtra("estimationModel",estimationModel);
                    startActivity(intent);
                    finish();
                    return;
                }
                if ("P".equalsIgnoreCase(user.getStatus())) {
                    Intent intent = new Intent(LoginActivity_Single_Sign_in.this, NoAccessActivity.class);
                    startActivity(intent);
                    finish();
                    return;
                }
                else  if ("A".equalsIgnoreCase(user.getStatus()) && "E".equalsIgnoreCase(user.getProfileType()) && "Y".equalsIgnoreCase(user.getAdminRole())) {
                        Intent intent = new Intent(LoginActivity_Single_Sign_in.this, BusinessHomeActivity.class);
                        startActivity(intent);
                        finish();
                        return;

                } else  if ("A".equalsIgnoreCase(user.getStatus()) && "C".equalsIgnoreCase(user.getProfileType())) {
                    Intent intent = new Intent(LoginActivity_Single_Sign_in.this, CustomerHomeActivity.class);
                    startActivity(intent);
                    finish();
                    return;
                } /*else  if ("A".equalsIgnoreCase(user.getStatus()) && "G".equalsIgnoreCase(user.getProfileType())) {
                    Intent intent = new Intent(LoginActivity_Single_Sign_in.this, BusinessHomeActivity.class);
                    startActivity(intent);
                    finish();
                    return;
                }*/
                else {
                    Intent intent = new Intent(LoginActivity_Single_Sign_in.this, MainActivity.class);
                    startActivity(intent);
                    //LocaleHelper.setLocale(LoginActivity_Single_Sign_in.this, language);
                    finish();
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
