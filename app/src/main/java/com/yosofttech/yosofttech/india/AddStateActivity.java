package com.yosofttech.yosofttech.india;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.appcompat.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.google.firebase.auth.FirebaseAuth;

import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.common.Confirm;
import com.yosofttech.yosofttech.dao.StateDao;
import com.yosofttech.yosofttech.model.State;
import java.io.IOException;



public class AddStateActivity extends BaseActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener {

    private EditText stateName,stateDesc;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = AddStateActivity.class.getSimpleName();
    private Button buttonChoose,addButton;
    private ImageView imageView;
    private static final int PICK_IMAGE_REQUEST = 234;
    //uri to store file
    private Uri filePath;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_state);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Create State");

        auth = FirebaseAuth.getInstance();

            stateName = (EditText) findViewById(R.id.name);
            stateDesc = (EditText) findViewById(R.id.description);
            imageView = (ImageView) findViewById(R.id.imageView);
            buttonChoose = (Button) findViewById(R.id.buttonChoose);
            buttonChoose.setOnClickListener(this);
            addButton = (Button) findViewById(R.id.add_button);

            progressBar = (ProgressBar) findViewById(R.id.progressBar);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 100);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
        }

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final String name = stateName.getText().toString().trim();
                final String desc = stateDesc.getText().toString().trim();

                if (TextUtils.isEmpty(name)) {
                    Toast.makeText(getApplicationContext(), "Enter State Name!", Toast.LENGTH_SHORT).show();
                    stateName.setError("Enter State Name!");
                    stateName.requestFocus(name.length());
                    return;
                }
                if (TextUtils.isEmpty(desc)) {
                    Toast.makeText(getApplicationContext(), "Enter State Description .!", Toast.LENGTH_SHORT).show();
                    stateDesc.setError("Enter State Description .!");
                    stateDesc.requestFocus(desc.length());
                    return;
                }
                State state = new State();
                state.setName(name);
                state.setShortName(desc);
                state.setCreatedDate((new java.util.Date()).toString());
                state.setCreatedBy(auth.getCurrentUser().getEmail());
                state.setStatus(Constants.STATUS_APPROVAL_PENDING);
                state.setField1("");
                state.setField2("");
                state.setField3("");
                state.setField4("");
                state.setField5("");
                StateDao stateDao = new StateDao();
                boolean success = stateDao.addState(state,filePath);
                if (success) {
                    Intent intent = new Intent(AddStateActivity.this, Confirm.class);
                    intent.putExtra("Message", "State Successfully Created.");
                    startActivity(intent);
                    finish();
                }

            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        progressBar.setVisibility(View.GONE);
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        String selectedItem = parent.getItemAtPosition(position).toString();
        switch (selectedItem) {
            case "Select one State":
                break;
            case "Samsung":
                //Toast.makeText(getApplicationContext(), selectedItem + " in Korean means 3 Stars!", Toast.LENGTH_SHORT).show();
                break;
        }
    }


    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    private void showFileChooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            filePath = data.getData();
            Log.i("filePath", filePath.toString());
            try {
                if (filePath != null) {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), filePath);
                    imageView.setImageBitmap(bitmap);
                } else {
                    Bitmap bitmap = (Bitmap) data.getExtras().get("data");
                    imageView.setImageBitmap(bitmap);
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            if (data!=null) {
                Bitmap bitmap = (Bitmap) data.getExtras().get("data");
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    /*public String getFileExtension(Uri uri) {
        ContentResolver cR = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(cR.getType(uri));
    }*/

    public String getFileExtension(Uri uri) {
        System.out.println("uriuriuriuri" + uri.toString());
        return uri.toString().substring(uri.toString().lastIndexOf("."));
    }

    @Override
    public void onClick(View view) {
        if (view == buttonChoose) {
            showFileChooser();
        } /*else if (view == buttonUpload) {
            uploadFile();
        } else if (view == textViewShow) {

        }*/
    }
    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}