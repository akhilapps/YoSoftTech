package com.yosofttech.yosofttech.business;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.Manifest;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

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
import com.yosofttech.yosofttech.common.Confirm;

import java.io.IOException;
import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

public class AddCatalogueActivity extends BaseActivity {

    private EditText txtMenuName,txtMenuText,txtProductPrice,txtOfferPrice,txtDeliveryTime,
            txtAppUrl,txtServiceCategory,txtDeliveryChargeAmount;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = AddCatalogueActivity.class.getSimpleName();
    private String serviceName,serviceId;
    private ImageView imageView;
    private static final int PICK_IMAGE_REQUEST = 234;
    private static final int PICK_PDF_REQUEST = 235;
    //uri to store file
    private Uri filePath=null,pdfPath=null;
    boolean flag;
    //LookupModel lookupModel;
    private final int requestCode = 20;
    //firebase objects
    private StorageReference storageReference;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.add_catalouge_activity);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Add Product");
        //recyclerView = (RecyclerView) findViewById(R.id.recycler);

        Bundle data = getIntent().getExtras();
        //lookupModel = (LookupModel) data.getParcelable("lookupModel");

        //getSupportActionBar().setTitle("Add Menu for " + lookupModel.getLookupName());

        auth = FirebaseAuth.getInstance();

        //getSociety(false);
        //recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));

        imageView = (ImageView) findViewById(R.id.imageView);

        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showFileChooser();
            }
        });

         txtMenuName = (EditText) findViewById(R.id.name);
         txtMenuText = (EditText) findViewById(R.id.description);
         txtProductPrice = (EditText) findViewById(R.id.txt_product_price);
         txtOfferPrice = (EditText) findViewById(R.id.txt_offer_price);
         txtDeliveryTime = (EditText) findViewById(R.id.txt_delivery_time);

        txtAppUrl = (EditText) findViewById(R.id.txt_app_url);
        txtServiceCategory = (EditText) findViewById(R.id.txt_service_category);
        txtDeliveryChargeAmount = (EditText) findViewById(R.id.txt_delivery_Charge_amount);

        progressBar = (ProgressBar) findViewById(R.id.progressBar);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 100);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
        }
        
        storageReference = FirebaseStorage.getInstance().getReference();


        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final String name = txtMenuName.getText().toString().trim();
                final String description = txtMenuText.getText().toString().trim();
                final String productPrice = txtProductPrice.getText().toString().trim();
                final String offerPrice = txtOfferPrice.getText().toString().trim();
                final String deliveryTime = txtDeliveryTime.getText().toString().trim();
                final String appURL = txtAppUrl.getText().toString().trim();
                final String serviceCategory = txtServiceCategory.getText().toString().trim();
                final String deliveryChargeAmount = txtDeliveryChargeAmount.getText().toString().trim();

                if (TextUtils.isEmpty(name)) {
                    Toast.makeText(getApplicationContext(), "Enter Product Name!", Toast.LENGTH_SHORT).show();
                    txtMenuName.setError("Enter Product Name!");
                    txtMenuName.requestFocus(name.length());
                    return;
                }

                CatalogueModel catalogueModel = new CatalogueModel();
                catalogueModel.setName(name);
                catalogueModel.setServiceId("");
                catalogueModel.setCatalogueText(description);
                catalogueModel.setDeliveryTime(deliveryTime);
                if(!TextUtils.isEmpty(productPrice)) {
                    catalogueModel.setProductPrice(Double.parseDouble(productPrice));
                }
                if(!TextUtils.isEmpty(offerPrice)) {
                    catalogueModel.setOfferPrice(Double.parseDouble(offerPrice));
                }
                if (!TextUtils.isEmpty(appURL)) {
                    catalogueModel.setAppURL(appURL);
                }
                if (!TextUtils.isEmpty(serviceCategory)) {
                    catalogueModel.setServiceCategory(serviceCategory);
                }
                catalogueModel.setCreatedDate(getCurrentDate());
                //catalogueModel.setLastUpdatedDate(getCurrentDate());
                //catalogueModel.setLastUpdatedTime(getCurrentTime());
                catalogueModel.setCreatedBy(auth.getCurrentUser().getEmail());
                catalogueModel.setStatus(Constants.STATUS_APPROVED);
                //catalogueModel.setMenuOnline("N");
                //catalogueModel.setWhatsAppMode("N");
                catalogueModel.setDisplaySeq(99);
                    //menuModel.setPinCode(service.getPinCode());
                    //menuModel.setSearchKeyBySocietySubCat(societyArrayList.get(i).getSocietyId() + lookupModel.getLookupName());
                    //menuModel.setSearchKeyByServiceIdMenuFor(service.getServiceID() + lookupModel.getLookupName());
                    if (filePath==null) {
                        Toast.makeText(getApplicationContext(), "Please select product photo!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    boolean success;
                    success = addCatalogue(catalogueModel);
                    Intent intent = new Intent(AddCatalogueActivity.this, Confirm.class);
                    intent.putExtra("Message", "Product successfully added into catalogue");
                    startActivity(intent);
                    finish();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        progressBar.setVisibility(View.GONE);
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
        } else if (requestCode == PICK_PDF_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            pdfPath = data.getData();
        }else {
            if (data!=null) {
                Bitmap bitmap = (Bitmap) data.getExtras().get("data");
                imageView.setImageBitmap(bitmap);
            }
        }
    }

    public String getFileExtension(Uri uri) {
        ContentResolver cR = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(cR.getType(uri));
    }



  /*  public String getFileExtension(Uri uri) {
        return uri.toString().substring(uri.toString().lastIndexOf("."));
    }*/

    private boolean addCatalogue(CatalogueModel catalogueModel) {
        //mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_PRODUCT);
        //mDatabase.keepSynced(true);
        if (filePath != null) {
            //displaying progress dialog while image is uploading
            final ProgressDialog progressDialog = new ProgressDialog(this);
            progressDialog.setTitle("Uploading");
            //progressDialog.show();
            //getting the storage reference
            final StorageReference sRef = storageReference.child(Constants.STORAGE_PATH_PRODUCT + catalogueModel.getName() + "." + getFileExtension(filePath));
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
                            catalogueModel.setCatalogueImage(photoStringLink);
                            mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_PRODUCT);
                            String menuID = mDatabase.push().getKey();
                            catalogueModel.setCatalogueId(menuID);
                            mDatabase.child(menuID).setValue(catalogueModel);
                        }

                    } else {
                        // Handle failures
                        // ...
                    }
                }
            });
        } else {


            /*ServiceMenuDao serviceMenuDao = new ServiceMenuDao();
            serviceMenuDao.addServiceCatalogue(catalogueModel);*/
        }
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}