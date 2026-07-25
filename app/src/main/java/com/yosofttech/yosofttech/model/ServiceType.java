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
public class ServiceType implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public ServiceType createFromParcel(Parcel in) {
            return new ServiceType(in);
        }

        public ServiceType[] newArray(int size) {
            return new ServiceType[size];
        }
    };
    private String id;

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    private String serviceType;
    private String serviceTypeName;
    private String serviceTypeDesc;
    private String imageId;
    private String serviceName;
    private String createdBy;
    private String createdDate;
    private String status;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;


    public String getServiceTypeName() {
        return serviceTypeName;
    }

    public void setServiceTypeName(String serviceTypeName) {
        this.serviceTypeName = serviceTypeName;
    }

    public String getServiceTypeDesc() {
        return serviceTypeDesc;
    }

    public void setServiceTypeDesc(String serviceTypeDesc) {
        this.serviceTypeDesc = serviceTypeDesc;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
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


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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


    public ServiceType(){

    }
    // Default constructor required for calls to
    // DataSnapshot.getValue(User.class)

        // Parcelling part
        public ServiceType(Parcel in){
            this.id = in.readString();
            this.serviceName = in.readString();
            this.imageId= in.readString();
            this.status= in.readString();
            this.createdBy= in.readString();
            this.status= in.readString();
            this.field1= in.readString();
            this.field2= in.readString();
            this.field3= in.readString();
            this.field4= in.readString();
            this.field5= in.readString();
            this.serviceType=in.readString();
            this.serviceTypeName=in.readString();
            this.serviceTypeDesc=in.readString();

            this.createdDate = in.readString();

        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {

            dest.writeString(this.id);
            dest.writeString(this.serviceName);
            dest.writeString(this.imageId);
            dest.writeString(this.status);
            dest.writeString(this.createdBy);
            dest.writeString(this.status);
            dest.writeString(this.field1);
            dest.writeString(this.field2);
            dest.writeString(this.field3);
            dest.writeString(this.field4);
            dest.writeString(this.field5);
            dest.writeString(this.serviceType);
            dest.writeString(this.serviceTypeName);
            dest.writeString(this.serviceTypeDesc);
            dest.writeString(this.createdDate);

            //dest.writeString(this.desc);
        }

}