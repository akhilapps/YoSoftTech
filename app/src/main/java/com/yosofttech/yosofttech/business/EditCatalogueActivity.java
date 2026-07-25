package com.yosofttech.yosofttech.business;

import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.OnProgressListener;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.common.Confirm;
import com.yosofttech.yosofttech.home1.MainActivity;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.Toolbar;
import butterknife.BindView;
import butterknife.ButterKnife;

public class EditCatalogueActivity extends BaseActivity implements View.OnClickListener {

    byte[] imageInByte1;
    private ImageView imageView1,imageView2,imageView3,imageView4,imageView5,imageView6;

    private static final int PICK_IMAGE_REQUEST_1 = 100;
    private static final int PICK_IMAGE_REQUEST_2= 200;
    private static final int PICK_IMAGE_REQUEST_3 = 300;
    private static final int PICK_IMAGE_REQUEST_4 = 400;
    private static final int PICK_IMAGE_REQUEST_5 = 500;
    private static final int PICK_IMAGE_REQUEST_6 = 600;

    private Button btnUpload;
    private ProgressBar progressBar;
    //firebase objects
    private StorageReference storageReference;
    private DatabaseReference mDatabase;
    private FirebaseAuth auth;
    private ArrayList<Uri> uriList = new ArrayList<>();

    Bitmap reSizedBitmap1=null;
    Bitmap reSizedBitmap2=null;
    Bitmap reSizedBitmap3=null;
    Bitmap reSizedBitmap4=null;
    Bitmap reSizedBitmap5=null;
    Bitmap reSizedBitmap6=null;
    int i=0;
    //String eventId;
    CatalogueModel catalogueModel;
    ArrayList<ProductPhotoModel> productPhotoModels = new ArrayList<>();
    @BindView(R.id.bottom_sheet_catalogue_modification)
    LinearLayout layoutBottomSheet;
    BottomSheetBehavior sheetBehavior;
    LinearLayout bottomSheet;
    boolean image1=false;
    boolean image2=false;
    boolean image3=false;
    boolean image4=false;
    boolean image5=false;
    boolean image6=false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.edit_catalogue_activity);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Edit Catalogue");

        auth = FirebaseAuth.getInstance();
        ButterKnife.bind(this);

        sheetBehavior = BottomSheetBehavior.from(layoutBottomSheet);
        bottomSheet = (LinearLayout) findViewById(R.id.bottom_sheet_catalogue_modification);

        //bottom_sheet.setVisibility(View.GONE);
        ImageView imageRemove = (ImageView) bottomSheet.findViewById(R.id.image_remove);
        ImageView imageGallery = (ImageView) bottomSheet.findViewById(R.id.image_gallery);
        TextView txtEditImage = (TextView) bottomSheet.findViewById(R.id.txt_edit_image);


        bottomSheet.setVisibility(View.GONE);


        imageRemove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(image1==true) {
                    imageView1.setImageResource(R.drawable.ic_image_ash_24dp);
                    if (productPhotoModels.size() > 0) {
                        productPhotoModels.get(0).setFullImageUrl(null);
                    }
                }
                if(image2==true) {
                    imageView2.setImageResource(R.drawable.ic_image_ash_24dp);
                    if (productPhotoModels.size() > 1) {
                        productPhotoModels.get(1).setFullImageUrl(null);
                    }
                }
                if(image3==true) {
                    imageView3.setImageResource(R.drawable.ic_image_ash_24dp);
                    if (productPhotoModels.size() > 2) {
                        productPhotoModels.get(2).setFullImageUrl(null);
                    }
                }
                if(image4==true) {
                    imageView4.setImageResource(R.drawable.ic_image_ash_24dp);
                    if (productPhotoModels.size() > 3) {
                        productPhotoModels.get(3).setFullImageUrl(null);
                    }
                }
                if(image5==true) {
                    imageView5.setImageResource(R.drawable.ic_image_ash_24dp);
                    if (productPhotoModels.size() > 4) {
                        productPhotoModels.get(4).setFullImageUrl(null);
                    }
                }
                if(image6==true) {
                    imageView6.setImageResource(R.drawable.ic_image_ash_24dp);
                    if (productPhotoModels.size() > 5) {
                        productPhotoModels.get(5).setFullImageUrl(null);
                    }
                }
            }
        });

        imageGallery.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(image1==true)
                    showFileChooser(PICK_IMAGE_REQUEST_1);
                if(image2==true)
                    showFileChooser(PICK_IMAGE_REQUEST_2);
                if(image3==true)
                    showFileChooser(PICK_IMAGE_REQUEST_3);
                if(image4==true)
                    showFileChooser(PICK_IMAGE_REQUEST_4);
                if(image5==true)
                    showFileChooser(PICK_IMAGE_REQUEST_5);
                if(image6==true)
                    showFileChooser(PICK_IMAGE_REQUEST_6);

            }
        });


        Bundle data = getIntent().getExtras();
        catalogueModel = (CatalogueModel) data.getParcelable("catalogueModel");
        getCataloguePhotos(catalogueModel.getCatalogueId());
        //capturedImageButton = (Button) findViewById(R.id.photo_button);
        imageView1 = (ImageView) findViewById(R.id.imageView1);
        imageView2 = (ImageView) findViewById(R.id.imageView2);
        imageView3 = (ImageView) findViewById(R.id.imageView3);
        imageView4 = (ImageView) findViewById(R.id.imageView4);
        imageView5 = (ImageView) findViewById(R.id.imageView5);
        imageView6 = (ImageView) findViewById(R.id.imageView6);

        imageView1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                image1=true;
                image2=false;
                image3=false;
                image4=false;
                image5=false;
                image6=false;
                if(bottomSheet.getVisibility()==View.VISIBLE) {
                    bottomSheet.setVisibility(View.GONE);
                } else if(bottomSheet.getVisibility()==View.GONE) {
                    txtEditImage.setText("Edit Image One");
                    bottomSheet.setVisibility(View.VISIBLE);
                }
            }
        });

        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                image1=false;
                image2=true;
                image3=false;
                image4=false;
                image5=false;
                image6=false;

                if(bottomSheet.getVisibility()==View.VISIBLE) {
                    bottomSheet.setVisibility(View.GONE);
                } else if(bottomSheet.getVisibility()==View.GONE) {
                    txtEditImage.setText("Edit Image Two");
                    bottomSheet.setVisibility(View.VISIBLE);
                }
            }
        });

        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                image1=false;
                image2=false;
                image3=true;
                image4=false;
                image5=false;
                image6=false;

                if(bottomSheet.getVisibility()==View.VISIBLE) {
                    bottomSheet.setVisibility(View.GONE);
                } else if(bottomSheet.getVisibility()==View.GONE) {
                    txtEditImage.setText("Edit Image Three");
                    bottomSheet.setVisibility(View.VISIBLE);
                }
            }
        });

        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                image1=false;
                image2=false;
                image3=false;
                image4=true;
                image5=false;
                image6=false;

                if(bottomSheet.getVisibility()==View.VISIBLE) {
                    bottomSheet.setVisibility(View.GONE);
                } else if(bottomSheet.getVisibility()==View.GONE) {
                    txtEditImage.setText("Edit Image Four");
                    bottomSheet.setVisibility(View.VISIBLE);
                }
            }
        });

        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                image1=false;
                image2=false;
                image3=false;
                image4=false;
                image5=true;
                image6=false;

                if(bottomSheet.getVisibility()==View.VISIBLE) {
                    bottomSheet.setVisibility(View.GONE);
                } else if(bottomSheet.getVisibility()==View.GONE) {
                    txtEditImage.setText("Edit Image Five");
                    bottomSheet.setVisibility(View.VISIBLE);
                }
            }
        });

        imageView6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                image1=false;
                image2=false;
                image3=false;
                image4=false;
                image5=false;
                image6=true;
                if(bottomSheet.getVisibility()==View.VISIBLE) {
                    bottomSheet.setVisibility(View.GONE);
                } else if(bottomSheet.getVisibility()==View.GONE) {
                    txtEditImage.setText("Edit Image Six");
                    bottomSheet.setVisibility(View.VISIBLE);
                }
            }
        });




        EditText name = (EditText) findViewById(R.id.name);
        name.setText(catalogueModel.getName());
        EditText txtDescription = (EditText) findViewById(R.id.description);
        txtDescription.setText(catalogueModel.getCatalogueText());

        EditText txtProductPrice = (EditText) findViewById(R.id.txt_product_price);
        txtProductPrice.setText(String.valueOf(String.format("%.2f", catalogueModel.getProductPrice())));

        EditText txtOfferPrice = (EditText) findViewById(R.id.txt_offer_price);
        txtOfferPrice.setText(String.valueOf(String.format("%.2f", catalogueModel.getOfferPrice())));

        EditText txtDeliveryTime = (EditText) findViewById(R.id.txt_delivery_time);
        txtDeliveryTime.setText(String.valueOf(catalogueModel.getDeliveryTime()));

        EditText txtFixDeliveryCharge = (EditText) findViewById(R.id.txt_fix_delivery_Charge);
        txtFixDeliveryCharge.setText(String.valueOf(catalogueModel.getFixedDeliveryCharge()));
        EditText txtDeliveryChargeOnAmount = (EditText) findViewById(R.id.txt_delivery_Charge_on_amount);
        txtDeliveryChargeOnAmount.setText(String.valueOf(catalogueModel.getAmountLessThen()));
        EditText txtDeliveryChargeAmount = (EditText) findViewById(R.id.txt_delivery_Charge_amount);
        txtDeliveryChargeAmount.setText(String.valueOf(catalogueModel.getDeliveryCharge()));





        btnUpload = (Button) findViewById(R.id.sign_up_button);
        btnUpload.setVisibility(View.GONE);
        progressBar = (ProgressBar) findViewById(R.id.progressBar);

         //myRef = FirebaseDatabase.getInstance().getReference("link");

        /*
        btnUpload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                progressBar.setVisibility(View.VISIBLE);
                ProductPhotoModel productPhotoModel = new ProductPhotoModel();
                productPhotoModel.setCreatedDate((new java.util.Date()).toString());
                productPhotoModel.setCreatedBy(auth.getCurrentUser().getEmail());
                //productPhotoModel.setServiceId(value.getServiceId());
                productPhotoModel.setProductId(eventId);
                productPhotoModel.setStatus(Constants.STATUS_APPROVED);

                Handler handler1 = new Handler();
                for (int i=1;i<=uriList.size();i++) {
                    Uri uri = uriList.get(i-1);

                    int k=i;
                    handler1.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            addProductPhoto(productPhotoModel,uri,"",k);
                            //addFullPhoto(uri, productPhotoModel);
                        }
                    }, 1000 * i);
                }
                Intent intent = new Intent(getApplicationContext(), Confirm.class);
                intent.putExtra("Message", "Your Menu has been added successfully. It will take some time to active. You will get call/sms/whatapp notifications once it is approved");
                intent.putExtra("type", "SC");
                startActivity(intent);
            }

        });*/

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progressBar.setVisibility(View.VISIBLE);

                catalogueModel.setName(name.getText().toString());
                catalogueModel.setCatalogueText(txtDescription.getText().toString());
                catalogueModel.setProductPrice(Double.parseDouble(txtProductPrice.getText().toString()));
                if(!TextUtils.isEmpty(txtOfferPrice.getText().toString())) {
                    catalogueModel.setOfferPrice(Double.parseDouble(txtOfferPrice.getText().toString()));
                } else {
                    catalogueModel.setOfferPrice(Double.parseDouble("0"));
                }
                catalogueModel.setDeliveryTime(txtDeliveryTime.getText().toString());

                final String fixDeliveryCharge = txtFixDeliveryCharge.getText().toString().trim();
                final String deliveryChargeOnAmount = txtDeliveryChargeOnAmount.getText().toString().trim();
                final String deliveryChargeAmount = txtDeliveryChargeAmount.getText().toString().trim();


                if (!TextUtils.isEmpty(fixDeliveryCharge)) {
                    catalogueModel.setFixedDeliveryCharge(Integer.parseInt(fixDeliveryCharge));
                } else {
                    catalogueModel.setFixedDeliveryCharge(0);
                }
                if (!TextUtils.isEmpty(deliveryChargeOnAmount) && !TextUtils.isEmpty(deliveryChargeAmount)) {
                    catalogueModel.setAmountLessThen(Integer.parseInt(deliveryChargeOnAmount));
                    catalogueModel.setDeliveryCharge(Integer.parseInt(deliveryChargeAmount));
                } else {
                    catalogueModel.setAmountLessThen(0);
                    catalogueModel.setDeliveryCharge(0);
                }

                ProductPhotoModel productPhotoModel = new ProductPhotoModel();
                productPhotoModel.setCreatedDate((new java.util.Date()).toString());
                productPhotoModel.setCreatedBy(auth.getCurrentUser().getEmail());
                //productPhotoModel.setServiceId(value.getServiceId());
                productPhotoModel.setProductId(catalogueModel.getCatalogueId());
                productPhotoModel.setStatus(Constants.STATUS_APPROVED);

                for (int i=0;i<productPhotoModels.size();i++) {
                    if(productPhotoModels.get(i).getFullImageUrl()==null) {
                        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_CATALOGUE_PHOTO);
                        mDatabase.child(productPhotoModels.get(i).getId()).setValue(null);
                    }
                }


                if (uriList!=null && uriList.size()>0) {
                    Handler handler1 = new Handler();
                    for (int i = 1; i <= uriList.size(); i++) {
                        Uri uri = uriList.get(i - 1);
                        int k = i;
                        handler1.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                addProductPhoto(productPhotoModel, uri, "", k);
                                //addFullPhoto(uri, productPhotoModel);
                            }
                        }, 1000 * i);
                    }
                }
                mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_PRODUCT);
                mDatabase.child(catalogueModel.getCatalogueId()).setValue(catalogueModel);
                Intent intent = new Intent(getApplicationContext(), Confirm.class);
                intent.putExtra("Message", "Catalogue details successfully updated");
                startActivity(intent);
            }
        });
    }

    private void showFileChooser(int PICK_IMAGE_REQUEST) {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            if (requestCode == PICK_IMAGE_REQUEST_1) {
                    Uri uri = data.getData();
                    uriList.add(uri);
                    imageView1.setImageURI(uri);
                    reSizedBitmap1  = BaseActivity.imageResize(getApplicationContext(),uri,200,200);
                    imageView1.setImageBitmap(reSizedBitmap1);
                    bottomSheet.setVisibility(View.GONE);
                if (productPhotoModels.size()>0) {
                    productPhotoModels.get(0).setFullImageUrl(null);
                }
                }
            if (requestCode == PICK_IMAGE_REQUEST_2) {
                Uri uri = data.getData();
                uriList.add(uri);
                imageView2.setImageURI(uri);
                reSizedBitmap2  = BaseActivity.imageResize(getApplicationContext(),uri,200,200);
                imageView2.setImageBitmap(reSizedBitmap2);
                bottomSheet.setVisibility(View.GONE);
                if (productPhotoModels.size()>1) {
                    productPhotoModels.get(1).setFullImageUrl(null);
                }
            }
            if (requestCode == PICK_IMAGE_REQUEST_3) {
                Uri uri = data.getData();
                uriList.add(uri);
                imageView3.setImageURI(uri);
                reSizedBitmap3  = BaseActivity.imageResize(getApplicationContext(),uri,200,200);
                imageView3.setImageBitmap(reSizedBitmap3);
                bottomSheet.setVisibility(View.GONE);
                if (productPhotoModels.size()>2) {
                    productPhotoModels.get(2).setFullImageUrl(null);
                }
            }
            if (requestCode == PICK_IMAGE_REQUEST_4) {
                Uri uri = data.getData();
                uriList.add(uri);
                imageView4.setImageURI(uri);
                reSizedBitmap4  = BaseActivity.imageResize(getApplicationContext(),uri,200,200);
                imageView4.setImageBitmap(reSizedBitmap4);
                bottomSheet.setVisibility(View.GONE);
                if (productPhotoModels.size()>3) {
                    productPhotoModels.get(3).setFullImageUrl(null);
                }
            }
            if (requestCode == PICK_IMAGE_REQUEST_5) {
                Uri uri = data.getData();
                uriList.add(uri);
                imageView5.setImageURI(uri);
                reSizedBitmap5  = BaseActivity.imageResize(getApplicationContext(),uri,200,200);
                imageView5.setImageBitmap(reSizedBitmap5);
                bottomSheet.setVisibility(View.GONE);
                if (productPhotoModels.size()>4) {
                    productPhotoModels.get(4).setFullImageUrl(null);
                }
            }
            if (requestCode == PICK_IMAGE_REQUEST_6) {
                Uri uri = data.getData();
                uriList.add(uri);
                imageView6.setImageURI(uri);
                reSizedBitmap6  = BaseActivity.imageResize(getApplicationContext(),uri,200,200);
                imageView6.setImageBitmap(reSizedBitmap6);
                bottomSheet.setVisibility(View.GONE);
                if (productPhotoModels.size()>5) {
                    productPhotoModels.get(5).setFullImageUrl(null);
                }
            }
            }

    }
    @Override
    public void onClick(View view) {

    }
    public String getFileExtension(Uri uri) {
        ContentResolver cR = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(cR.getType(uri));
    }

    private void addProductPhoto(ProductPhotoModel productPhotoModel, Uri url,String description,int index) {
        final ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setTitle("Uploading");
        progressDialog.show();
        //getting the storage reference
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_CATALOGUE_PHOTO);
        storageReference = FirebaseStorage.getInstance().getReference();
        StorageReference sRef = storageReference.child(Constants.STORAGE_PATH_CATALOGUE_PHOTO + productPhotoModel.getProductId() + File.pathSeparator + BaseActivity.getCurrentTime("S")+ "." + getFileExtension(url));
        //adding the file to reference
        Bitmap tempBit=null;
        if(index==1) {
             tempBit=reSizedBitmap1;
        } else if(index==2) {
            tempBit=reSizedBitmap2;
        } else if(index==3) {
            tempBit=reSizedBitmap3;
        } else if(index==4) {
            tempBit=reSizedBitmap4;
        } else if(index==5) {
            tempBit=reSizedBitmap5;
        } else if(index==6) {
            tempBit=reSizedBitmap6;
        }
        //sRef.putBytes(BaseActivity.convertBitmapToByteArray(getApplicationContext(),tempBit))
         sRef.putFile(url)
        .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                        //dismissing the progress dialog
                        progressDialog.dismiss();
                        //Log.i("Insidefile",filePath.toString());
                        //productPhotoModel.setFullImageUrl(taskSnapshot.getDownloadUrl().toString());
                        //adding an upload to firebase database
                        String uploadId = mDatabase.push().getKey();
                        productPhotoModel.setId(uploadId);
                        productPhotoModel.setPhotoDesc(description);
                        mDatabase.child(uploadId).setValue(productPhotoModel);
                        //addFullPhoto(url,productPhotoModel);
                        //addFullPhoto(url,productPhotoModel);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception exception) {
                        progressDialog.dismiss();
                        Toast.makeText(getApplicationContext(), exception.getMessage(), Toast.LENGTH_LONG).show();
                    }
                })
                .addOnProgressListener(new OnProgressListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onProgress(UploadTask.TaskSnapshot taskSnapshot) {
                        //displaying the upload progress
                        double progress = (100.0 * taskSnapshot.getBytesTransferred()) / taskSnapshot.getTotalByteCount();
                        progressDialog.setMessage("Uploaded " + ((int) progress) + "%...");
                    }
                });


        /*mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_PRODUCT);
        storageReference = FirebaseStorage.getInstance().getReference();
        //adding the file to reference
        sRef.putBytes(imageInByte1)
                .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                        //dismissing the progress dialog
                        progressDialog.dismiss();
                        //Log.i("Insidefile",filePath.toString());
                        productPhotoModel.setImageUrl(taskSnapshot.getDownloadUrl().toString());
                        //adding an upload to firebase database
                        String uploadId = mDatabase.push().getKey();
                        productPhotoModel.setId(uploadId);
                        mDatabase.child(uploadId).setValue(productPhotoModel);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception exception) {
                        progressDialog.dismiss();
                        Toast.makeText(view.getContext(), exception.getMessage(), Toast.LENGTH_LONG).show();
                    }
                })
                .addOnProgressListener(new OnProgressListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onProgress(UploadTask.TaskSnapshot taskSnapshot) {
                        //displaying the upload progress
                        double progress = (100.0 * taskSnapshot.getBytesTransferred()) / taskSnapshot.getTotalByteCount();
                        progressDialog.setMessage("Uploaded " + ((int) progress) + "%...");
                    }
                });*/
    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.add_home , menu);
        MenuItem item =  menu.findItem(R.id.add);
        item.setIcon(android.R.drawable.ic_menu_delete);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case R.id.add:
                //deleteDialogue(catalogueModel.getCatalogueId());
                return (true);
            case R.id.home:
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);
                return (true);
        }
        return super.onOptionsItemSelected(item);
    }

    private void getCataloguePhotos(String catalogueId) {

        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference();
        FirebaseStorage storage = FirebaseStorage.getInstance();
        Query query = myRef.child(Constants.DATABASE_PATH_CATALOGUE_PHOTO).orderByChild("productId").equalTo(catalogueId);
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                productPhotoModels.clear();
                for(DataSnapshot dataSnapshot1 :dataSnapshot.getChildren()){
                    ProductPhotoModel productPhotoModel = dataSnapshot1.getValue(ProductPhotoModel.class);
                    productPhotoModels.add(productPhotoModel);

                }
                    for (i=0;i<productPhotoModels.size();i++) {

                     if (i==0) {
                         StorageReference storageRef = storage.getReferenceFromUrl(productPhotoModels.get(0).getFullImageUrl());
                         try {
                             final File localFile = File.createTempFile("images", "jpg");
                             storageRef.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                                 @Override
                                 public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                     Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                         imageView1.setImageBitmap(bitmap);
                                 }

                             }).addOnFailureListener(new OnFailureListener() {
                                 @Override
                                 public void onFailure(@NonNull Exception exception) {
                                 }
                             });
                         } catch (IOException e) {
                             e.printStackTrace();
                         }
                     }
                     if (i==1) {
                    StorageReference storageRef = storage.getReferenceFromUrl(productPhotoModels.get(1).getFullImageUrl());
                    try {
                        final File localFile = File.createTempFile("images", "jpg");
                        storageRef.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                            @Override
                            public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                imageView2.setImageBitmap(bitmap);
                            }

                        }).addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception exception) {
                            }
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    }
                        if (i==2) {
                            StorageReference storageRef = storage.getReferenceFromUrl(productPhotoModels.get(2).getFullImageUrl());
                            try {
                                final File localFile = File.createTempFile("images", "jpg");
                                storageRef.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                                    @Override
                                    public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                        Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                        imageView3.setImageBitmap(bitmap);
                                    }

                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception exception) {
                                    }
                                });
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }

                        if (i==3) {
                            StorageReference storageRef = storage.getReferenceFromUrl(productPhotoModels.get(3).getFullImageUrl());
                            try {
                                final File localFile = File.createTempFile("images", "jpg");
                                storageRef.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                                    @Override
                                    public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                        Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                        imageView4.setImageBitmap(bitmap);
                                    }

                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception exception) {
                                    }
                                });
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (i==4) {
                            StorageReference storageRef = storage.getReferenceFromUrl(productPhotoModels.get(4).getFullImageUrl());
                            try {
                                final File localFile = File.createTempFile("images", "jpg");
                                storageRef.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                                    @Override
                                    public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                        Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                        imageView5.setImageBitmap(bitmap);
                                    }

                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception exception) {
                                    }
                                });
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        if (i==5) {
                            StorageReference storageRef = storage.getReferenceFromUrl(productPhotoModels.get(5).getFullImageUrl());
                            try {
                                final File localFile = File.createTempFile("images", "jpg");
                                storageRef.getFile(localFile).addOnSuccessListener(new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
                                    @Override
                                    public void onSuccess(FileDownloadTask.TaskSnapshot taskSnapshot) {
                                        Bitmap bitmap = BitmapFactory.decodeFile(localFile.getAbsolutePath());
                                        imageView6.setImageBitmap(bitmap);
                                    }

                                }).addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception exception) {
                                    }
                                });
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
            }
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
