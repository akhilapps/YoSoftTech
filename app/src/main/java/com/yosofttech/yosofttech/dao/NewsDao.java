package com.yosofttech.yosofttech.dao;

import android.net.Uri;
import androidx.annotation.NonNull;
import android.util.Log;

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
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.model.Menu;
import com.yosofttech.yosofttech.model.News;
import com.yosofttech.yosofttech.model.State;

import java.util.ArrayList;
import java.util.List;

public class NewsDao extends  BaseActivity {
    private DatabaseReference mDatabase;
    private StorageReference storageReference;
    private FirebaseAuth auth;
    List<State> states = new ArrayList<State>();
    public void createMenu() {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_MAIN_MENU);
        mDatabase.keepSynced(true);

        List<String> lstMenu= new ArrayList<>();
        lstMenu.add("My History");
        lstMenu.add("Diseases");
        lstMenu.add("News Update");
        lstMenu.add("Hospital List");
        lstMenu.add("My Profile");
        lstMenu.add("App Setting");

        List<String> lstMenuImg= new ArrayList<>();
        lstMenuImg.add("https://firebasestorage.googleapis.com/v0/b/coronaupdate-b1de2.appspot.com/o/history.png?alt=media&token=7ac511b2-6209-411a-9324-5d3fd554b3aa");
        lstMenuImg.add("https://firebasestorage.googleapis.com/v0/b/coronaupdate-b1de2.appspot.com/o/disease.png?alt=media&token=ca889556-5541-42ac-82d0-dbae16c844cf");
        lstMenuImg.add("https://firebasestorage.googleapis.com/v0/b/samaj-c4fbd.appspot.com/o/app%2Fevent_big.png?alt=media&token=fa04447d-d4be-4054-b82d-1b45707c5c04");
        lstMenuImg.add("https://firebasestorage.googleapis.com/v0/b/samaj-c4fbd.appspot.com/o/app%2Fsocial-media.png?alt=media&token=509adc29-723d-49cb-bb8c-b84e1370ee68");
        lstMenuImg.add("https://firebasestorage.googleapis.com/v0/b/medicalhelp-d57f6.appspot.com/o/app%2Fhospital.png?alt=media&token=579a6424-23ff-4daf-bde6-601b07a80d55");
        lstMenuImg.add("https://firebasestorage.googleapis.com/v0/b/samaj-c4fbd.appspot.com/o/app%2Fbanner_design.png?alt=media&token=971e0320-1009-4fb9-a07b-3b4d01064cfc");




        for (int i = 0; i < 7; i++) {
            Menu menu = new Menu();
            String uploadId = mDatabase.push().getKey();
            menu.setMenuId(uploadId);
            menu.setName(lstMenu.get(i));
            menu.setImageId(lstMenuImg.get(i));
            menu.setStatus("A");

            menu.setCreatedDate(getCurrentDate());
            mDatabase.child(uploadId).setValue(menu);
        }
    }


    public boolean approveWorldNews(String newsID,String status,String type) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_WORLD_NEWS);
        mDatabase.keepSynced(true);
        mDatabase.child(newsID).child("status").setValue(status);
        mDatabase.child(newsID).child("newsType").setValue(type);
        return true;
    }


    public boolean addNewsPaper(final News news, Uri uriFilePath) {
        if (uriFilePath!=null) {
            storageReference = FirebaseStorage.getInstance().getReference();
            final StorageReference sRef = storageReference.child(Constants.STORAGE_PATH_INDIA_NEWS_PAPER + news.getName() + "." + getFileExtension(uriFilePath));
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
                            news.setImageId(photoStringLink);
                            addData(news);
                        }

                    } else {
                        // Handle failures
                        // ...
                    }
                }
            });
        }
        else {
            addData(news);
        }
        return true;
    }

    public boolean addNewLink(final News news, Uri uriFilePath) {
        if (uriFilePath != null) {
            storageReference = FirebaseStorage.getInstance().getReference();
            final StorageReference sRef = storageReference.child(Constants.STORAGE_PATH_DATABASE_PATH_MY_LINK + news.getName() + "." + getFileExtension(uriFilePath));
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
                            news.setImageId(photoStringLink);
                            addLinkData(news);
                        }

                    } else {
                        // Handle failures
                        // ...
                    }
                }
            });

        } else {
            addLinkData(news);
        }
        return true;
    }

    private boolean addLinkData(News news) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_MY_LINK);
        //mDatabase.keepSynced(true);
        String uploadId = mDatabase.push().getKey();
        news.setNewsId(uploadId);
        mDatabase.child(uploadId).setValue(news);
        return true;
    }
    private boolean addData(News news) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_NEWS_PAPER);
        //mDatabase.keepSynced(true);
        String uploadId = mDatabase.push().getKey();
        news.setNewsId(uploadId);
        mDatabase.child(uploadId).setValue(news);
        return true;
    }

    public boolean addBookMark(News news) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_BOOKMARK);
        //mDatabase.keepSynced(true);
        news.setCreatedBy(getUser());
        mDatabase.child(news.getNewsId()).setValue(news);
        return true;
    }

    public boolean deleteBookMark(News news) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_BOOKMARK).child(news.getNewsId());
        //mDatabase.keepSynced(true);
        mDatabase.removeValue();
        return true;
    }

    public boolean deleteLink(News news) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_MY_LINK).child(news.getNewsId());
        //mDatabase.keepSynced(true);
        mDatabase.removeValue();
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
    public List<State> getAllState() {
        DatabaseReference myRef = FirebaseDatabase.getInstance().getReference(Constants.STORAGE_PATH_INDIA_STATE);
        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                Log.i("dataSnapshot", dataSnapshot.toString());
                for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                    Log.i("dataSnapshot1", dataSnapshot1.toString());
                    State value = dataSnapshot1.getValue(State.class);
                    //notes.add(value.getName());
                    states.add(value);
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
        return states;
    }

    public boolean approveNews(String newsID,String status,String type) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_NEWS_PAPER);
        mDatabase.keepSynced(true);
        mDatabase.child(newsID).child("status").setValue(status);
        mDatabase.child(newsID).child("newsType").setValue(type);
        return true;
    }

    public boolean approveArticle(String newsID,String status,String type) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_NEWS_ARTICLE);
        mDatabase.keepSynced(true);
        mDatabase.child(newsID).child("status").setValue(status);
        mDatabase.child(newsID).child("newsType").setValue(type);
        return true;
    }

}