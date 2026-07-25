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
public class SysConfig implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public SysConfig createFromParcel(Parcel in) {
            return new SysConfig(in);
        }
        public SysConfig[] newArray(int size) {
            return new SysConfig[size];
        }
    };


    private String configId;
    private String type;
    private String mobileNo;
    private String customerCareNo;
    private String whatsAppNo;
    private String email;
    private String emailCC;
    private String shareAppMsg;
    private String imageId;
    private String status;
    private String createdBy;
    private String createdDate;


    public String getEmailCC() {
        return emailCC;
    }

    public void setEmailCC(String emailCC) {
        this.emailCC = emailCC;
    }

    public String getConfigId() {
        return configId;
    }

    public void setConfigId(String configId) {
        this.configId = configId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getCustomerCareNo() {
        return customerCareNo;
    }

    public void setCustomerCareNo(String customerCareNo) {
        this.customerCareNo = customerCareNo;
    }

    public String getWhatsAppNo() {
        return whatsAppNo;
    }

    public void setWhatsAppNo(String whatsAppNo) {
        this.whatsAppNo = whatsAppNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getShareAppMsg() {
        return shareAppMsg;
    }

    public void setShareAppMsg(String shareAppMsg) {
        this.shareAppMsg = shareAppMsg;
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

    public SysConfig(){
    }
    // Default constructor required for calls to
    // DataSnapshot.getValue(User.class)
        // Parcelling part
        public SysConfig(Parcel in){
            this.configId = in.readString();
            this.type = in.readString();
            this.mobileNo= in.readString();
            this.customerCareNo= in.readString();
            this.whatsAppNo= in.readString();
            this.email= in.readString();
            this.emailCC= in.readString();
            this.shareAppMsg = in.readString();
            this.imageId= in.readString();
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
            dest.writeString(this.configId);
            dest.writeString(this.type);
            dest.writeString(this.mobileNo);
            dest.writeString(this.customerCareNo);
            dest.writeString(this.whatsAppNo);
            dest.writeString(this.email);
            dest.writeString(this.emailCC);
            dest.writeString(this.shareAppMsg);
            dest.writeString(this.imageId);
            dest.writeString(this.status);
            dest.writeString(this.createdBy);
            dest.writeString(this.createdDate);
        }
}