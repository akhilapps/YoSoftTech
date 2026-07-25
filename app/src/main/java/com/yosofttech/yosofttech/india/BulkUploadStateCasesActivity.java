package com.yosofttech.yosofttech.india;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.Toast;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.common.Confirm;
import com.yosofttech.yosofttech.model.ServiceType;
import com.yosofttech.yosofttech.model.State;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class BulkUploadStateCasesActivity extends BaseActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener {

    private EditText offerName,offerDesc,actualPrice,offerPrice;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = BulkUploadStateCasesActivity.class.getSimpleName();
    private String serviceName,serviceId;
    private Button buttonChoose,add_button;
    private ImageView imageView;
    private static final int PICK_IMAGE_REQUEST = 234;
    //uri to store file
    private Uri filePath;
    boolean flag;
    Spinner spinner;
    private final int requestCode = 20;
    //firebase objects
    private StorageReference storageReference;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_state);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);

        serviceName= getIntent().getStringExtra("serviceName");
        serviceId= getIntent().getStringExtra("serviceId");

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(serviceName);
        getSupportActionBar().setSubtitle("Create State");
       // getSupportActionBar().setHomeAsUpIndicator(R.drawable.ic_action_back);
        //getSupportActionBar().setIcon(R.drawable.ic_action_offer);

        auth = FirebaseAuth.getInstance();

        buttonChoose = (Button) findViewById(R.id.buttonChoose);
        buttonChoose.setOnClickListener(this);

        imageView = (ImageView) findViewById(R.id.imageView);

         offerName = (EditText) findViewById(R.id.name);
         offerDesc = (EditText) findViewById(R.id.description);
        add_button = (Button) findViewById(R.id.add_button);
        progressBar = (ProgressBar) findViewById(R.id.progressBar);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 100);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
        }


        storageReference = FirebaseStorage.getInstance().getReference();

        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_STATE);

        add_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final String name = offerName.getText().toString().trim();
                final String desc = offerDesc.getText().toString().trim();

                if (TextUtils.isEmpty(name)) {
                    Toast.makeText(getApplicationContext(), "Enter State Name!", Toast.LENGTH_SHORT).show();
                    offerName.setError("Enter State Name!");
                    offerName.requestFocus(name.length());
                    return;
                }
                if (TextUtils.isEmpty(desc)) {
                    Toast.makeText(getApplicationContext(), "Enter State Description .!", Toast.LENGTH_SHORT).show();
                    offerDesc.setError("Enter State Description .!");
                    offerDesc.requestFocus(desc.length());
                    return;
                }
                State product = new State();
                product.setName(name);
                //product.setDesc(desc);
                product.setCreatedDate((new java.util.Date()).toString());
                product.setCreatedBy(auth.getCurrentUser().getEmail());
                product.setStatus(Constants.STATUS_APPROVAL_PENDING);
                product.setStateId(serviceId);
                boolean success = addProduct(product);
                if (success) {
                    Intent intent = new Intent(BulkUploadStateCasesActivity.this, Confirm.class);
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

    private boolean addProduct(final State product) {
        //mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_PRODUCT);
        //mDatabase.keepSynced(true);
        if (filePath != null) {
            //displaying progress dialog while image is uploading
            final ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setTitle("Uploading");
            //progressDialog.show();
            //getting the storage reference
            final StorageReference sRef = storageReference.child(Constants.STORAGE_PATH_INDIA_STATE + product.getName() + "." + getFileExtension(filePath));
            Log.i("storageReference",storageReference.toString());
            flag = false;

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
                            System.out.println("Upload " + photoStringLink);
                            product.setImageId(photoStringLink);
                            String uploadId = mDatabase.push().getKey();
                            product.setStateId(uploadId);
                            mDatabase.child(uploadId).setValue(product);
                        }

                    } else {
                        // Handle failures
                        // ...
                    }
                }
            });
        } else {
            String uploadId = mDatabase.push().getKey();
            product.setStateId(uploadId);
            mDatabase.child(uploadId).setValue(product);
        }
        return true;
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

    private static List<String> get() {
        //List<ServiceType> notes
        final List<String> notes = new ArrayList<>();
        notes.add("Select Food Type");
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference("SERVICE_TYPE");
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                Log.i("dataSnapshot", dataSnapshot.toString());
                for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                    Log.i("dataSnapshot1", dataSnapshot1.toString());
                    ServiceType value = dataSnapshot1.getValue(ServiceType.class);
                    notes.add(value.getServiceTypeName());
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
        return notes;
    }
}