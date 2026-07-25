package com.yosofttech.yosofttech.common;

import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.navigation.DataModel;

import androidx.annotation.Keep;

@Keep
public class DrawerItem {



    public static DataModel[] getDrawerItemForProducts() {
        DataModel[] drawerItem = new DataModel[4];
        drawerItem[0] = new DataModel(R.drawable.common_google_signin_btn_icon_dark, "Home");
        drawerItem[1] = new DataModel(R.drawable.common_google_signin_btn_icon_dark, "Create Breakfast");
        drawerItem[2] = new DataModel(R.drawable.common_google_signin_btn_icon_dark, "View Breakfast(s)");
        drawerItem[3] = new DataModel(R.drawable.common_google_signin_btn_icon_dark, "Logout");
        return drawerItem;
    }


    public static DataModel[] getDrawerItemForIndia(String admin) {
        DataModel[] drawerItem=null;
        if ("Y".equalsIgnoreCase(admin)) {
             drawerItem = new DataModel[8];
            drawerItem[0] = new DataModel(R.mipmap.home, "Home");
            drawerItem[1] = new DataModel(R.mipmap.information, "Add State");
            drawerItem[2] = new DataModel(R.mipmap.information, "Add News Paper");
            drawerItem[3] = new DataModel(R.mipmap.information, "Add News Article");
            drawerItem[4] = new DataModel(R.mipmap.information, "Add Breaking News");
            drawerItem[5] = new DataModel(R.mipmap.information, "News Headline");
            drawerItem[6] = new DataModel(R.mipmap.information, "News Paper Approval");
            drawerItem[7] = new DataModel(R.mipmap.information, "News Article Approval");




        } else {
             drawerItem = new DataModel[3];
            drawerItem[0] = new DataModel(R.mipmap.home, "Home");
            drawerItem[1] = new DataModel(R.mipmap.information, "Add News Paper");
            drawerItem[2] = new DataModel(R.mipmap.information, "Add News Article");
        }
        return drawerItem;
    }

    public static DataModel[] getDrawerItemSetting(String admin) {
        DataModel[] drawerItem=null;
        if ("Y".equalsIgnoreCase(admin)) {
            drawerItem = new DataModel[2];
            drawerItem[0] = new DataModel(R.mipmap.home, "Home");
            drawerItem[1] = new DataModel(R.mipmap.information, "Setup");

        } else {
            drawerItem = new DataModel[2];
            drawerItem[0] = new DataModel(R.mipmap.home, "Home");
            drawerItem[1] = new DataModel(R.mipmap.news_icon, "Add News");
        }
        return drawerItem;
    }


    public static DataModel[] getDrawerItemForWorld(String admin) {
        DataModel[] drawerItem=null;
        if ("Y".equalsIgnoreCase(admin)) {
            drawerItem = new DataModel[8];
            drawerItem[0] = new DataModel(R.mipmap.home, "Home");
            drawerItem[1] = new DataModel(R.mipmap.information, "Add Country");
            drawerItem[2] = new DataModel(R.mipmap.count, "Update Count");
            drawerItem[3] = new DataModel(R.mipmap.count, "Bulk Update Cases");
            drawerItem[4] = new DataModel(R.mipmap.news_icon, "Add News");
            drawerItem[5] = new DataModel(R.mipmap.information, "Add Breaking News");
            drawerItem[6] = new DataModel(R.mipmap.information, "News Headline");
            drawerItem[7] = new DataModel(R.mipmap.news_icon, "News Approval");
        } else {
            drawerItem = new DataModel[2];
            drawerItem[0] = new DataModel(R.mipmap.home, "Home");
            drawerItem[1] = new DataModel(R.mipmap.news_icon, "Add News");
        }
        return drawerItem;
    }
}
