package com.yosofttech.yosofttech.dao;

import android.net.Uri;
import androidx.annotation.NonNull;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.model.News;
import com.yosofttech.yosofttech.model.State;

public class StateDao extends  BaseActivity {
    private DatabaseReference mDatabase;
    private StorageReference storageReference;

    public boolean addState(final State state, Uri uriFilePath) {
        storageReference = FirebaseStorage.getInstance().getReference();
        final StorageReference sRef = storageReference.child(Constants.STORAGE_PATH_INDIA_NEWS_PAPER+ state.getName() + "." + getFileExtension(uriFilePath));
        UploadTask uploadTask = sRef.putFile(uriFilePath);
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
                        state.setImageId(photoStringLink);
                        addStateData(state);
                    }

                } else {
                    // Handle failures
                    // ...
                }
            }
        });
        return true;
    }

    private boolean addData(News news) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_NEWS_PAPER);
        mDatabase.keepSynced(true);
        String uploadId = mDatabase.push().getKey();
        news.setNewsId(uploadId);
        mDatabase.child(uploadId).setValue(news);
        return true;
    }

    private boolean addStateData(State state) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_STATE);
        mDatabase.keepSynced(true);
        String uploadId = mDatabase.push().getKey();
        state.setStateId(uploadId);
        mDatabase.child(uploadId).setValue(state);
        return true;
    }

     /*public String getFileExtension(Uri uri) {
        ContentResolver cR = getContentResolver();
        MimeTypeMap mime = MimeTypeMap.getSingleton();
        return mime.getExtensionFromMimeType(cR.getType(uri));
    }*/

    private String getFileExtension(Uri uri) {
        System.out.println("uriuriuriuri" + uri.toString());
        return uri.toString().substring(uri.toString().lastIndexOf("."));
    }


}