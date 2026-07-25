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
public class Breakfast implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public Breakfast createFromParcel(Parcel in) {
            return new Breakfast(in);
        }

        public Breakfast[] newArray(int size) {
            return new Breakfast[size];
        }
    };
    private String name;
    private String desc;
    private String actualPrice;
    private String offerPrice;
    private String breakfastId;
    private String serviceName;
    private String productType;
    private String instruction;
    private String createdBy;
    private String imageId;
    private String status;
    private String createdDate;
    private String society;
    private String searchKeyword;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;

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



    public String getBreakfastId() {
        return breakfastId;
    }

    public void setBreakfastId(String serviceId) {
        this.breakfastId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }






    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }



    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public String qty;

    public String getSociety() {
        return society;
    }

    public void setSociety(String society) {
        this.society = society;
    }


    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }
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

    public String getActualPrice() {
        return actualPrice;
    }

    public void setActualPrice(String actualPrice) {
        this.actualPrice = actualPrice;
    }

    public String getOfferPrice() {
        return offerPrice;
    }

    public void setOfferPrice(String offerPrice) {
        this.offerPrice = offerPrice;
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
    public Breakfast() {
    }

    // Parcelling part
    public Breakfast(Parcel in){
        this.name = in.readString();
        this.offerPrice = in.readString();
        this.actualPrice= in.readString();
        this.desc= in.readString();
        this.breakfastId= in.readString();
        this.serviceName= in.readString();
        this.productType= in.readString();
        this.instruction= in.readString();
        this.createdBy= in.readString();
        this.imageId= in.readString();
        this.status= in.readString();
        this.createdDate= in.readString();
        this.society= in.readString();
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
        dest.writeString(this.name);
        dest.writeString(this.offerPrice);
        dest.writeString(this.actualPrice);
        dest.writeString(this.desc);
        dest.writeString(breakfastId);
        dest.writeString(serviceName);
        dest.writeString(productType);
        dest.writeString(instruction);
        dest.writeString(createdBy);
        dest.writeString(imageId);
        dest.writeString(status);
        dest.writeString(createdDate);
        dest.writeString(society);
        dest.writeString(searchKeyword);
        dest.writeString(field1);
        dest.writeString(field2);
        dest.writeString(field3);
        dest.writeString(field4);
        dest.writeString(field5);
    }

}