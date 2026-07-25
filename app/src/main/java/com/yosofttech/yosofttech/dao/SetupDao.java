package com.yosofttech.yosofttech.dao;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.yosofttech.yosofttech.app.BaseActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.model.Menu;

import java.util.ArrayList;
import java.util.List;

public class SetupDao extends  BaseActivity {
    private DatabaseReference mDatabase;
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

    public boolean updateProfile(String user ,String figureFlag,String state1,String state2) {
        mDatabase = FirebaseDatabase.getInstance().getReference(Constants.DATABASE_PATH_USER_MASTER);
        mDatabase.keepSynced(true);
        mDatabase.child(user.replace(".", "")).child("fingurePrintAuth").setValue(figureFlag);
        System.out.println("state1 "+ state1 );
        System.out.println("state2 "+ state2 );
        if (state1!=null) {
            System.out.println("state1 "+ state1 );
            mDatabase.child(user.replace(".", "")).child("statePreference1").setValue(state1);
        }
        if (state2!=null) {
            System.out.println("state2 "+ state1 );
            mDatabase.child(user.replace(".", "")).child("statePreference2").setValue(state2);
        }
        return true;
    }
}