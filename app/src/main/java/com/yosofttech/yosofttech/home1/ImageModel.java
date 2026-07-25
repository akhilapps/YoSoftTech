package com.yosofttech.yosofttech.home1;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */
import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.database.IgnoreExtraProperties;

import androidx.annotation.Keep;


@Keep
@IgnoreExtraProperties
public class ImageModel implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public ImageModel createFromParcel(Parcel in) {
            return new ImageModel(in);
        }

        public ImageModel[] newArray(int size) {
            return new ImageModel[size];
        }
    };

    private String Id;
    private String imageUrl;
    private String mobileNo;
    private String name;
    private String webURL;

    public String getWebURL() {
        return webURL;
    }

    public void setWebURL(String webURL) {
        this.webURL = webURL;
    }






    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    private String description;


    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    public String getId() {
        return Id;
    }









    public void setId(String id) {
        Id = id;
    }














    public ImageModel() {
    }

    public ImageModel(Parcel in){

        this.Id= in.readString();
        this.imageUrl= in.readString();
        this.mobileNo= in.readString();
        this.name= in.readString();
        this.webURL= in.readString();

    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.Id);
        dest.writeString(this.imageUrl);
        dest.writeString(this.mobileNo);
        dest.writeString(this.name);
        dest.writeString(this.webURL);



    }

}