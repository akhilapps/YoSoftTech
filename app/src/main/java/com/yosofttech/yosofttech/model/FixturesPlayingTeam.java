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
public class FixturesPlayingTeam implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public FixturesPlayingTeam createFromParcel(Parcel in) {
            return new FixturesPlayingTeam(in);
        }

        public FixturesPlayingTeam[] newArray(int size) {
            return new FixturesPlayingTeam[size];
        }
    };
    private String name;
    private String desc;
    private String fixturePlayingId;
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
    private List<TeamPlayer> team = new ArrayList<>();
    private String bat;
    private String teamName;
    private String searchKeyword;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;
    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }



    public String getBat() {
        return bat;
    }

    public void setBat(String bat) {
        this.bat = bat;
    }


    public List<TeamPlayer> getTeam() {
        return team;
    }

    public void setTeam(List<TeamPlayer> team) {
        this.team = team;
    }




    public String getFixturePlayingId() {
        return fixturePlayingId;
    }

    public void setFixturePlayingId(String fixturePlayingId) {
        this.fixturePlayingId = fixturePlayingId;
    }






    public String getFixtureId() {
        return fixtureId;
    }

    public void setFixtureId(String fixtureId) {
        this.fixtureId = fixtureId;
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
    public FixturesPlayingTeam() {
    }

    // Parcelling part
    public FixturesPlayingTeam(Parcel in){
        this.name = in.readString();
        this.desc= in.readString();
        this.fixturePlayingId= in.readString();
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
        this.team = in.readArrayList(TeamPlayer.class.getClassLoader());
        this.bat= in.readString();
        this.teamName= in.readString();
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
        dest.writeString(this.fixturePlayingId);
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
        dest.writeList(team);
        dest.writeString(bat);
        dest.writeString(teamName);
        dest.writeString(searchKeyword);
        dest.writeString(field1);
        dest.writeString(field2);
        dest.writeString(field3);
        dest.writeString(field4);
        dest.writeString(field5);
    }

}