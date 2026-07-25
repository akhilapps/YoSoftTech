package com.yosofttech.yosofttech.registration;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */

import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.database.IgnoreExtraProperties;

import androidx.annotation.Keep;

@Keep
@IgnoreExtraProperties
public class PinCodeModel implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public PinCodeModel createFromParcel(Parcel in) {
            return new PinCodeModel(in);
        }

        public PinCodeModel[] newArray(int size) {
            return new PinCodeModel[size];
        }
    };

    private String pinCodeId;
    private String pinCode;
    private String locationName;
    private String status;
    private String createdBy;
    private String createdDate;


    public String getPinCodeId() {
        return pinCodeId;
    }

    public void setPinCodeId(String pinCodeId) {
        this.pinCodeId = pinCodeId;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }





    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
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

    public PinCodeModel() {
    }
    // Parcelling part
    public PinCodeModel(Parcel in){

        this.pinCodeId= in.readString();
        this.pinCode= in.readString();
        this.locationName= in.readString();
        this.status= in.readString();
        this.createdBy= in.readString();
        this.createdDate= in.readString();

    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(pinCodeId);
        dest.writeString(pinCode);
        dest.writeString(locationName);
        dest.writeString(status);
        dest.writeString(createdBy);
        dest.writeString(createdDate);

    }
}