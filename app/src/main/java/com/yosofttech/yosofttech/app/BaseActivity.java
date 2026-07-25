package com.yosofttech.yosofttech.app;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import androidx.appcompat.app.AppCompatActivity;

import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.google.firebase.auth.FirebaseAuth;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.login.LoginActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.registration.LoginUserModel;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * Created by AKHILESHAkhil on 02-09-2018.
 */

public class BaseActivity extends AppCompatActivity {


    private ProgressDialog mProgressDialog;
    private FirebaseAuth auth;

    public void showProgressDialog() {
        if (mProgressDialog == null) {
            mProgressDialog = new ProgressDialog(this);
            mProgressDialog.setCancelable(false);
            mProgressDialog.setMessage("Loading...");
        }

        mProgressDialog.show();
    }

    public void hideProgressDialog() {
        if (mProgressDialog != null && mProgressDialog.isShowing()) {
            mProgressDialog.dismiss();
        }
    }

    public String getUid() {
        return FirebaseAuth.getInstance().getCurrentUser().getEmail();
    }

    public String getUser() {
        return FirebaseAuth.getInstance().getCurrentUser().getEmail();
    }


    public void logout() {
        FirebaseAuth.getInstance().signOut();
    }

    public void BaseActivity() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);
        //getProfileDetails();

    }

    public String getCurrentDate() {
        Calendar c = Calendar.getInstance();
        System.out.println("Current time => " + c.getTime());

        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        String formattedDate = df.format(c.getTime());

        return formattedDate;
    }
    public static String getCurrentTime(String x){

        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss.SSS");
        Date date = new Date();
        System.out.println(formatter.format(date));
        return formatter.format(date);
    }

    public static String getCurrentTime() {

        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss a");
        java.util.Date date = new java.util.Date();
        System.out.println(formatter.format(date));
        return formatter.format(date);
    }

    public boolean chkNetworkConnection() {

        ConnectivityManager ConnectionManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = ConnectionManager.getActiveNetworkInfo();
        boolean isConnected = false;
        if (networkInfo != null && networkInfo.isConnected() == true) {
            isConnected = true;
        }
        return isConnected;
    }

    public LoginUserModel getLoginUserInfo() {
        SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        String admin = sharedpreferences.getString("admin", null);
        LoginUserModel user = new LoginUserModel();
        user.setAdminRole(admin);
        return user;
    }

    public String getFutureTime(int min) {
        Calendar calendar = Calendar.getInstance();
        System.out.println("Original = " + calendar.getTime());
        // Substract 2 hour from the current time
        //calendar.add(Calendar.HOUR, -2);
        // Add 30 minutes to the calendar time
        calendar.add(Calendar.MINUTE, min);

        // Add 300 seconds to the calendar time
        //calendar.add(Calendar.SECOND, 300);
        System.out.println("Updated  = " + calendar.getTime());

        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm");

        //System.out.println(formatter.format(calendar.getTime()));
        return formatter.format(calendar.getTime());
        //return formatter.format(date);
    }

    public void changeStatusBarColor() {
        changeStatusBarColor(Color.WHITE);
    }

    public void changeStatusBarColor(int color) {
        Window window = getWindow();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
            window.setStatusBarColor(color);
        }
    }

    public void alert() {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(BaseActivity.this);
        // Setting Dialog Title
        alertDialog.setTitle("Login Required..");

        // Setting Dialog Message
        alertDialog.setMessage("To update setting, login is required. Continue Login");

        // Setting Icon to Dialog
        alertDialog.setIcon(R.mipmap.login);

        // Setting Positive "Yes" Button
        alertDialog.setPositiveButton("YES", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent(getApplicationContext(), LoginActivity_Single_Sign_in.class);
                startActivity(intent);
                finish();
            }
        });
        // Setting Negative "NO" Button
        alertDialog.setNegativeButton("NO", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                // Write your code here to invoke NO event
                //Toast.makeText(getApplicationContext(), "You clicked on NO", Toast.LENGTH_SHORT).show();
                dialog.cancel();
            }
        });

        // Showing Alert Message
        alertDialog.show();
    }

    public static Bitmap imageResize(Context context, Uri uri, int width, int height) {
        byte[] imageInByte1;
        long lengthbmp=0;
        Bitmap resized=null;
        try {
            Bitmap yourBitmap =
                    MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri);
            resized = Bitmap.createScaledBitmap(yourBitmap, width, height, true);
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            resized.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            imageInByte1 = stream.toByteArray();
            lengthbmp = imageInByte1.length / 1024;
            Log.d("lengthbmplengthb" ,String.valueOf(lengthbmp));
            Log.d("yourBitmap" , String.valueOf(yourBitmap.getByteCount()));

        }catch (Exception e) {

        }
        return resized;
    }

}