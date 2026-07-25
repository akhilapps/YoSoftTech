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
public class Fixtures implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public Fixtures createFromParcel(Parcel in) {
            return new Fixtures(in);
        }

        public Fixtures[] newArray(int size) {
            return new Fixtures[size];
        }
    };
    private String name;
    private String desc;
    private String groupId;
    private String fixtureId;
    private String createdBy;
    private String imageId;
    private String status;
    private String createdDate;
    private String teamOneName;
    private String teamTwoName;
    private String teamOneId;
    private String teamTwoId;
    private Team teamOne;
    private Team teamTwo;
    private String toss;
    private String battingTeamName;
    private String bowlingTeamName;
    private String searchKeyword;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;

    public String getBattingTeamName() {
        return battingTeamName;
    }

    public void setBattingTeamName(String battingTeamName) {
        this.battingTeamName = battingTeamName;
    }

    public String getBowlingTeamName() {
        return bowlingTeamName;
    }

    public void setBowlingTeamName(String bowlingTeamName) {
        this.bowlingTeamName = bowlingTeamName;
    }



    public String getToss() {
        return toss;
    }

    public void setToss(String toss) {
        this.toss = toss;
    }



    public String getFixtureId() {
        return fixtureId;
    }

    public void setFixtureId(String fixtureId) {
        this.fixtureId = fixtureId;
    }



    public Team getTeamTwo() {
        return teamTwo;
    }

    public void setTeamTwo(Team teamTwo) {
        this.teamTwo = teamTwo;
    }


    public Team getTeamOne() {
        return teamOne;
    }

    public void setTeamOne(Team teamOne) {
        this.teamOne = teamOne;
    }



    public String getTeamOneId() {
        return teamOneId;
    }

    public void setTeamOneId(String teamOneId) {
        this.teamOneId = teamOneId;
    }

    public String getTeamTwoId() {
        return teamTwoId;
    }

    public void setTeamTwoId(String teamTwoId) {
        this.teamTwoId = teamTwoId;
    }



    public String getTeamOneName() {
        return teamOneName;
    }

    public void setTeamOneName(String teamOneName) {
        this.teamOneName = teamOneName;
    }

    public String getTeamTwoName() {
        return teamTwoName;
    }

    public void setTeamTwoName(String teamTwoName) {
        this.teamTwoName = teamTwoName;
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
    public Fixtures() {
    }

    // Parcelling part
    public Fixtures(Parcel in){
        this.name = in.readString();
        this.desc= in.readString();
        this.groupId= in.readString();
        this.fixtureId= in.readString();
        this.createdBy= in.readString();
        this.imageId= in.readString();
        this.status= in.readString();
        this.createdDate= in.readString();
        this.teamOneName=in.readString();
        this.teamTwoName = in.readString();
        this.teamOneId=in.readString();
        this.teamTwoId = in.readString();
        this.teamOne = (Team) in.readParcelable(Team.class.getClassLoader());
        this.teamTwo = (Team) in.readParcelable(Team.class.getClassLoader());
        this.toss=in.readString();
        this.battingTeamName=in.readString();
        this.bowlingTeamName=in.readString();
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
        dest.writeString(this.fixtureId);
        dest.writeString(createdBy);
        dest.writeString(imageId);
        dest.writeString(status);
        dest.writeString(createdDate);
        dest.writeString(teamOneName);
        dest.writeString(teamTwoName);
        dest.writeString(teamOneId);
        dest.writeString(teamTwoId);
        dest.writeParcelable(teamOne, flags);
        dest.writeParcelable(teamTwo, flags);
        dest.writeString(toss);
        dest.writeString(battingTeamName);
        dest.writeString(bowlingTeamName);

        dest.writeString(searchKeyword);
        dest.writeString(field1);
        dest.writeString(field2);
        dest.writeString(field3);
        dest.writeString(field4);
        dest.writeString(field5);
    }

}