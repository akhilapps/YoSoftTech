package com.yosofttech.yosofttech.business;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */

import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.database.IgnoreExtraProperties;

import androidx.annotation.Keep;

@Keep
@IgnoreExtraProperties
public class CatalogueModel implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public CatalogueModel createFromParcel(Parcel in) {
            return new CatalogueModel(in);
        }

        public CatalogueModel[] newArray(int size) {
            return new CatalogueModel[size];
        }
    };

    private String catalogueId;
    private String serviceId;
    private String serviceName;
    private String societyId;
    private String societyName;
    private String name;
    private String catalogueImage;
    private String catalogueText;
    private String phoneNo;
    private String whatsApp;
    private String status;
    private String createdBy;
    private String createdDate;
    private double productPrice;
    private double offerPrice;
    private String deliveryTime;
    private int fixedDeliveryCharge;
    private int amountLessThen;
    private int deliveryCharge;
    private String serviceCategory;
    private String appURL;
    private float displaySeq;

    public float getDisplaySeq() {
        return displaySeq;
    }

    public void setDisplaySeq(float displaySeq) {
        this.displaySeq = displaySeq;
    }



    public String getAppURL() {
        return appURL;
    }

    public void setAppURL(String appURL) {
        this.appURL = appURL;
    }



    public String getServiceCategory() {
        return serviceCategory;
    }

    public void setServiceCategory(String serviceCategory) {
        this.serviceCategory = serviceCategory;
    }



    public int getFixedDeliveryCharge() {
        return fixedDeliveryCharge;
    }

    public void setFixedDeliveryCharge(int fixedDeliveryCharge) {
        this.fixedDeliveryCharge = fixedDeliveryCharge;
    }

    public int getAmountLessThen() {
        return amountLessThen;
    }

    public void setAmountLessThen(int amountLessThen) {
        this.amountLessThen = amountLessThen;
    }

    public int getDeliveryCharge() {
        return deliveryCharge;
    }

    public void setDeliveryCharge(int deliveryCharge) {
        this.deliveryCharge = deliveryCharge;
    }



    public String getDeliveryTime() {
        return deliveryTime;
    }

    public void setDeliveryTime(String deliveryTime) {
        this.deliveryTime = deliveryTime;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public double getOfferPrice() {
        return offerPrice;
    }

    public void setOfferPrice(double offerPrice) {
        this.offerPrice = offerPrice;
    }




    public String getCatalogueId() {
        return catalogueId;
    }

    public void setCatalogueId(String catalogueId) {
        this.catalogueId = catalogueId;
    }

    public String getCatalogueImage() {
        return catalogueImage;
    }

    public void setCatalogueImage(String catalogueImage) {
        this.catalogueImage = catalogueImage;
    }

    public String getCatalogueText() {
        return catalogueText;
    }

    public void setCatalogueText(String catalogueText) {
        this.catalogueText = catalogueText;
    }

    public String getSocietyId() {
        return societyId;
    }

    public void setSocietyId(String societyId) {
        this.societyId = societyId;
    }

    public String getSocietyName() {
        return societyName;
    }

    public void setSocietyName(String societyName) {
        this.societyName = societyName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getWhatsApp() {
        return whatsApp;
    }

    public void setWhatsApp(String whatsApp) {
        this.whatsApp = whatsApp;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }


    public String getServiceId() {
        return serviceId;
    }

    public void setServiceId(String serviceId) {
        this.serviceId = serviceId;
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


    // Default constructor required for calls to
    // DataSnapshot.getValue(User.class)
    public CatalogueModel() {
    }

    // Parcelling part
    public CatalogueModel(Parcel in){

        this.catalogueId = in.readString();
        this.serviceId = in.readString();
        this.serviceName = in.readString();
        this.societyId = in.readString();
        this.societyName = in.readString();
        this.name = in.readString();
        this.phoneNo= in.readString();
        this.whatsApp = in.readString();
        this.catalogueImage= in.readString();
        this.catalogueText= in.readString();
        this.status= in.readString();
        this.createdBy= in.readString();
        this.createdDate= in.readString();
        this.productPrice= in.readDouble();
        this.offerPrice= in.readDouble();
        this.deliveryTime= in.readString();

        this.fixedDeliveryCharge= in.readInt();
        this.amountLessThen= in.readInt();
        this.deliveryCharge= in.readInt();
        this.serviceCategory= in.readString();
        this.appURL= in.readString();

    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {

        dest.writeString(this.catalogueId);
        dest.writeString(this.serviceId);
        dest.writeString(this.serviceName);
        dest.writeString(this.societyId);
        dest.writeString(this.societyName);
        dest.writeString(this.name);
        dest.writeString(this.phoneNo);
        dest.writeString(this.whatsApp);
        dest.writeString(this.catalogueImage);
        dest.writeString(this.catalogueText);
        dest.writeString(this.status);
        dest.writeString(createdBy);
        dest.writeString(createdDate);
        dest.writeDouble(this.productPrice);
        dest.writeDouble(this.offerPrice);
        dest.writeString(this.deliveryTime);
        dest.writeInt(this.fixedDeliveryCharge);
        dest.writeInt(this.amountLessThen);
        dest.writeInt(this.deliveryCharge);
        dest.writeString(this.serviceCategory);
        dest.writeString(this.appURL);
    }
}