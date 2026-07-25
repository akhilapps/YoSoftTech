package com.yosofttech.yosofttech.home1;

/**
 * Created by AKHILESHAkhil on 29-12-2017.
 */

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.util.Base64;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.navigation.TouchImageView;


import java.io.File;
import java.io.FileOutputStream;

import androidx.core.app.ActivityCompat;


public class ShowFullImagesActivity extends BaseActivity {


    TouchImageView img;
    Activity activity;
    //ProductPromotionModel productPromotion;

    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static String[] PERMISSIONS_STORAGE = {
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.WRITE_EXTERNAL_STORAGE
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.image_view_activity);
        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());

        getSupportActionBar().setDisplayShowHomeEnabled(true);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        //getSupportActionBar().setTitle("Event Name");
        activity = this;
        getSupportActionBar().setBackgroundDrawable(new ColorDrawable(Color.BLACK));

        Bundle data = getIntent().getExtras();

        /*productPromotion = (ProductPromotionModel) data.getParcelable("product");
        getSupportActionBar().setTitle(productPromotion.getName());*/

         img = new TouchImageView(getApplicationContext());
        //img.setImageAlpha(imageView.getImageAlpha());
        ImageView imageView = (ImageView) findViewById(R.id.imageView);
        if(getIntent().getStringExtra("url")==null) {
            Glide.with(getApplicationContext()).load(R.mipmap.gmail).into(img);
         } else {
            Glide.with(getApplicationContext()).load(getIntent().getStringExtra("url")).into(img);
        }
        //img.setImageBitmap(decodeFromBase64ToBitmap());
        //img.setImageDrawable((getIntent().getStringExtra("imageView")).getDrawable());
        //img.setImageResource(imageView.getId());
        img.setMaxZoom(4f);
        img.setBackgroundColor(Color.BLACK);
        setContentView(img);
                /* Intent intent = new Intent(HashTag1.this,HashTag1.class);
                startActivity(intent);*/
        //zoomImageFromThumb(thumb1View, R.mipmap.hashtag);
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private Bitmap decodeFromBase64ToBitmap(String encodedImage)

    {

        byte[] decodedString = Base64.decode(encodedImage, Base64.DEFAULT);

        Bitmap decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);

        return decodedByte;

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.product_gallery_view , menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            /*case R.id.chat:
                   try {
                    PackageManager packageManager = getPackageManager();
                    Intent i = new Intent(Intent.ACTION_VIEW);
                    i.setType("image/*");
                    String url = "https://api.whatsapp.com/send?phone=+917448120418" +"&text=" + URLEncoder.encode("document.getName()" + "\n"  + "document.getDescription()", "UTF-8");
                       //String url = "https://api.whatsapp.com/send?phone=+917448120418";
                       i.setPackage("com.whatsapp");
                    //i.putExtra(Intent.EXTRA_TEXT, document.getName() + "\n"  + document.getDescription());
                    i.setData(Uri.parse(url));
                    if (i.resolveActivity(packageManager) != null) {
                        startActivity(i);
                    }
                } catch (Exception e){
                    e.printStackTrace();
                }
                break;*/
            case R.id.share:
                verifyStoragePermissions(activity);
                img.setDrawingCacheEnabled(true);
                Bitmap bitmap = img.getDrawingCache();
                File root = Environment.getExternalStorageDirectory();
                File cachePath = new File(root.getAbsolutePath() + "/DCIM/Camera/image.jpg");

                try {
                    cachePath.createNewFile();
                    FileOutputStream ostream = new FileOutputStream(cachePath);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, ostream);
                    ostream.close();
                    Intent shareIntent = new Intent();
                    shareIntent.setAction(Intent.ACTION_SEND);
                    //Add text and then Image URI
                    shareIntent.putExtra(Intent.EXTRA_TEXT, "Share via foodieApp");
                    shareIntent.putExtra(Intent.EXTRA_STREAM, Uri.fromFile(cachePath));
                    shareIntent.setType("image/*");
                    shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivity(shareIntent);
                } catch (android.content.ActivityNotFoundException ex) {
                    //ToastHelper.MakeShortText("Whatsapp have not been installed.");
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
                break;

        }
        return super.onOptionsItemSelected(item);
    }
    public static void verifyStoragePermissions(Activity activity) {
        // Check if we have write permission
        int permission = ActivityCompat.checkSelfPermission(activity, Manifest.permission.WRITE_EXTERNAL_STORAGE);

        if (permission != PackageManager.PERMISSION_GRANTED) {
            // We don't have permission so prompt the user
            ActivityCompat.requestPermissions(
                    activity,
                    PERMISSIONS_STORAGE,
                    REQUEST_EXTERNAL_STORAGE
            );
        }
    }
}