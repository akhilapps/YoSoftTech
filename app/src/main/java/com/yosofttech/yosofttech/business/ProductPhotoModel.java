package com.yosofttech.yosofttech.business;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */
import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.database.IgnoreExtraProperties;


@IgnoreExtraProperties
public class ProductPhotoModel implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public ProductPhotoModel createFromParcel(Parcel in) {
            return new ProductPhotoModel(in);
        }

        public ProductPhotoModel[] newArray(int size) {
            return new ProductPhotoModel[size];
        }
    };

    private String Id;
    private String imageUrl;
    private String fullImageUrl;
    private String serviceId;
    private String productId;
    private String createdBy;
    private String createdDate;
    private String status;



    public String getFullImageUrl() {
        return fullImageUrl;
    }

    public void setFullImageUrl(String fullImageUrl) {
        this.fullImageUrl = fullImageUrl;
    }



    public String getPhotoDesc() {
        return photoDesc;
    }

    public void setPhotoDesc(String photoDesc) {
        this.photoDesc = photoDesc;
    }

    private String photoDesc;

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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



    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public ProductPhotoModel() {
    }

    public ProductPhotoModel(Parcel in){
        this.Id= in.readString();
        this.imageUrl= in.readString();
        this.serviceId= in.readString();
        this.productId= in.readString();
        this.createdBy= in.readString();
        this.createdDate= in.readString();
        this.status= in.readString();
        this.photoDesc= in.readString();
        this.fullImageUrl= in.readString();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.Id);
        dest.writeString(this.imageUrl);
        dest.writeString(this.serviceId);
        dest.writeString(this.productId);
        dest.writeString(this.createdBy);
        dest.writeString(this.createdDate);
        dest.writeString(this.status);
        dest.writeString(this.photoDesc);
        dest.writeString(this.fullImageUrl);
    }

    @Override
    public String toString() {
        return "ProductPhotoModel{" +
                "Id='" + Id + '\'' +
                ", imageUrl='" + imageUrl + '\'' +
                ", fullImageUrl='" + fullImageUrl + '\'' +
                ", serviceId='" + serviceId + '\'' +
                ", productId='" + productId + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", status='" + status + '\'' +
                ", photoDesc='" + photoDesc + '\'' +
                '}';
    }
}