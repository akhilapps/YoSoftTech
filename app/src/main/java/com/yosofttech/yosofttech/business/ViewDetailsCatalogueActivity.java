package com.yosofttech.yosofttech.business;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.Manifest;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.webkit.MimeTypeMap;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.home1.MainActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;

import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;


public class ViewDetailsCatalogueActivity extends BaseActivity {

    private TextView txtName,txtProductPrice,txtOfferPrice,txtServiceDesc,txtDeliveryTime;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = ViewDetailsCatalogueActivity.class.getSimpleName();
    private String serviceName,serviceId;
    private Button buttonChoose,add_button;
    private ImageView imageView;
    private static final int PICK_IMAGE_REQUEST = 234;
    //uri to store file
    private Uri filePath;
    boolean flag;
    String whatsAppNo;
    RadioGroup radioGroup;
    private final int requestCode = 20;
    //firebase objects
    private StorageReference storageReference;
    private DatabaseReference mDatabase;
    HashMap<String,String> folderMap = new HashMap<>();
    CatalogueModel catalogueModel;

    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.view_catalogue_details_activity);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);

        overridePendingTransition(R.animator.lefttorigthin,R.animator.lefttorightout);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        imageView = (ImageView) findViewById(R.id.imageView);


        setSupportActionBar(toolbar);

        SharedPreferences sharedpreferences = getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        whatsAppNo = sharedpreferences.getString("sysWhatsAppNo", null);


        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Product Details");

        Bundle data = getIntent().getExtras();
        catalogueModel = (CatalogueModel) data.getParcelable("catalogueModel");

        Glide.with(this)
                .load(catalogueModel.getCatalogueImage())
                .placeholder(R.mipmap.new_logo)
                .into(imageView);

        auth = FirebaseAuth.getInstance();

        txtName = (TextView) findViewById(R.id.txt_name);
        txtName.setText(catalogueModel.getName());

        txtProductPrice = (TextView) findViewById(R.id.txt_product_price);
        txtProductPrice.setText(String.valueOf(getResources().getString(R.string.rs) +" "+ String.format("%,.2f",catalogueModel.getProductPrice())));
        txtOfferPrice = (TextView) findViewById(R.id.txt_offer_price);
        if (catalogueModel.getOfferPrice()>1) {
            txtOfferPrice.setText(String.valueOf(getResources().getString(R.string.rs) + " " + String.format("%,.2f", catalogueModel.getOfferPrice())));
        }else {
            txtOfferPrice.setText(String.valueOf(getResources().getString(R.string.rs) + " " + String.format("%,.2f", catalogueModel.getProductPrice())));
        }
        txtServiceDesc = (TextView) findViewById(R.id.description);
        txtServiceDesc.setText(catalogueModel.getCatalogueText());

        txtDeliveryTime = (TextView) findViewById(R.id.txt_delivery_time);
        txtDeliveryTime.setText(catalogueModel.getDeliveryTime());

        TextView deliveryCharge = (TextView) findViewById(R.id.txt_delivery);

        if (catalogueModel.getFixedDeliveryCharge()!=0) {
            //holder.deliveryCharge.setVisibility(View.VISIBLE);
            deliveryCharge.setText(getString(R.string.rs) + catalogueModel.getFixedDeliveryCharge());
        } else if (catalogueModel.getAmountLessThen()!=0) {
            //holder.deliveryCharge.setVisibility(View.VISIBLE);
            //deliveryCharge.setText(getString(R.string.rs) + catalogueModel.getDeliveryCharge() +" "+ getString(R.string.lessthan)+ " " + getString(R.string.rs) + catalogueModel.getAmountLessThen());
        }
        Button btnDemo = (Button) findViewById(R.id.btn_demo);

        btnDemo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Intent.ACTION_SEND);
                try {
                    String url =
                            "https://play.google.com/store/apps/details?id=com.yosofttech.foodieapp";

                    intent = new Intent(Intent.ACTION_VIEW, Uri.parse(catalogueModel.getAppURL()));
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });

        add_button = (Button) findViewById(R.id.add_button);
        Button buttonMoreImages = (Button) findViewById(R.id.txt_more_images);
        buttonMoreImages.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*Intent intent = new Intent(ViewDetailsCatalogueActivity.this, CommonProductPhotosListActivity.class);
                intent.putExtra("productId", catalogueModel.getCatalogueId());
                intent.putExtra("tableName",  Constants.DATABASE_PATH_CATALOGUE_PHOTO);
                startActivity(intent);*/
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


        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PackageManager packageManager = getPackageManager();
                Intent shareIntent = new Intent(Intent.ACTION_VIEW);
                double offerPrice= catalogueModel.getOfferPrice();
                if(offerPrice>1) {
                } else {
                    offerPrice = catalogueModel.getProductPrice();
                }
                try {
                    String sms = "Hello,\nMy Product Enquiry as below :\n"+
                            "Product Name : " + catalogueModel.getName() +"\n" +
                            "Details : " +catalogueModel.getCatalogueText() +"\n" +
                            "Price : " + getResources().getString(R.string.rs) +" "+ String.format("%.2f",catalogueModel.getProductPrice())+"\n" +
                            "Offer Price : " + getResources().getString(R.string.rs) +" "+ String.format("%.2f",offerPrice);


                    String url = "https://api.whatsapp.com/send?phone=+91" + whatsAppNo + "&text=" + URLEncoder.encode(sms, "UTF-8");
                    if (isAppInstalled("com.whatsapp")) {
                        shareIntent.setPackage("com.whatsapp");
                    } else {
                        shareIntent.setPackage("com.whatsapp.w4b");
                    }
                   /* StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
                    StrictMode.setVmPolicy(builder.build());
                    verifyStoragePermissions(getApplicationContext());
                    imageView.setDrawingCacheEnabled(true);
                    Bitmap bitmap = imageView.getDrawingCache();
                    Uri uri  = getLocalBitmapUri(bitmap);
                    shareIntent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, uri);
                    shareIntent.setType("image/*");
                    shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);*/

                    shareIntent.setData(Uri.parse(url));
                    if (shareIntent.resolveActivity(packageManager) != null) {
                        startActivity(shareIntent);
                    }
                } catch (Exception e) {
                    Toast.makeText(getApplicationContext(), "Whats app not installed", Toast.LENGTH_SHORT).show();
                    e.printStackTrace();
                }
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
        } else {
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



    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.share_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case R.id.home:
                Intent intent=null;
                intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);
                finish();
                break;

            case R.id.share:
                StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
                StrictMode.setVmPolicy(builder.build());
                verifyStoragePermissions(this);
                imageView.setDrawingCacheEnabled(true);
                Bitmap bitmap = imageView.getDrawingCache();
                //File root = context.getExternalCacheDir();
                //File cachePath = new File(root.getAbsolutePath() + "/DCIM/Camera/image.jpg");
                try {
                    //cachePath.createNewFile();
                    //FileOutputStream ostream = new FileOutputStream(cachePath);
                    //bitmap.compress(Bitmap.CompressFormat.JPEG, 100, ostream);
                    //ostream.close();

                    Uri uri = getLocalBitmapUri(bitmap);

                    Intent shareIntent = new Intent();
                    shareIntent.setAction(Intent.ACTION_SEND);
                    //Add text and then Image URI
                    Double sellingPrice = catalogueModel.getProductPrice();
                    Double offerPrice = catalogueModel.getOfferPrice();
                    String productName =  "Product Name :" + catalogueModel.getName() +"\n";


                    String productPrice = "Product MRP : " + getString(R.string.rs) + String.format("%.2f",sellingPrice) +"\n";
                    String offerPriceq =  "Offer Price :" + getString(R.string.rs) + String.format("%.2f",offerPrice) +"\n";
                    String sms = productName + productPrice + offerPriceq + catalogueModel.getCatalogueText();
                    String appLink = "\nTo know more products information download foodieApp\n" +
                            catalogueModel.getAppURL();
                    shareIntent.putExtra(Intent.EXTRA_TEXT, sms + appLink);
                    shareIntent.putExtra(Intent.EXTRA_STREAM, uri);
                    shareIntent.setType("image/*");
                    shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivity(shareIntent);
                } catch (android.content.ActivityNotFoundException ex) {
                    //ToastHelper.MakeShortText("Whatsapp have not been installed.");
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
        }
        return super.onOptionsItemSelected(item);
    }

    public static void verifyStoragePermissions(Context context) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && context.checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions((Activity) context,
                    new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE},
                    REQUEST_EXTERNAL_STORAGE);

        }
    }

    public Uri getLocalBitmapUri(Bitmap bmp) {
        Uri bmpUri = null;
        try {
            File file =  new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "share_image_" + System.currentTimeMillis() + ".png");
            FileOutputStream out = new FileOutputStream(file);
            bmp.compress(Bitmap.CompressFormat.PNG, 90, out);
            out.close();
            bmpUri = Uri.fromFile(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return bmpUri;
    }

    private boolean isAppInstalled(String packageName) {
        PackageManager pm = getPackageManager();
        boolean app_installed;
        try {
            pm.getPackageInfo(packageName, PackageManager.GET_ACTIVITIES);
            app_installed = true;
        }
        catch (PackageManager.NameNotFoundException e) {
            app_installed = false;
        }
        return app_installed;
    }
}
