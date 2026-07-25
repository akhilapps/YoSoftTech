package com.yosofttech.yosofttech.model;

/**
 * Created by AKHILESHAkhil on 11-12-2017.
 */

import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.database.IgnoreExtraProperties;

import java.util.ArrayList;
import java.util.List;

import androidx.annotation.Keep;

@Keep
@IgnoreExtraProperties
public class Team implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public Team createFromParcel(Parcel in) {
            return new Team(in);
        }

        public Team[] newArray(int size) {
            return new Team[size];
        }
    };
    private String name;
    private String desc;
    private String groupId;
    private String teamId;
    private String captainName;
    private String captainEmail;
    private String captainMobile;
    private String createdBy;
    private String imageId;
    private String status;
    private String createdDate;
    private List<TeamPlayer> teamMember = new ArrayList<>();
    private String searchKeyword;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;

    public List<TeamPlayer> getTeamMember() {
        return teamMember;
    }

    public void setTeamMember(List<TeamPlayer> teamMember) {
        this.teamMember = teamMember;
    }



    public String getCaptainName() {
        return captainName;
    }

    public void setCaptainName(String captainName) {
        this.captainName = captainName;
    }

    public String getCaptainEmail() {
        return captainEmail;
    }

    public void setCaptainEmail(String captainEmail) {
        this.captainEmail = captainEmail;
    }

    public String getCaptainMobile() {
        return captainMobile;
    }

    public void setCaptainMobile(String captainMobile) {
        this.captainMobile = captainMobile;
    }



    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }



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

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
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
    public Team() {
    }

    // Parcelling part
    public Team(Parcel in){
        this.name = in.readString();
        this.desc= in.readString();
        this.groupId= in.readString();
        this.teamId= in.readString();
        this.captainName= in.readString();
        this.captainEmail= in.readString();
        this.captainMobile= in.readString();
        this.createdBy= in.readString();
        this.imageId= in.readString();
        this.status= in.readString();
        this.createdDate= in.readString();
        this.teamMember = in.readArrayList(TeamPlayer.class.getClassLoader());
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
        dest.writeString(this.desc);
        dest.writeString(this.groupId);
        dest.writeString(this.teamId);
        dest.writeString(this.captainName);
        dest.writeString(this.captainEmail);
        dest.writeString(this.captainMobile);
        dest.writeString(createdBy);
        dest.writeString(imageId);
        dest.writeString(status);
        dest.writeString(createdDate);
        dest.writeList(teamMember);
        dest.writeString(searchKeyword);
        dest.writeString(field1);
        dest.writeString(field2);
        dest.writeString(field3);
        dest.writeString(field4);
        dest.writeString(field5);
    }

}