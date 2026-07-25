package com.yosofttech.yosofttech.dao;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;

;


public class NewsApprovalDao extends BaseActivity {
    private DatabaseReference mDatabase;
      public boolean approveNews(String newsID,String status,String type) {
          mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_INDIA_NEWS_ARTICLE);
            mDatabase.keepSynced(true);
            mDatabase.child(newsID).child("status").setValue(status);
            mDatabase.child(newsID).child("newsType").setValue(type);
            return true;
        }
    public boolean approveWorldNews(String newsID,String status,String type) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_WORLD_NEWS);
        mDatabase.keepSynced(true);
        mDatabase.child(newsID).child("status").setValue(status);
        mDatabase.child(newsID).child("newsType").setValue(type);
        return true;
    }
    }

