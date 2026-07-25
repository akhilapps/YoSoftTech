package com.yosofttech.yosofttech.business;

/**
 * Created by AKHILESHAkhil on 08-12-2017.
 */

import android.Manifest;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.webkit.MimeTypeMap;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RadioGroup;

import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.home1.MainActivity;


import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;


public class DetailsCatalogueActivity extends BaseActivity implements AdapterView.OnItemSelectedListener,View.OnClickListener {

    private EditText txtName,txtProductPrice,txtOfferPrice,txtServiceDesc,
            txtDeliveryTime,txtFixDeliveryCharge,txtDeliveryChargeOnAmount,
            txtDeliveryChargeAmount;
    private ProgressBar progressBar;
    private FirebaseAuth auth;
    private static final String TAG = DetailsCatalogueActivity.class.getSimpleName();
    private String serviceName,serviceId;
    private Button buttonChoose,add_button;
    private ImageView imageView;
    private static final int PICK_IMAGE_REQUEST = 234;
    //uri to store file
    private Uri filePath;
    boolean flag;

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

        setContentView(R.layout.catalogue_details_activity);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);

        overridePendingTransition(R.animator.lefttorigthin,R.animator.lefttorightout);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        imageView = (ImageView) findViewById(R.id.imageView);


        setSupportActionBar(toolbar);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Product Details");

        Bundle data = getIntent().getExtras();
        catalogueModel = (CatalogueModel) data.getParcelable("catalogueModel");

        Glide.with(this)
                .load(catalogueModel.getCatalogueImage())
                .placeholder(R.mipmap.article)
                .into(imageView);

        auth = FirebaseAuth.getInstance();

        txtName = (EditText) findViewById(R.id.txt_name);
        txtName.setText(catalogueModel.getName());

        txtProductPrice = (EditText) findViewById(R.id.txt_product_price);
        txtProductPrice.setText(String.valueOf(getResources().getString(R.string.rs) +String.format("%,.2f", catalogueModel.getProductPrice())));
        if (catalogueModel.getOfferPrice()>1) {
            txtOfferPrice = (EditText) findViewById(R.id.txt_offer_price);
            txtOfferPrice.setText(String.valueOf(getResources().getString(R.string.rs) + String.format("%,.2f", catalogueModel.getOfferPrice())));
        }else {
            txtOfferPrice = (EditText) findViewById(R.id.txt_offer_price);
            txtOfferPrice.setText(String.valueOf(getResources().getString(R.string.rs) + String.format("%,.2f", catalogueModel.getProductPrice())));
        }
        txtServiceDesc = (EditText) findViewById(R.id.description);
        txtServiceDesc.setText(catalogueModel.getCatalogueText());

        txtDeliveryTime = (EditText) findViewById(R.id.txt_delivery_time);
        txtDeliveryTime.setText(catalogueModel.getDeliveryTime());

        txtFixDeliveryCharge = (EditText) findViewById(R.id.txt_fix_delivery_Charge);
        txtFixDeliveryCharge.setText(getResources().getString(R.string.rs) + String.valueOf(catalogueModel.getFixedDeliveryCharge()));

        txtDeliveryChargeOnAmount = (EditText) findViewById(R.id.txt_delivery_Charge_on_amount);
        txtDeliveryChargeOnAmount.setText(getResources().getString(R.string.rs) + String.valueOf(catalogueModel.getAmountLessThen()));

        txtDeliveryChargeAmount = (EditText) findViewById(R.id.txt_delivery_Charge_amount);
        txtDeliveryChargeAmount.setText(getResources().getString(R.string.rs) + String.valueOf(catalogueModel.getDeliveryCharge()));


        add_button = (Button) findViewById(R.id.add_button);
        add_button.setVisibility(View.GONE);
        progressBar = (ProgressBar) findViewById(R.id.progressBar);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 100);
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);
        }
        
        storageReference = FirebaseStorage.getInstance().getReference();


       /* add_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    Intent intent = new Intent(DetailsCatalogueActivity.this, EditCatalogueActivity.class);
                    intent.putExtra("catalogueModel", catalogueModel);
                    startActivity(intent);
                    finish();
            }
        });*/

        FloatingActionButton fab = (FloatingActionButton) findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DetailsCatalogueActivity.this, EditCatalogueActivity.class);
                intent.putExtra("catalogueModel", catalogueModel);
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

    public String getFileExtension(Uri uri) {
        ContentResolver cR = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(cR.getType(uri));
    }

  /*  public String getFileExtension(Uri uri) {
        return uri.toString().substring(uri.toString().lastIndexOf("."));
    }*/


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

private Bitmap getImg(String text) {
    //String text = "This \nis \nmultiline";

    final Rect bounds = new Rect();
    TextPaint textPaint = new TextPaint() {
        {
            setColor(Color.BLACK);
            setTextAlign(Align.LEFT);
            setTextSize(20f);
            setAntiAlias(true);
        }
    };
    textPaint.getTextBounds(text, 0, text.length(), bounds);
    StaticLayout mTextLayout = new StaticLayout(text, textPaint,
            bounds.width(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    int maxWidth = -1;
    for (int i = 0; i < mTextLayout.getLineCount(); i++) {
        if (maxWidth < mTextLayout.getLineWidth(i)) {
            maxWidth = (int) mTextLayout.getLineWidth(i);
        }
    }
    Bitmap bmp = Bitmap.createBitmap(maxWidth, mTextLayout.getHeight(),
            Bitmap.Config.ARGB_8888);
    bmp.eraseColor(Color.WHITE);// just adding black background
    final Canvas canvas = new Canvas(bmp);
    mTextLayout.draw(canvas);
    //bitmapToByteArray(bmp);
    return bmp;
}

    public static byte[] bitmapToByteArray(Bitmap bm) {
        // Create the buffer with the correct size
        int iBytes = bm.getWidth() * bm.getHeight() * 4;
        ByteBuffer buffer = ByteBuffer.allocate(iBytes);

        // Log.e("DBG", buffer.remaining()+""); -- Returns a correct number based on dimensions
        // Copy to buffer and then into byte array
        bm.copyPixelsToBuffer(buffer);
        // Log.e("DBG", buffer.remaining()+""); -- Returns 0
        return buffer.array();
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

                    String productPrice = "Product MRP : " + getString(R.string.rs) + String.valueOf(sellingPrice) +"\n";
                    String offerPriceq =  "Offer Price :" + getString(R.string.rs) + String.valueOf(offerPrice) +"\n";
                    String sms = productPrice + offerPriceq + catalogueModel.getCatalogueText();
                    String appLink = "\nTo know more products information download foodieApp\n" +
                            "https://play.google.com/store/apps/details?id=com.yosofttech.foodieapp";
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
}