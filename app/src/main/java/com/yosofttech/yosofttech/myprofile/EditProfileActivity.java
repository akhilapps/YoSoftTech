package com.yosofttech.yosofttech.myprofile;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.login.LoginActivity;
import com.yosofttech.yosofttech.registration.LoginUserModel;

import java.util.ArrayList;

public class EditProfileActivity extends BaseActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener {

    private EditText inputName, inputMobile, inputAddressLine1 , inputEmail,inputPinCode,inputAddressLine2;
    private Button btnSignUp;
    TextView inputmsg;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = EditProfileActivity.class.getSimpleName();
    Spinner spinner,inputType;
    String tenantMapping;
    private DatabaseReference mFirebaseDatabase;
    private FirebaseDatabase mFirebaseInstance;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        /*requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);*/

        setContentView(R.layout.activity_edit_profile);

        //Get Firebase auth instance
        auth = FirebaseAuth.getInstance();

        SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        String name = sharedpreferences.getString("name",null);
        String email = sharedpreferences.getString("email",null);
        String mobile = sharedpreferences.getString("mobile",null);
        //Toast.makeText(getApplicationContext(), tenantMapping, Toast.LENGTH_SHORT).show();
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        TextView mTitle = (TextView) toolbar.findViewById(R.id.toolbar_title);
        setSupportActionBar(toolbar);
        mTitle.setText("Update Profile Details");

        getSupportActionBar().setDisplayShowTitleEnabled(false);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //setTitle("");
        inputmsg = (TextView) findViewById(R.id.msg);
        inputName = (EditText) findViewById(R.id.name);
        inputMobile = (EditText) findViewById(R.id.mobile);
        inputEmail = (EditText) findViewById(R.id.email);
        inputAddressLine1 = (EditText) findViewById(R.id.addressLine1);
        inputAddressLine2 = (EditText) findViewById(R.id.addressLine2);
        inputPinCode = (EditText) findViewById(R.id.pinCode);
        btnSignUp = (Button) findViewById(R.id.sign_up_button);
        progressBar = (ProgressBar) findViewById(R.id.progressBar);

        inputName.setEnabled(false);
        inputEmail.setEnabled(false);
        getUserProfile();

        btnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final String name = inputName.getText().toString().trim();
                final String mobile = inputMobile.getText().toString().trim();
                final String email = inputEmail.getText().toString().trim();
                final String address1 = inputAddressLine1.getText().toString().trim();
                final String address2 = inputAddressLine2.getText().toString().trim();
                final String pinCode = inputPinCode.getText().toString().trim();



                if (TextUtils.isEmpty(address1)) {
                    Toast.makeText(getApplicationContext(), "Enter address 1.!", Toast.LENGTH_SHORT).show();
                    inputAddressLine1.setError("Enter address 1.!");
                    inputAddressLine1.requestFocus(address1.length());
                    return;
                }
                if (TextUtils.isEmpty(address2)) {
                    Toast.makeText(getApplicationContext(), "Enter address 2.!", Toast.LENGTH_SHORT).show();
                    inputAddressLine1.setError("Enter address 2.!");
                    inputAddressLine1.requestFocus(address2.length());
                    return;
                }
                progressBar.setVisibility(View.VISIBLE);
                InputMethodManager imm = (InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(btnSignUp.getWindowToken(), 0);

                updateUser(mobile, email, address1, address2,pinCode);
                updateProfileName(name);
                Intent intent = new Intent(EditProfileActivity.this, Confirm.class);
                intent.putExtra("Message", "Thanks for Updating your profile.");
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        progressBar.setVisibility(View.GONE);
    }

    private void updateUser(String mobile, String email, String address1, String address2,String pinCode) {

        DatabaseReference scoresRef = FirebaseDatabase.getInstance().getReference("USER_MASTER").child(email.replace(".", ""));
        //scoresRef.keepSynced(true);
        scoresRef.child("addressLine1").setValue(address1);
        scoresRef.child("addressLine2").setValue(address2);
        scoresRef.child("pinCode").setValue(pinCode);
        scoresRef.child("mobile").setValue(mobile);
        //scoresRef.child("possessionType").setValue(possessionType);
        //scoresRef.child("tenantMapping").setValue("Y");
    }





    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String selectedItem = parent.getItemAtPosition(position).toString();
        switch (selectedItem) {
            case "Select one ServiceProduct":
                break;
            case "Samsung":
                //Toast.makeText(getApplicationContext(), selectedItem + " in Korean means 3 Stars!", Toast.LENGTH_SHORT).show();
                break;
        }
    }


    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }
    @Override
    public void onClick(View view) {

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


    public ArrayList getUserProfile() {

        final ArrayList<LoginUserModel> usr = new ArrayList<LoginUserModel>();
        //product.add("Please select Order");
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = database.getReference("USER_MASTER");

        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.

                for(DataSnapshot dataSnapshot1 :dataSnapshot.getChildren()){
                    LoginUserModel value = dataSnapshot1.getValue(LoginUserModel.class);
                    if (auth.getCurrentUser().getEmail().equalsIgnoreCase(value.getEmail())) {
                    inputName.setText(value.getName());
                    inputMobile.setText(value.getMobile());
                    inputAddressLine1.setText(value.getAddressLine1());
                    inputEmail.setText(value.getEmail());
                    inputAddressLine2.setText(value.getAddressLine2());
                    inputPinCode.setText(value.getPinCode());
                    }}
            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e(TAG, "Failed to read user", error.toException());
            }
        });

        return usr;
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}