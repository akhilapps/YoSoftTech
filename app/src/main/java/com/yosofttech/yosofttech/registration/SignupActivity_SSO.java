package com.yosofttech.yosofttech.registration;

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
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import android.provider.Settings.Secure;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.onesignal.OSDeviceState;
import com.onesignal.OneSignal;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.about.WebViewActivity;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.app.MyApplication;
import com.yosofttech.yosofttech.country.DisplayCountryListlActivity;
import com.yosofttech.yosofttech.estimation.EstimationModel;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import timber.log.Timber;

public class SignupActivity_SSO extends BaseActivity implements GoogleApiClient.OnConnectionFailedListener {

    private EditText inputName, inputMobile, inputPinCode , inputEmail;
    private TextView inputDiallingCode;
    private ImageView imageViewCountry;
    private Button btnSignUp;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = SignupActivity_SSO.class.getSimpleName();
    private String loginType;
    @BindView(R.id.img_profile)
    ImageView imgProfile;
    Uri uri;
    EstimationModel estimationModel=null;
    public static final int REQUEST_IMAGE = 100;
    private GoogleApiClient mGoogleApiClient;
    String catalogueType,countryName=null,countryCurrency=null;
    private StorageReference storageReference;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        /*getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);*/
        setContentView(R.layout.activity_signup_all);
        auth = FirebaseAuth.getInstance();
        storageReference = FirebaseStorage.getInstance().getReference();
        ButterKnife.bind(this);
        ImagePickerActivity.clearCache(this);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        TextView mTitle = (TextView) toolbar.findViewById(R.id.toolbar_title);
        mTitle.setText("User Registration");

        loginType = getIntent().getStringExtra("loginType");
        Timber.d("loginType " + loginType);
        Bundle data = getIntent().getExtras();
        if(data!=null) {
            estimationModel = (EstimationModel) data.getParcelable("estimationModel");
        }
        inputDiallingCode = (TextView) findViewById(R.id.dialling_code);
        imageViewCountry = (ImageView) findViewById(R.id.country_img);
        imageViewCountry.setBackgroundResource(R.mipmap.flag_in);

        ProgressBar progressBar = (ProgressBar) findViewById(R.id.progressBar);

        LinearLayout layoutCountry = (LinearLayout) findViewById(R.id.linearLayoutCountry);
        layoutCountry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignupActivity_SSO.this, DisplayCountryListlActivity.class);
                //startActivity(intent);
                startActivityForResult(intent, 10);
                //overridePendingTransition(R.anim.push_up_in,R.anim.fade_out);
            }
        });


        mGoogleApiClient = ((MyApplication) getApplication()).getGoogleApiClient(SignupActivity_SSO.this, this);

        getSupportActionBar().setDisplayShowTitleEnabled(false);


        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(View textView) {
                Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
                i.putExtra("url", "file:///android_asset/Terms_Conditions.html");
                startActivity(i);
            }
            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);

            }
        };

        ClickableSpan clickableSpan1 = new ClickableSpan() {
            @Override
            public void onClick(View textView) {
                Intent i = new Intent(getApplicationContext(), WebViewActivity.class);
                i.putExtra("url", "file:///android_asset/Privacy_Policy.html");
                startActivity(i);
            }
            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);

            }
        };

        SpannableString spanString = new SpannableString("By clicking Register, you agree to our terms and services and that you have read privacy policy");
        spanString.setSpan(clickableSpan, 39, 57, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        spanString.setSpan(clickableSpan1, 80, 95, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        TextView term = (TextView) findViewById(R.id.term);
        term.setText(spanString);
        term.setMovementMethod(LinkMovementMethod.getInstance());
        //setTitle("");
        inputName = (EditText) findViewById(R.id.name);
        inputMobile = (EditText) findViewById(R.id.phone_number);
        inputPinCode = (EditText) findViewById(R.id.pinCode);
        inputEmail = (EditText) findViewById(R.id.email);
        Button btnAnotherAccount = (Button) findViewById(R.id.btn_another_account);

        btnSignUp = (Button) findViewById(R.id.sign_up_button);


        //inputName.setText(getIntent().getStringExtra("name"));
        //inputName.setEnabled(false);
        inputEmail.setText(getIntent().getStringExtra("email"));
        inputEmail.setEnabled(false);

        btnAnotherAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                auth.signOut();
                Auth.GoogleSignInApi.signOut(mGoogleApiClient).setResultCallback(
                        new ResultCallback<Status>() {
                            @Override
                            public void onResult(Status status) {
                                Intent i = new Intent(SignupActivity_SSO.this, LoginActivity_Single_Sign_in.class);
                                startActivity(i);
                                finish();
                            }
                        });
            }
        });




        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final String name = inputName.getText().toString().trim();
                final String mobile = inputMobile.getText().toString().trim();
                final String pinCode = inputPinCode.getText().toString().trim();
                final String email = inputEmail.getText().toString().trim();

                if (TextUtils.isEmpty(name)) {
                    Toast.makeText(getApplicationContext(), "Enter Name!", Toast.LENGTH_SHORT).show();
                    inputName.setError("Enter Name!");
                    inputName.requestFocus(name.length());
                    return;
                }
                if (TextUtils.isEmpty(mobile)) {
                    Toast.makeText(getApplicationContext(), "Enter Mobile no.!", Toast.LENGTH_SHORT).show();
                    inputMobile.setError("Enter Mobile no.!");
                    inputMobile.requestFocus(name.length());
                    return;
                }

                /*if (TextUtils.isEmpty(pinCode)) {
                    inputPinCode.setError("Enter Pin code no..!");
                    inputPinCode.requestFocus(pinCode.length());
                    Toast.makeText(getApplicationContext(), "Enter Pin code no..!", Toast.LENGTH_SHORT).show();
                    return;
                }*/

                InputMethodManager imm = (InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(btnSignUp.getWindowToken(), 0);


                progressBar.setVisibility(View.VISIBLE);
                btnSignUp.setEnabled(false);
                //create user
                auth.createUserWithEmailAndPassword(email,"123456")
                        .addOnCompleteListener(SignupActivity_SSO.this, new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                //Toast.makeText(SignupActivity_SSO.this, "createUserWithEmail:onComplete:" + task.isSuccessful(), Toast.LENGTH_SHORT).show();

                                // If sign in fails, display a message to the user. If sign in succeeds
                                // the auth state listener will be notified and logic to handle the
                                // signed in user can be handled in the listener.
                                if (!task.isSuccessful()) {
                                    Toast.makeText(SignupActivity_SSO.this, "Authentication failed." + task.getException(),
                                            Toast.LENGTH_SHORT).show();
                                } else {
                                    LoginUserModel loginUserModel = new LoginUserModel();
                                    loginUserModel.setName(name);
                                    loginUserModel.setEmail(email);
                                    loginUserModel.setMobile(inputDiallingCode.getText().toString() + mobile);
                                    loginUserModel.setPinCode(pinCode);
                                    loginUserModel.setAdminRole("N");
                                    loginUserModel.setStatus("P");
                                    if("G".equalsIgnoreCase(loginType)) {
                                        loginUserModel.setStatus("A");
                                    }

                                    loginUserModel.setFingerPrintAuth("N");
                                    loginUserModel.setProfileType(loginType);
                                    if(countryName==null) {
                                        loginUserModel.setCountry("India");
                                    } else {
                                        loginUserModel.setCountry(countryName);
                                    }
                                    loginUserModel.setCountryCode(inputDiallingCode.getText().toString());
                                    loginUserModel.setDialingCode(inputDiallingCode.getText().toString());
                                    if(countryCurrency==null) {
                                        loginUserModel.setCurrency("₹");
                                    } else {
                                        loginUserModel.setCurrency(countryCurrency);
                                    }
                                    loginUserModel.setCreatedDate(getCurrentDate());
                                    loginUserModel.setLanguage("en");
                                    loginUserModel.setUid(auth.getCurrentUser().getUid());
                                    String androidDeviceId = Secure.getString(getApplicationContext().getContentResolver(),
                                            Secure.ANDROID_ID);
                                    loginUserModel.setDeviceID(androidDeviceId);
                                    OSDeviceState device = OneSignal.getDeviceState();
                                    String playerId = device.getUserId();
                                    loginUserModel.setPlayerId(playerId);


                                    saveUser(loginUserModel);
                                }
                            }
                        });
            }
        });

    }


    @OnClick({R.id.img_plus, R.id.img_profile})
    void onProfileImageClick() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 100);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
        }
        Dexter.withActivity(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            showImagePickerOptions();
                        }

                        if (report.isAnyPermissionPermanentlyDenied()) {
                            showSettingsDialog();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void showImagePickerOptions() {
        ImagePickerActivity.showImagePickerOptions(this, new ImagePickerActivity.PickerOptionListener() {
            @Override
            public void onTakeCameraSelected() {
                launchCameraIntent();
            }

            @Override
            public void onChooseGallerySelected() {
                launchGalleryIntent();
            }
        });
    }



    @Override
    protected void onResume() {
        super.onResume();
        //progressBar.setVisibility(View.GONE);
    }

    private void saveUser(LoginUserModel usr) {
        auth.signInWithEmailAndPassword(usr.getEmail(), "123456")
                .addOnCompleteListener(SignupActivity_SSO.this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        // If sign in fails, display a message to the user. If sign in succeeds
                        // the auth state listener will be notified and logic to handle the
                        // signed in user can be handled in the listener.
                        //progressBar.setVisibility(View.GONE);
                        if (task.isSuccessful()) {
                            saveUserProfile(usr);
                            DatabaseReference pinCodeRef = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_PIN_CODE_MASTER);
                            String pinCode = pinCodeRef.push().getKey();
                            PinCodeModel pinCodeModel = new PinCodeModel();
                            pinCodeModel.setPinCodeId(pinCode);
                            pinCodeModel.setPinCode(usr.getPinCode());
                            pinCodeModel.setCreatedDate(getCurrentDate());
                            pinCodeModel.setCreatedBy(auth.getCurrentUser().getEmail());

                            pinCodeRef.child(usr.getPinCode()).setValue(pinCodeModel);
                            updateProfileName(usr.getName());

                            SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
                            SharedPreferences.Editor editor = sharedpreferences.edit();
                            editor.putString("admin", usr.getAdminRole());
                            editor.putString("society", usr.getSociety());
                            editor.putString("city", usr.getCity());
                            editor.putString("pinCode", usr.getPinCode());
                            editor.putString("officeLocation", usr.getOfficeLocation());
                            editor.putString("mobile", usr.getMobile());
                            editor.putString("phoneNo", usr.getMobile());
                            editor.putString("name", usr.getName());
                            editor.putString("language", usr.getLanguage());
                            editor.putString("currency", usr.getCurrency());
                            editor.putString("playerId", usr.getPlayerId());
                            editor.putString("userProfileImg", usr.getUserProfileImg());
                            editor.putString("countryCode", usr.getCountryCode());
                            editor.putString("dialingCode", usr.getCountryCode());
                            editor.putString("countyName", usr.getCountry());
                            editor.commit();

                            Intent intent = new Intent(SignupActivity_SSO.this, Confirm.class);
                            intent.putExtra("loginType",loginType);
                            intent.putExtra("estimationModel",estimationModel);
                            intent.putExtra("Message", "Thanks for Registration. We will notify once your account active");
                            startActivity(intent);
                        } else {

                        }
                    }
                });
    }

    private void updateProfileName(String name) {

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        UserProfileChangeRequest profileUpdates = new UserProfileChangeRequest.Builder()
                .setDisplayName(name)
                //.setPhotoUri(Uri.parse("https://example.com/jane-q-user/profile.jpg"))
                .build();

        user.updateProfile(profileUpdates)
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (task.isSuccessful()) {
                            Log.d(TAG, "User profile updated.");
                        }
                    }
                });

    }



    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        // An unresolvable error has occurred and Google APIs (including Sign-In) will not
        // be available.
        Log.d("uu", "onConnectionFailed:" + connectionResult);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && requestCode == 10) {
            if (data.hasExtra("flag") && data.hasExtra("code")) {
                inputDiallingCode.setText(data.getExtras().getString("code"));
                imageViewCountry.setBackgroundResource(data.getExtras().getInt("flag"));
                countryName = data.getExtras().getString("name");
                countryCurrency = data.getExtras().getString("currency");

            }
        } else if (requestCode == REQUEST_IMAGE) {
            if (resultCode == Activity.RESULT_OK) {
                 uri = data.getParcelableExtra("path");
                //filePath = data.getData();
                try {
                    // You can update this bitmap to your server
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), uri);

                    // loading profile image from local cache
                    loadProfile(uri.toString());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    /**
     * Showing Alert Dialog with Settings option
     * Navigates user to app settings
     * NOTE: Keep proper title and message depending on your app
     */
    private void showSettingsDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(SignupActivity_SSO.this);
        builder.setTitle(getString(R.string.dialog_permission_title));
        builder.setMessage(getString(R.string.dialog_permission_message));
       /* builder.setPositiveButton(getString(R.string.go_to_settings), (dialog, which) -> {
            dialog.cancel();
            openSettings();
        });
        builder.setNegativeButton(getString(android.R.string.cancel), (dialog, which) -> dialog.cancel());*/
        builder.show();

    }

    // navigating user to app settings
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }

    private void launchCameraIntent() {
        Intent intent = new Intent(SignupActivity_SSO.this, ImagePickerActivity.class);
        intent.putExtra(ImagePickerActivity.INTENT_IMAGE_PICKER_OPTION, ImagePickerActivity.REQUEST_IMAGE_CAPTURE);

        // setting aspect ratio
        intent.putExtra(ImagePickerActivity.INTENT_LOCK_ASPECT_RATIO, true);
        intent.putExtra(ImagePickerActivity.INTENT_ASPECT_RATIO_X, 1); // 16x9, 1x1, 3:4, 3:2
        intent.putExtra(ImagePickerActivity.INTENT_ASPECT_RATIO_Y, 1);

        // setting maximum bitmap width and height
        intent.putExtra(ImagePickerActivity.INTENT_SET_BITMAP_MAX_WIDTH_HEIGHT, true);
        intent.putExtra(ImagePickerActivity.INTENT_BITMAP_MAX_WIDTH, 1000);
        intent.putExtra(ImagePickerActivity.INTENT_BITMAP_MAX_HEIGHT, 1000);

        startActivityForResult(intent, REQUEST_IMAGE);
    }

    private void launchGalleryIntent() {
        Intent intent = new Intent(SignupActivity_SSO.this, ImagePickerActivity.class);
        intent.putExtra(ImagePickerActivity.INTENT_IMAGE_PICKER_OPTION, ImagePickerActivity.REQUEST_GALLERY_IMAGE);

        // setting aspect ratio
        intent.putExtra(ImagePickerActivity.INTENT_LOCK_ASPECT_RATIO, true);
        intent.putExtra(ImagePickerActivity.INTENT_ASPECT_RATIO_X, 1); // 16x9, 1x1, 3:4, 3:2
        intent.putExtra(ImagePickerActivity.INTENT_ASPECT_RATIO_Y, 1);
        startActivityForResult(intent, REQUEST_IMAGE);
    }

    /*@Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_IMAGE) {
            if (resultCode == Activity.RESULT_OK) {
                Uri uri = data.getParcelableExtra("path");
                try {
                    // You can update this bitmap to your server
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), uri);

                    // loading profile image from local cache
                    loadProfile(uri.toString());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }*/
    private void loadProfile(String url) {
        Log.d(TAG, "Image cache path: " + url);

        Glide.with(this).load(url)
                .into(imgProfile);
        imgProfile.setColorFilter(ContextCompat.getColor(this, android.R.color.transparent));
    }

    private void saveUserProfile(final LoginUserModel loginUserModel) {
        DatabaseReference scoresRef = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_USER_MASTER);
        //scoresRef.keepSynced(true);
        //checking if file is available
        if (uri != null) {
            //displaying progress dialog while image is uploading
            final ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setTitle("Uploading");
            progressDialog.show();

            //getting the storage reference
            StorageReference sRef = storageReference.child(Constants.STORAGE_PATH_USER_MASTER + auth.getCurrentUser().getUid() + "." + getFileExtension(uri));
            //sRef.putBytes(convertBitmapToByteArray(this,reSizedBitmap))
            //adding the file to reference
            UploadTask uploadTask = sRef.putFile(uri);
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
                            loginUserModel.setUserProfileImg(photoStringLink);
                            loginUserModel.setUid(auth.getCurrentUser().getUid());
                            scoresRef.child(loginUserModel.getUid()).setValue(loginUserModel);
                            register(loginUserModel.getName(),loginUserModel.getEmail(),photoStringLink);
                        }
                    } else {
                        // Handle failures
                        // ...
                    }
                }
            })

                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception exception) {
                            progressDialog.dismiss();
                            Toast.makeText(getApplicationContext(), exception.getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });

        } else {
            register(loginUserModel.getName(),loginUserModel.getEmail(),"default");

            scoresRef.child(loginUserModel.getUid()).setValue(loginUserModel);
        }
    }

    public String getFileExtension(Uri uri) {
        ContentResolver cR = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(cR.getType(uri));
    }


    private void register(final String username, String email,String photoPath){
        DatabaseReference reference;
        FirebaseUser firebaseUser = auth.getCurrentUser();
        assert firebaseUser != null;
        String userid = firebaseUser.getUid();
        reference = FirebaseDatabase.getInstance().getReference("Users").child(userid);
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("id", userid);
        hashMap.put("username", username);
        hashMap.put("imageURL", photoPath);
        hashMap.put("status", "offline");
        hashMap.put("bio", "");
        hashMap.put("search", username.toLowerCase());
        hashMap.put("role","U");
        reference.setValue(hashMap).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                if (task.isSuccessful()){
                    SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedpreferences.edit();
                    editor.putString("chat", "Y");
                    editor.commit();
                }
            }
        });
    }
}