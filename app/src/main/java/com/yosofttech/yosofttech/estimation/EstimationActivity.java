package com.yosofttech.yosofttech.estimation;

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
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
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
import com.google.gson.internal.$Gson$Types;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.business.CatalogueModel;
import com.yosofttech.yosofttech.business.EditCatalogueActivity;
import com.yosofttech.yosofttech.common.Confirm;

import java.io.IOException;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

public class EstimationActivity extends BaseActivity {

    private EditText txtMenuName,txtMenuText,txtProductPrice,txtOfferPrice,txtDeliveryTime,
            txtAppUrl,txtServiceCategory,txtDeliveryChargeAmount;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = EstimationActivity.class.getSimpleName();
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
    int totalAmount=100;
    EstimationModel estimationModel = new EstimationModel();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.estimation_activity);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        TextView mTitle = (TextView) toolbar.findViewById(R.id.toolbar_title);
        TextView subtitle = (TextView) toolbar.findViewById(R.id.toolbar_right_subtitle);
        TextView amount = (TextView) toolbar.findViewById(R.id.toolbar_amount);

        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Estimation");
        //recyclerView = (RecyclerView) findViewById(R.id.recycler);

        Bundle data = getIntent().getExtras();
        //lookupModel = (LookupModel) data.getParcelable("lookupModel");

        //getSupportActionBar().setTitle("Add Menu for " + lookupModel.getLookupName());

        auth = FirebaseAuth.getInstance();

        CheckBox checkBox = (CheckBox) findViewById(R.id.checkBox_basic);
        checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setLogin1("Y");
                    totalAmount = totalAmount + 25;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setLogin1("N");
                    totalAmount = totalAmount - 25;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxGoogle = (CheckBox) findViewById(R.id.checkBox_google);
        checkBoxGoogle.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setLogin2("Y");
                    totalAmount = totalAmount + 20;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setLogin2("N");
                    totalAmount = totalAmount - 20;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxOtp = (CheckBox) findViewById(R.id.checkBox_otp);
        checkBoxOtp.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setLogin3("Y");
                    totalAmount = totalAmount + 50;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setLogin3("N");
                    totalAmount = totalAmount - 50;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxSimplePage = (CheckBox) findViewById(R.id.checkBox_simple_page);
        checkBoxSimplePage.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setDesign1("Y");
                    totalAmount = totalAmount + 50;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setDesign1("N");
                    totalAmount = totalAmount - 50;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxModeratePage = (CheckBox) findViewById(R.id.checkBox_moderate_page);
        checkBoxModeratePage.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setDesign2("Y");
                    totalAmount = totalAmount + 100;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setDesign2("N");
                    totalAmount = totalAmount - 100;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxComplexPage = (CheckBox) findViewById(R.id.checkBox_complex_page);
        checkBoxComplexPage.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setDesign3("Y");
                    totalAmount = totalAmount + 200;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setDesign3("N");
                    totalAmount = totalAmount - 200;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxGoogleMap = (CheckBox) findViewById(R.id.checkBox_google_map);
        checkBoxGoogleMap.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setThirdParty1("Y");
                    totalAmount = totalAmount + 50;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setThirdParty1("N");
                    totalAmount = totalAmount - 50;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxMedia = (CheckBox) findViewById(R.id.checkBox_media);
        checkBoxMedia.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setThirdParty2("Y");
                    totalAmount = totalAmount + 100;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setThirdParty2("N");
                    totalAmount = totalAmount - 100;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });


        CheckBox checkBoxPayments = (CheckBox) findViewById(R.id.checkBox_payments);
        checkBoxPayments.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setThirdParty3("Y");
                    totalAmount = totalAmount + 200;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setThirdParty1("N");
                    totalAmount = totalAmount - 200;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxGoogleDatabase = (CheckBox) findViewById(R.id.checkBox_google_database);
        checkBoxGoogleDatabase.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setDatabase1("Y");
                    totalAmount = totalAmount + 30;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setDatabase1("N");
                    totalAmount = totalAmount - 30;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxExistingDatabase = (CheckBox) findViewById(R.id.checkBox_existing_database);
        checkBoxExistingDatabase.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setDatabase2("Y");
                    totalAmount = totalAmount + 100;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setDatabase2("N");
                    totalAmount = totalAmount - 100;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxOtherDatabase = (CheckBox) findViewById(R.id.checkBox_other_database);
        checkBoxOtherDatabase.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setDatabase3("Y");
                    totalAmount = totalAmount + 100;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setDatabase3("N");
                    totalAmount = totalAmount - 100;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxSimpleNotification = (CheckBox) findViewById(R.id.checkBox_simple_notification);
        checkBoxSimpleNotification.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setNotification1("Y");
                    totalAmount = totalAmount + 30;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setNotification1("N");
                    totalAmount = totalAmount - 30;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxTransactionNotification = (CheckBox) findViewById(R.id.checkBox_transaction_notification);
        checkBoxTransactionNotification.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setNotification2("Y");
                    totalAmount = totalAmount + 50;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setNotification2("N");
                    totalAmount = totalAmount - 50;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxBroadcastNotification = (CheckBox) findViewById(R.id.checkBox_broadcast_notification);
        checkBoxBroadcastNotification.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setNotification3("Y");
                    totalAmount = totalAmount + 50;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setNotification3("N");
                    totalAmount = totalAmount - 50;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxSMSSimpleNotification = (CheckBox) findViewById(R.id.checkBox_sms_simple_notification);
        checkBoxSMSSimpleNotification.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setSms1("Y");
                    totalAmount = totalAmount + 10;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setSms1("N");
                    totalAmount = totalAmount - 10;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBoxSMSTransNotification = (CheckBox) findViewById(R.id.checkBox_sms_trans_notification);
        checkBoxSMSTransNotification.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setSms2("Y");
                    totalAmount = totalAmount + 20;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setSms2("N");
                    totalAmount = totalAmount - 20;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBox_sms_broadcast_notification = (CheckBox) findViewById(R.id.checkBox_sms_broadcast_notification);
        checkBox_sms_broadcast_notification.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setSms3("Y");
                    totalAmount = totalAmount + 20;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setSms3("N");
                    totalAmount = totalAmount - 20;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });



        CheckBox checkBox_one_time = (CheckBox) findViewById(R.id.checkBox_one_time);
        checkBox_one_time.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setInAppPurchase1("Y");
                    totalAmount = totalAmount + 10;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setInAppPurchase1("N");
                    totalAmount = totalAmount - 10;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBox_in_app_periodical = (CheckBox) findViewById(R.id.checkBox_in_app_periodical);
        checkBox_in_app_periodical.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setInAppPurchase2("Y");
                    totalAmount = totalAmount + 20;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setInAppPurchase2("N");
                    totalAmount = totalAmount - 20;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBox_in_app_as_and_when = (CheckBox) findViewById(R.id.checkBox_in_app_as_and_when);
        checkBox_in_app_as_and_when.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setInAppPurchase3("Y");
                    totalAmount = totalAmount + 20;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setInAppPurchase3("N");
                    totalAmount = totalAmount - 20;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBox_google_ads = (CheckBox) findViewById(R.id.checkBox_google_ads);
        checkBox_google_ads.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setEarning1("Y");
                    totalAmount = totalAmount + 10;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setEarning1("N");
                    totalAmount = totalAmount - 10;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        CheckBox checkBox_facebook_ads = (CheckBox) findViewById(R.id.checkBox_facebook_ads);
        checkBox_facebook_ads.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setEarning2("Y");
                    totalAmount = totalAmount + 20;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setEarning2("N");
                    totalAmount = totalAmount - 20;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });
        CheckBox checkBox_start_ads = (CheckBox) findViewById(R.id.checkBox_start_ads);
        checkBox_start_ads.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if(isChecked==true) {
                    estimationModel.setEarning3("Y");
                    totalAmount = totalAmount + 10;
                    amount.setText("$ " + String.valueOf(totalAmount));
                } else {
                    estimationModel.setEarning3("N");
                    totalAmount = totalAmount - 10;
                    amount.setText("$ "+ String.valueOf(totalAmount));
                }
            }
        });

        Button next_button = (Button) findViewById(R.id.next_button);
        next_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(EstimationActivity.this, DetailsConfirmActivity.class);
                estimationModel.setTotalAmount(totalAmount);
                intent.putExtra("estimationModel",estimationModel);
                startActivity(intent);
            }
        });


        //getSociety(false);
        //recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false));

        imageView = (ImageView) findViewById(R.id.imageView);

        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showFileChooser();
            }
        });

        progressBar = (ProgressBar) findViewById(R.id.progressBar);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 100);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
        }
        
        storageReference = FirebaseStorage.getInstance().getReference();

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