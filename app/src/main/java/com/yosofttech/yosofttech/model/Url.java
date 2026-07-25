package com.yosofttech.yosofttech.model;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */
import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.database.IgnoreExtraProperties;

import androidx.annotation.Keep;

@Keep
@IgnoreExtraProperties
public class Url implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public Url createFromParcel(Parcel in) {
            return new Url(in);
        }

        public Url[] newArray(int size) {
            return new Url[size];
        }
    };


    private String urlId;
    private String name;
    private String shortName;
    private String url;
    private String imageId;
    private String status;
    private String seqNo;
    private String createdBy;
    private String createdDate;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }



    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }



    public String getUrlId() {
        return urlId;
    }

    public void setUrlId(String urlId) {
        this.urlId = urlId;
    }






    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSeqNo() {
        return seqNo;
    }

    public void setSeqNo(String seqNo) {
        this.seqNo = seqNo;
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




    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }



    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }



    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }


    public Url(){

    }
    // Default constructor required for calls to
    // DataSnapshot.getValue(User.class)

        // Parcelling part
        public Url(Parcel in){
            this.urlId = in.readString();
            this.name = in.readString();
            this.shortName = in.readString();
            this.url= in.readString();
            this.imageId= in.readString();
            this.status= in.readString();
            this.seqNo= in.readString();
            this.createdBy= in.readString();
            this.createdDate = in.readString();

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

            dest.writeString(this.urlId);
            dest.writeString(this.name);
            dest.writeString(this.shortName);
            dest.writeString(this.url);
            dest.writeString(this.imageId);
            dest.writeString(this.status);
            dest.writeString(this.seqNo);
            dest.writeString(this.createdBy);
            dest.writeString(this.createdDate);
            dest.writeString(this.status);
            dest.writeString(this.field1);
            dest.writeString(this.field2);
            dest.writeString(this.field3);
            dest.writeString(this.field4);
            dest.writeString(this.field5);
        }

}