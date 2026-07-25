package com.yosofttech.yosofttech.registration;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */
import com.google.firebase.database.IgnoreExtraProperties;

import androidx.annotation.Keep;

@Keep
@IgnoreExtraProperties
public class LoginUserModel {
    private String usrId;
    private String name;
    private String email;
    private String mobile;
    private String altMobile;
    private String flatNo;
    private String building;
    private String society;
    private String societyAccess;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String country;
    private String countryCode;
    private String currency;
    private String status;
    private String createdDate;
    private String role;
    private String adminRole;
    private String sellerAccount;
    private String language;
    private String pinCode;
    private String clientIP;
    private String deviceID;
    private String officeLocation;
    private String playerId;
    private String uid;
    private String userProfileImg;
    private String dialingCode;
    private String profileType;
    private String fingerPrintAuth;

    public String getFingerPrintAuth() {
        return fingerPrintAuth;
    }

    public void setFingerPrintAuth(String fingerPrintAuth) {
        this.fingerPrintAuth = fingerPrintAuth;
    }



    public String getProfileType() {
        return profileType;
    }

    public void setProfileType(String profileType) {
        this.profileType = profileType;
    }



    public String getDialingCode() {
        return dialingCode;
    }

    public void setDialingCode(String dialingCode) {
        this.dialingCode = dialingCode;
    }



    public String getUserProfileImg() {
        return userProfileImg;
    }

    public void setUserProfileImg(String userProfileImg) {
        this.userProfileImg = userProfileImg;
    }




    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }



    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }



    public String getPlayerId() {
        return playerId;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }



    public String getOfficeLocation() {
        return officeLocation;
    }

    public void setOfficeLocation(String officeLocation) {
        this.officeLocation = officeLocation;
    }






    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }



    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
    public String getSellerAccount() {
        return sellerAccount;
    }

    public void setSellerAccount(String sellerAccount) {
        this.sellerAccount = sellerAccount;
    }

    public String getTenantMapping() {
        return tenantMapping;
    }

    public void setTenantMapping(String tenantMapping) {
        this.tenantMapping = tenantMapping;
    }

    public String tenantMapping;



    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getSocietyAccess() {
        return societyAccess;
    }

    public void setSocietyAccess(String societyAccess) {
        this.societyAccess = societyAccess;
    }



    public String getClientIP() {
        return clientIP;
    }

    public void setClientIP(String clientIP) {
        this.clientIP = clientIP;
    }

    public String getDeviceID() {
        return deviceID;
    }

    public void setDeviceID(String deviceID) {
        this.deviceID = deviceID;
    }



    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSociety() {
        return society;
    }

    public void setSociety(String society) {
        this.society = society;
    }

    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }


    public String getAdminRole() {
        return adminRole;
    }

    public void setAdminRole(String adminRole) {
        this.adminRole = adminRole;
    }



    public String getAltMobile() {
        return altMobile;
    }

    public void setAltMobile(String altMobile) {
        this.altMobile = altMobile;
    }



    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setBuilding(String building) {
        this.building = building;
    }

    public void setFlatNo(String flatNo) {
        this.flatNo = flatNo;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUsrId() {
        return usrId;
    }

    public void setUsrId(String usrId) {
        this.usrId = usrId;
    }

    // Default constructor required for calls to
    // DataSnapshot.getValue(User.class)
    public LoginUserModel() {
    }

    public LoginUserModel(String usrId, String name, String email, String mobile, String building, String flatNo) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.building = building;
        this.flatNo = flatNo;
        this.usrId = usrId;
    }

    public String getName(){
        return this.name;
    }
    public String getEmail(){return this.email; }
    public String getMobile(){return this.mobile; }
    public String getBuilding(){return this.building; }
    public String getFlatNo(){return this.flatNo; }

    @Override
    public String toString() {
        return "LoginUserModel{" +
                "usrId='" + usrId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                ", altMobile='" + altMobile + '\'' +
                ", flatNo='" + flatNo + '\'' +
                ", building='" + building + '\'' +
                ", society='" + society + '\'' +
                ", societyAccess='" + societyAccess + '\'' +
                ", addressLine1='" + addressLine1 + '\'' +
                ", addressLine2='" + addressLine2 + '\'' +
                ", city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", country='" + country + '\'' +
                ", countryCode='" + countryCode + '\'' +
                ", currency='" + currency + '\'' +
                ", status='" + status + '\'' +
                ", createdDate='" + createdDate + '\'' +
                ", role='" + role + '\'' +
                ", adminRole='" + adminRole + '\'' +
                ", sellerAccount='" + sellerAccount + '\'' +
                ", language='" + language + '\'' +
                ", pinCode='" + pinCode + '\'' +
                ", clientIP='" + clientIP + '\'' +
                ", deviceID='" + deviceID + '\'' +
                ", officeLocation='" + officeLocation + '\'' +
                ", playerId='" + playerId + '\'' +
                ", uid='" + uid + '\'' +
                ", userProfileImg='" + userProfileImg + '\'' +
                ", dialingCode='" + dialingCode + '\'' +
                ", profileType='" + profileType + '\'' +
                ", fingerPrintAuth='" + fingerPrintAuth + '\'' +
                ", tenantMapping='" + tenantMapping + '\'' +
                '}';
    }
}