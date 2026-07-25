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
public class Service implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public Service createFromParcel(Parcel in) {
            return new Service(in);
        }
        public Service[] newArray(int size) {
            return new Service[size];
        }
    };
    private String id;
    private String ownerName;
    private String serviceName;
    private String serviceShortDesc;
    private String serviceDesc;
    private String email;
    private String mobile;
    private String whatsAppNo;
    private String w4bAppNo;
    private String shopNo;
    private String address;
    private String imageId;
    private String fullImageId;
    private String status;
    private String createdDate;
    private String societyName;
    private String societyId;
    private String city;
    public String pinCode;
    public double latitude;
    public double longitude;
    public String createdBy;
    public String serviceID;
    private String onlineMode;
    private String licenceType;
    private String licenceKey;
    private int graceDays;
    private String field1;
    private String shopOpenTime;
    private String shopCloseTime;
    private String field4;
    private String field5;
    private String serviceSector;
    private String shopOpenClose;
    private String payTM;
    private String googlePay;
    private String phonePay;
    private String UPI;
    private String field6;
    private String field7;
    private String field8;
    private String field9;
    private String field10;
    private String deliveryType;
    private String minDeliveryTime;
    private String slotDeactivateTime;
    private String serviceOwnedBy;
    private String deliveryOption;
    private String pickupPoint;
    private String serviceCategory;
    private String serviceOccupation;
    private String serviceOccupationCode;
    private String orderPrefix="YS";
    private String orderStartCounter="12345";
    private String lastOrderNo="0";
    private String allSociety;
    private String allPinCode;
    private String facebook;
    private String youtube;
    private String website;
    private String slogan;
    private String activationAmount;
    private String activationNoOfMonths;
    private String activationStartDate;
    private String activationEndDate;
    private String serviceFor;
    private String memberShipType;
    private float displaySeq;


    public float getDisplaySeq() {
        return displaySeq;
    }

    public void setDisplaySeq(float displaySeq) {
        this.displaySeq = displaySeq;
    }



    public String getMemberShipType() {
        return memberShipType;
    }

    public void setMemberShipType(String memberShipType) {
        this.memberShipType = memberShipType;
    }



    public String getServiceFor() {
        return serviceFor;
    }

    public void setServiceFor(String serviceFor) {
        this.serviceFor = serviceFor;
    }

    public String getServiceShortDesc() {
        return serviceShortDesc;
    }

    public void setServiceShortDesc(String serviceShortDesc) {
        this.serviceShortDesc = serviceShortDesc;
    }



    public String getFullImageId() {
        return fullImageId;
    }

    public void setFullImageId(String fullImageId) {
        this.fullImageId = fullImageId;
    }



    public String getW4bAppNo() {
        return w4bAppNo;
    }

    public void setW4bAppNo(String w4bAppNo) {
        this.w4bAppNo = w4bAppNo;
    }


    public String getActivationAmount() {
        return activationAmount;
    }

    public void setActivationAmount(String activationAmount) {
        this.activationAmount = activationAmount;
    }

    public String getActivationNoOfMonths() {
        return activationNoOfMonths;
    }

    public void setActivationNoOfMonths(String activationNoOfMonths) {
        this.activationNoOfMonths = activationNoOfMonths;
    }

    public String getActivationStartDate() {
        return activationStartDate;
    }

    public void setActivationStartDate(String activationStartDate) {
        this.activationStartDate = activationStartDate;
    }

    public String getActivationEndDate() {
        return activationEndDate;
    }

    public void setActivationEndDate(String activationEndDate) {
        this.activationEndDate = activationEndDate;
    }

    public String getSlogan() {
        return slogan;
    }

    public void setSlogan(String slogan) {
        this.slogan = slogan;
    }

    public String getSocietyId() {
        return societyId;
    }

    public void setSocietyId(String societyId) {
        this.societyId = societyId;
    }


    public String getFacebook() {
        return facebook;
    }

    public void setFacebook(String facebook) {
        this.facebook = facebook;
    }

    public String getYoutube() {
        return youtube;
    }

    public void setYoutube(String youtube) {
        this.youtube = youtube;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }




    public String getServiceOccupationCode() {
        return serviceOccupationCode;
    }

    public void setServiceOccupationCode(String serviceOccupationCode) {
        this.serviceOccupationCode = serviceOccupationCode;
    }



    public String getAllSociety() {
        return allSociety;
    }

    public void setAllSociety(String allSociety) {
        this.allSociety = allSociety;
    }

    public String getAllPinCode() {
        return allPinCode;
    }

    public void setAllPinCode(String allPinCode) {
        this.allPinCode = allPinCode;
    }



    public String getOrderPrefix() {
        return orderPrefix;
    }

    public void setOrderPrefix(String orderPrefix) {
        this.orderPrefix = orderPrefix;
    }

    public String getOrderStartCounter() {
        return orderStartCounter;
    }

    public void setOrderStartCounter(String orderStartCounter) {
        this.orderStartCounter = orderStartCounter;
    }

    public String getLastOrderNo() {
        return lastOrderNo;
    }

    public void setLastOrderNo(String lastOrderNo) {
        this.lastOrderNo = lastOrderNo;
    }



    public String getServiceCategory() {
        return serviceCategory;
    }

    public void setServiceCategory(String serviceCategory) {
        this.serviceCategory = serviceCategory;
    }





    public String getServiceOccupation() {
        return serviceOccupation;
    }

    public void setServiceOccupation(String serviceOccupation) {
        this.serviceOccupation = serviceOccupation;
    }


    public String getWhatsAppNo() {
        return whatsAppNo;
    }

    public void setWhatsAppNo(String whatsAppNo) {
        this.whatsAppNo = whatsAppNo;
    }

    public String getPickupPoint() {
        return pickupPoint;
    }

    public void setPickupPoint(String pickupPoint) {
        this.pickupPoint = pickupPoint;
    }



    public String getDeliveryOption() {
        return deliveryOption;
    }

    public void setDeliveryOption(String deliveryOption) {
        this.deliveryOption = deliveryOption;
    }


    public String getServiceOwnedBy() {
        return serviceOwnedBy;
    }

    public void setServiceOwnedBy(String serviceOwnedBy) {
        this.serviceOwnedBy = serviceOwnedBy;
    }



    public String getSlotDeactivateTime() {
        return slotDeactivateTime;
    }

    public void setSlotDeactivateTime(String slotDeactivateTime) {
        this.slotDeactivateTime = slotDeactivateTime;
    }




    public String getMinDeliveryTime() {
        return minDeliveryTime;
    }

    public void setMinDeliveryTime(String minDeliveryTime) {
        this.minDeliveryTime = minDeliveryTime;
    }



    public String getField6() {
        return field6;
    }

    public void setField6(String field6) {
        this.field6 = field6;
    }

    public String getField7() {
        return field7;
    }

    public void setField7(String field7) {
        this.field7 = field7;
    }

    public String getField8() {
        return field8;
    }

    public void setField8(String field8) {
        this.field8 = field8;
    }

    public String getField9() {
        return field9;
    }

    public void setField9(String field9) {
        this.field9 = field9;
    }

    public String getField10() {
        return field10;
    }

    public void setField10(String field10) {
        this.field10 = field10;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }


    public String getShopOpenClose() {
        return shopOpenClose;
    }

    public void setShopOpenClose(String shopOpenClose) {
        this.shopOpenClose = shopOpenClose;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }



    public String getPayTM() {
        return payTM;
    }

    public void setPayTM(String payTM) {
        this.payTM = payTM;
    }

    public String getGooglePay() {
        return googlePay;
    }

    public void setGooglePay(String googlePay) {
        this.googlePay = googlePay;
    }

    public String getPhonePay() {
        return phonePay;
    }

    public void setPhonePay(String phonePay) {
        this.phonePay = phonePay;
    }

    public String getUPI() {
        return UPI;
    }

    public void setUPI(String UPI) {
        this.UPI = UPI;
    }




    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }



    public String getLicenceType() {
        return licenceType;
    }

    public void setLicenceType(String licenceType) {
        this.licenceType = licenceType;
    }

    public String getLicenceKey() {
        return licenceKey;
    }

    public void setLicenceKey(String licenceKey) {
        this.licenceKey = licenceKey;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getServiceSector() {
        return serviceSector;
    }

    public void setServiceSector(String serviceSector) {
        this.serviceSector = serviceSector;
    }


    public String getField1() {
        return field1;
    }

    public void setField1(String field1) {
        this.field1 = field1;
    }

    public String getShopOpenTime() {
        return shopOpenTime;
    }

    public void setShopOpenTime(String shopOpenTime) {
        this.shopOpenTime = shopOpenTime;
    }

    public String getShopCloseTime() {
        return shopCloseTime;
    }

    public void setShopCloseTime(String shopCloseTime) {
        this.shopCloseTime = shopCloseTime;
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



    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }



    public String getOnlineMode() {
        return onlineMode;
    }

    public void setOnlineMode(String onlineMode) {
        this.onlineMode = onlineMode;
    }



    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }



    public String getServiceID() {
        return serviceID;
    }

    public void setServiceID(String serviceID) {
        this.serviceID = serviceID;
    }




    public String getServiceDesc() {
        return serviceDesc;
    }

    public void setServiceDesc(String serviceDesc) {
        this.serviceDesc = serviceDesc;
    }



    public String getSocietyName() {
        return societyName;
    }

    public void setSocietyName(String societyName) {
        this.societyName = societyName;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getShopNo() {
        return shopNo;
    }

    public void setShopNo(String shopNo) {
        this.shopNo = shopNo;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }


    public Service(){

    }
    // Default constructor required for calls to
    // DataSnapshot.getValue(User.class)

        // Parcelling part
        public Service(Parcel in){
            this.id = in.readString();
            this.ownerName = in.readString();
            this.serviceName = in.readString();
            this.serviceShortDesc= in.readString();
            this.serviceDesc= in.readString();
            this.email = in.readString();
            this.mobile = in.readString();
            this.whatsAppNo = in.readString();
            this.w4bAppNo = in.readString();
            this.shopNo= in.readString();
            this.address= in.readString();
            this.imageId= in.readString();
            this.fullImageId= in.readString();
            this.status= in.readString();
            this.pinCode= in.readString();
            this.latitude= in.readDouble();
            this.longitude= in.readDouble();
            this.createdBy= in.readString();
            this.serviceID= in.readString();
            this.onlineMode= in.readString();
            this.serviceSector= in.readString();
            this.status= in.readString();
            this.field1= in.readString();
            this.shopOpenTime = in.readString();
            this.shopCloseTime = in.readString();
            this.field4= in.readString();
            this.field5= in.readString();
            this.field6= in.readString();
            this.field7= in.readString();
            this.field8= in.readString();
            this.field9= in.readString();
            this.field10= in.readString();
            this.createdDate = in.readString();
            this.payTM= in.readString();
            this.googlePay= in.readString();
            this.phonePay= in.readString();
            this.UPI = in.readString();
            this.city = in.readString();
            this.societyName = in.readString();
            this.societyId = in.readString();
            this.deliveryType=in.readString();
            this.minDeliveryTime=in.readString();
            this.slotDeactivateTime=in.readString();
            this.serviceOwnedBy=in.readString();
            this.deliveryOption=in.readString();
            this.pickupPoint=in.readString();
            this.serviceCategory=in.readString();
            this.serviceOccupation=in.readString();
            this.orderPrefix=in.readString();
            this.orderStartCounter=in.readString();
            this.lastOrderNo=in.readString();
            this.allSociety=in.readString();
            this.allPinCode=in.readString();
            this.facebook=in.readString();
            this.youtube=in.readString();
            this.website=in.readString();
            this.slogan=in.readString();
            this.graceDays=in.readInt();
            this.activationNoOfMonths=in.readString();
            this.activationAmount=in.readString();
            this.activationStartDate=in.readString();
            this.activationEndDate=in.readString();
            this.serviceOccupationCode=in.readString();
            this.serviceFor=in.readString();
            this.memberShipType=in.readString();
            this.displaySeq=in.readFloat();
        }

        @Override
        public int describeContents() {
            return 0;
        }

        @Override
        public void writeToParcel(Parcel dest, int flags) {

            dest.writeString(this.id);
            dest.writeString(this.ownerName);
            dest.writeString(this.serviceName);
            dest.writeString(this.serviceShortDesc);
            dest.writeString(this.serviceDesc);
            dest.writeString(this.email);
            dest.writeString(this.mobile);
            dest.writeString(this.whatsAppNo);
            dest.writeString(this.w4bAppNo);
            dest.writeString(this.shopNo);
            dest.writeString(this.address);
            dest.writeString(this.imageId);
            dest.writeString(this.fullImageId);
            dest.writeString(this.status);
            dest.writeString(this.pinCode);
            dest.writeDouble(this.latitude);
            dest.writeDouble(this.longitude);
            dest.writeString(this.createdBy);
            dest.writeString(this.serviceID);
            dest.writeString(this.onlineMode);
            dest.writeString(this.serviceSector);
            dest.writeString(this.status);
            dest.writeString(this.field1);
            dest.writeString(this.shopOpenTime);
            dest.writeString(this.shopCloseTime);
            dest.writeString(this.field4);
            dest.writeString(this.field5);
            dest.writeString(this.field6);
            dest.writeString(this.field7);
            dest.writeString(this.field8);
            dest.writeString(this.field9);
            dest.writeString(this.field10);
            dest.writeString(this.createdDate);
            dest.writeString(this.payTM);
            dest.writeString(this.googlePay);
            dest.writeString(this.phonePay);
            dest.writeString(this.UPI);
            dest.writeString(this.city);
            dest.writeString(this.societyName);
            dest.writeString(this.societyId);
            dest.writeString(this.deliveryType);
            dest.writeString(this.minDeliveryTime);
            dest.writeString(this.slotDeactivateTime);
            dest.writeString(this.serviceOwnedBy);
            dest.writeString(this.deliveryOption);
            dest.writeString(this.pickupPoint);
            dest.writeString(this.serviceCategory);
            dest.writeString(this.serviceOccupation);
            dest.writeString(this.orderPrefix);
            dest.writeString(this.orderStartCounter);
            dest.writeString(this.lastOrderNo);
            dest.writeString(this.allSociety);
            dest.writeString(this.allPinCode);
            dest.writeString(this.facebook);
            dest.writeString(this.youtube);
            dest.writeString(this.website);
            dest.writeString(this.slogan);
            dest.writeInt(this.graceDays);
            dest.writeString(this.activationNoOfMonths);
            dest.writeString(this.activationAmount);
            dest.writeString(this.activationStartDate);
            dest.writeString(this.activationEndDate);
            dest.writeString(this.serviceOccupationCode);
            dest.writeString(this.serviceFor);
            dest.writeString(this.memberShipType);
            dest.writeFloat(this.displaySeq);
        }

    @Override
    public String toString() {
        return "Service{" +
                "id='" + id + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", serviceName='" + serviceName + '\'' +
                ", serviceDesc='" + serviceDesc + '\'' +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                ", whatsAppNo='" + whatsAppNo + '\'' +
                ", w4bAppNo='" + w4bAppNo + '\'' +
                ", shopNo='" + shopNo + '\'' +
                ", address='" + address + '\'' +
                ", imageId='" + imageId + '\'' +
                ", fullImageId='" + fullImageId + '\'' +
                ", status='" + status + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", societyName='" + societyName + '\'' +
                ", societyId='" + societyId + '\'' +
                ", city='" + city + '\'' +
                ", pinCode='" + pinCode + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", createdBy='" + createdBy + '\'' +
                ", serviceID='" + serviceID + '\'' +
                ", onlineMode='" + onlineMode + '\'' +
                ", licenceType='" + licenceType + '\'' +
                ", licenceKey='" + licenceKey + '\'' +
                ", graceDays=" + graceDays +
                ", field1='" + field1 + '\'' +
                ", shopOpenTime='" + shopOpenTime + '\'' +
                ", shopCloseTime='" + shopCloseTime + '\'' +
                ", field4='" + field4 + '\'' +
                ", field5='" + field5 + '\'' +
                ", serviceSector='" + serviceSector + '\'' +
                ", shopOpenClose='" + shopOpenClose + '\'' +
                ", payTM='" + payTM + '\'' +
                ", googlePay='" + googlePay + '\'' +
                ", phonePay='" + phonePay + '\'' +
                ", UPI='" + UPI + '\'' +
                ", field6='" + field6 + '\'' +
                ", field7='" + field7 + '\'' +
                ", field8='" + field8 + '\'' +
                ", field9='" + field9 + '\'' +
                ", field10='" + field10 + '\'' +
                ", deliveryType='" + deliveryType + '\'' +
                ", minDeliveryTime='" + minDeliveryTime + '\'' +
                ", slotDeactivateTime='" + slotDeactivateTime + '\'' +
                ", serviceOwnedBy='" + serviceOwnedBy + '\'' +
                ", deliveryOption='" + deliveryOption + '\'' +
                ", pickupPoint='" + pickupPoint + '\'' +
                ", serviceCategory='" + serviceCategory + '\'' +
                ", serviceOccupation='" + serviceOccupation + '\'' +
                ", serviceOccupationCode='" + serviceOccupationCode + '\'' +
                ", orderPrefix='" + orderPrefix + '\'' +
                ", orderStartCounter='" + orderStartCounter + '\'' +
                ", lastOrderNo='" + lastOrderNo + '\'' +
                ", allSociety='" + allSociety + '\'' +
                ", allPinCode='" + allPinCode + '\'' +
                ", facebook='" + facebook + '\'' +
                ", youtube='" + youtube + '\'' +
                ", website='" + website + '\'' +
                ", slogan='" + slogan + '\'' +
                ", activationAmount='" + activationAmount + '\'' +
                ", activationNoOfMonths='" + activationNoOfMonths + '\'' +
                ", activationStartDate='" + activationStartDate + '\'' +
                ", activationEndDate='" + activationEndDate + '\'' +
                '}';
    }
}