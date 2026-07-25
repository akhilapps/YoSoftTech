package com.yosofttech.yosofttech.model;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */

import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.database.IgnoreExtraProperties;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.Keep;

@Keep
@IgnoreExtraProperties
public class News implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public News createFromParcel(Parcel in) {
            return new News(in);
        }

        public News[] newArray(int size) {
            return new News[size];
        }
    };


    private String newsId;
    private String name;
    private String desc;
    private String stateId;
    private String stateName;
    private String stateShortName;
    private String createdBy;
    private String imageId;
    private String status;
    private String url;
    private String createdDate;
    private String newsType;
    private String searchKeyword;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;

    public String getStateShortName() {
        return stateShortName;
    }

    public void setStateShortName(String stateShortName) {
        this.stateShortName = stateShortName;
    }



    public String getNewsType() {
        return newsType;
    }

    public void setNewsType(String newsType) {
        this.newsType = newsType;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }



    public String getNewsId() {
        return newsId;
    }

    public void setNewsId(String newsId) {
        this.newsId = newsId;
    }



    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }



    public String getStateId() {
        return stateId;
    }

    public void setStateId(String stateId) {
        this.stateId = stateId;
    }


    public String getSearchKeyword() {
        return searchKeyword;
    }

    public void setSearchKeyword(String searchKeyword) {
        this.searchKeyword = searchKeyword;
    }

    public String getField1() {
        return field1;
    }

    public void setField1(String field1) {
        this.field1 = field1;
    }

    public String getField2() {
        return field2;
    }

    public void setField2(String field2) {
        this.field2 = field2;
    }

    public String getField3() {
        return field3;
    }

    public void setField3(String field3) {
        this.field3 = field3;
    }

    public String getField4() {
        return field4;
    }

    public void setField4(String field4) {
        this.field4 = field4;
    }

    public String getField5() {
        return field5;
    }

    public void setField5(String field5) {
        this.field5 = field5;
    }









    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public String qty;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }



    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }


    // Default constructor required for calls to
    // DataSnapshot.getValue(User.class)
    public News() {
    }

    // Parcelling part
    public News(Parcel in){
        this.newsId = in.readString();
        this.name = in.readString();
        this.desc= in.readString();
        this.stateId= in.readString();
        this.stateName= in.readString();
        this.stateShortName= in.readString();
        this.createdBy= in.readString();
        this.imageId= in.readString();
        this.status= in.readString();
        this.url= in.readString();

        this.createdDate= in.readString();
        this.newsType= in.readString();
        this.searchKeyword= in.readString();
        this.field1= in.readString();
        this.field2= in.readString();
        this.field3= in.readString();
        this.field4= in.readString();
        this.field5= in.readString();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        //dest.writeLong(this.id);
        dest.writeString(this.newsId);
        dest.writeString(this.name);
        dest.writeString(this.desc);
        dest.writeString(this.stateId);
        dest.writeString(this.stateName);
        dest.writeString(this.stateShortName);
        dest.writeString(createdBy);
        dest.writeString(imageId);
        dest.writeString(status);
        dest.writeString(url);

        dest.writeString(createdDate);
        dest.writeString(newsType);
        dest.writeString(searchKeyword);
        dest.writeString(field1);
        dest.writeString(field2);
        dest.writeString(field3);
        dest.writeString(field4);
        dest.writeString(field5);
    }
    public static List<News> createPost(final int itemCount,List<News> upload) {
        final List<News> movies = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            int k = itemCount == 0 ? (itemCount + 1 + i) : (itemCount + i);
            if (k <= upload.size()) {
                News movie = new News();
                movie.setImageId(upload.get(k-1).getUrl());
                movie.setName(upload.get(k-1).getName());
                //movie.setPayImgURL(upload.get(k-1).getPaymentScreenShot());
                movies.add(movie);
            }
        }
        return movies;
    }
}