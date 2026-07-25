package com.yosofttech.yosofttech.estimation;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */

import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.database.IgnoreExtraProperties;

import androidx.annotation.Keep;

@Keep
@IgnoreExtraProperties
public class EstimationModel implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public EstimationModel createFromParcel(Parcel in) {
            return new EstimationModel(in);
        }

        public EstimationModel[] newArray(int size) {
            return new EstimationModel[size];
        }
    };



    private String estimationId;
    private String customerName;
    private String mobileNumber;
    private String login1="N";
    private String login2="Y";
    private String login3="N";
    private String design1="Y";
    private String design2="N";
    private String design3="N";

    private String thirdParty1="N";
    private String thirdParty2="N";
    private String thirdParty3="N";

    private String database1="Y";
    private String database2="N";
    private String database3="N";

    private String notification1="N";
    private String notification2="N";
    private String notification3="N";

    private String sms1="N";
    private String sms2="N";
    private String sms3="N";

    private String inAppPurchase1="N";
    private String inAppPurchase2="N";
    private String inAppPurchase3="N";

    private String earning1="N";
    private String earning2="N";
    private String earning3="N";
    private String articleId;
    private String createdBy;
    private String imageId;
    private String status;
    private String createdDate;
    private String searchKeyword;
    private int totalAmount;
    private String requirement;

    public String getRequirement() {
        return requirement;
    }

    public void setRequirement(String requirement) {
        this.requirement = requirement;
    }



    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }


    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }



    public String getThirdParty1() {
        return thirdParty1;
    }

    public void setThirdParty1(String thirdParty1) {
        this.thirdParty1 = thirdParty1;
    }

    public String getThirdParty2() {
        return thirdParty2;
    }

    public void setThirdParty2(String thirdParty2) {
        this.thirdParty2 = thirdParty2;
    }

    public String getThirdParty3() {
        return thirdParty3;
    }

    public void setThirdParty3(String thirdParty3) {
        this.thirdParty3 = thirdParty3;
    }

    public String getDatabase1() {
        return database1;
    }

    public void setDatabase1(String database1) {
        this.database1 = database1;
    }

    public String getDatabase2() {
        return database2;
    }

    public void setDatabase2(String database2) {
        this.database2 = database2;
    }

    public String getDatabase3() {
        return database3;
    }

    public void setDatabase3(String database3) {
        this.database3 = database3;
    }

    public String getNotification1() {
        return notification1;
    }

    public void setNotification1(String notification1) {
        this.notification1 = notification1;
    }

    public String getNotification2() {
        return notification2;
    }

    public void setNotification2(String notification2) {
        this.notification2 = notification2;
    }

    public String getNotification3() {
        return notification3;
    }

    public void setNotification3(String notification3) {
        this.notification3 = notification3;
    }

    public String getSms1() {
        return sms1;
    }

    public void setSms1(String sms1) {
        this.sms1 = sms1;
    }

    public String getSms2() {
        return sms2;
    }

    public void setSms2(String sms2) {
        this.sms2 = sms2;
    }

    public String getSms3() {
        return sms3;
    }

    public void setSms3(String sms3) {
        this.sms3 = sms3;
    }

    public String getInAppPurchase1() {
        return inAppPurchase1;
    }

    public void setInAppPurchase1(String inAppPurchase1) {
        this.inAppPurchase1 = inAppPurchase1;
    }

    public String getInAppPurchase2() {
        return inAppPurchase2;
    }

    public void setInAppPurchase2(String inAppPurchase2) {
        this.inAppPurchase2 = inAppPurchase2;
    }

    public String getInAppPurchase3() {
        return inAppPurchase3;
    }

    public void setInAppPurchase3(String inAppPurchase3) {
        this.inAppPurchase3 = inAppPurchase3;
    }

    public String getEarning1() {
        return earning1;
    }

    public void setEarning1(String earning1) {
        this.earning1 = earning1;
    }

    public String getEarning2() {
        return earning2;
    }

    public void setEarning2(String earning2) {
        this.earning2 = earning2;
    }

    public String getEarning3() {
        return earning3;
    }

    public void setEarning3(String earning3) {
        this.earning3 = earning3;
    }

    public String getEstimationId() {
        return estimationId;
    }

    public void setEstimationId(String estimationId) {
        this.estimationId = estimationId;
    }

    public String getDesign1() {
        return design1;
    }

    public void setDesign1(String design1) {
        this.design1 = design1;
    }

    public String getDesign2() {
        return design2;
    }

    public void setDesign2(String design2) {
        this.design2 = design2;
    }

    public String getDesign3() {
        return design3;
    }

    public void setDesign3(String design3) {
        this.design3 = design3;
    }

    public String getLogin1() {
        return login1;
    }

    public void setLogin1(String login1) {
        this.login1 = login1;
    }

    public String getLogin2() {
        return login2;
    }

    public void setLogin2(String login2) {
        this.login2 = login2;
    }

    public String getLogin3() {
        return login3;
    }

    public void setLogin3(String login3) {
        this.login3 = login3;
    }

    public String getArticleId() {
        return articleId;
    }

    public void setArticleId(String articleId) {
        this.articleId = articleId;
    }










    public String getSearchKeyword() {
        return searchKeyword;
    }

    public void setSearchKeyword(String searchKeyword) {
        this.searchKeyword = searchKeyword;
    }











    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public String qty;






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
    public EstimationModel() {
    }

    // Parcelling part
    public EstimationModel(Parcel in){
        this.estimationId = in.readString();
        this.customerName = in.readString();
        this.mobileNumber= in.readString();
        this.login1 = in.readString();
        this.login2= in.readString();
        this.login3= in.readString();

        this.design1 = in.readString();
        this.design2= in.readString();
        this.design3= in.readString();

        this.thirdParty1= in.readString();
        this.thirdParty2= in.readString();
        this.thirdParty3= in.readString();

        this.database1= in.readString();
        this.database2= in.readString();
        this.database3= in.readString();

        this.notification1= in.readString();
        this.notification2= in.readString();
        this.notification3= in.readString();

        this.sms1= in.readString();
        this.sms2= in.readString();
        this.sms3= in.readString();

        this.inAppPurchase1= in.readString();
        this.inAppPurchase2= in.readString();
        this.inAppPurchase3= in.readString();

        this.earning1= in.readString();
        this.earning2= in.readString();
        this.earning3= in.readString();

        this.articleId= in.readString();
        this.createdBy= in.readString();
        this.imageId= in.readString();
        this.status= in.readString();

        this.createdDate= in.readString();
        this.searchKeyword= in.readString();
        this.totalAmount = in.readInt();
        this.requirement= in.readString();
    }
    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        //dest.writeLong(this.id);
        dest.writeString(this.estimationId);
        dest.writeString(this.customerName);
        dest.writeString(this.mobileNumber);
        dest.writeString(this.login1);
        dest.writeString(this.login2);
        dest.writeString(this.login3);

        dest.writeString(this.design1);
        dest.writeString(this.design2);
        dest.writeString(this.design3);

        dest.writeString(this.thirdParty1);
        dest.writeString(this.thirdParty2);
        dest.writeString(this.thirdParty3);

        dest.writeString(this.database1);
        dest.writeString(this.database2);
        dest.writeString(this.database3);

        dest.writeString(this.notification1);
        dest.writeString(this.notification2);
        dest.writeString(this.notification3);

        dest.writeString(this.sms1);
        dest.writeString(this.sms2);
        dest.writeString(this.sms3);

        dest.writeString(this.inAppPurchase1);
        dest.writeString(this.inAppPurchase2);
        dest.writeString(this.inAppPurchase3);

        dest.writeString(this.earning1);
        dest.writeString(this.earning2);
        dest.writeString(this.earning3);

        dest.writeString(this.articleId);
        dest.writeString(createdBy);
        dest.writeString(imageId);
        dest.writeString(status);

        dest.writeString(createdDate);
        dest.writeString(searchKeyword);
        dest.writeInt(totalAmount);
        dest.writeString(requirement);
    }

    @Override
    public String toString() {
        return "EstimationModel{" +
                "login1='" + login1 + '\'' +
                ", login2='" + login2 + '\'' +
                ", login3='" + login3 + '\'' +
                ", design1='" + design1 + '\'' +
                ", design2='" + design2 + '\'' +
                ", design3='" + design3 + '\'' +
                ", thirdParty1='" + thirdParty1 + '\'' +
                ", thirdParty2='" + thirdParty2 + '\'' +
                ", thirdParty3='" + thirdParty3 + '\'' +
                ", database1='" + database1 + '\'' +
                ", database2='" + database2 + '\'' +
                ", database3='" + database3 + '\'' +
                ", notification1='" + notification1 + '\'' +
                ", notification2='" + notification2 + '\'' +
                ", notification3='" + notification3 + '\'' +
                ", sms1='" + sms1 + '\'' +
                ", sms2='" + sms2 + '\'' +
                ", sms3='" + sms3 + '\'' +
                ", inAppPurchase1='" + inAppPurchase1 + '\'' +
                ", inAppPurchase2='" + inAppPurchase2 + '\'' +
                ", inAppPurchase3='" + inAppPurchase3 + '\'' +
                ", earning1='" + earning1 + '\'' +
                ", earning2='" + earning2 + '\'' +
                ", earning3='" + earning3 + '\'' +
                ", articleId='" + articleId + '\'' +
                ", createdBy='" + createdBy + '\'' +
                ", imageId='" + imageId + '\'' +
                ", status='" + status + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", searchKeyword='" + searchKeyword + '\'' +
                ", qty='" + qty + '\'' +
                '}';
    }
}