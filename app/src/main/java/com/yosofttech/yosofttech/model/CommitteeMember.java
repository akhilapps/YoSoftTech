package com.yosofttech.yosofttech.model;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */
import com.google.firebase.database.IgnoreExtraProperties;

import androidx.annotation.Keep;


@Keep
@IgnoreExtraProperties
public class CommitteeMember {
    private String committeeMemberId;
    private String name;
    private String email;
    private String mobile;
    private String altMobile;
    private String flatNo;
    private String building;
    private String societyAccess;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String country;
    private String status;
    private String createdDate;
    private String adminRole;
    private String language;
    private String pinCode;
    private String clientIP;
    private String deviceID;

    public String getCommitteeMemberId() {
        return committeeMemberId;
    }

    public void setCommitteeMemberId(String committeeMemberId) {
        this.committeeMemberId = committeeMemberId;
    }

    public String getImageId() {
        return imageId;
    }

    public void setImageId(String imageId) {
        this.imageId = imageId;
    }

    private String imageId;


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




    // Default constructor required for calls to
    // DataSnapshot.getValue(User.class)
    public CommitteeMember() {
    }

    public CommitteeMember(String usrId, String name, String email, String mobile, String building, String flatNo) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.building = building;
        this.flatNo = flatNo;


    }

    public String getName(){
        return this.name;
    }
    public String getEmail(){return this.email; }
    public String getMobile(){return this.mobile; }
    public String getBuilding(){return this.building; }
    public String getFlatNo(){return this.flatNo; }



}