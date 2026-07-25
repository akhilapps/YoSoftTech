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
public class TeamPlayer implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public TeamPlayer createFromParcel(Parcel in) {
            return new TeamPlayer(in);
        }

        public TeamPlayer[] newArray(int size) {
            return new TeamPlayer[size];
        }
    };
    private String name;
    private String desc;
    private String groupId;
    private String teamId;
    private String playerId;
    private String captainName;
    private String captainEmailId;
    private String createdBy;
    private String imageId;
    private String status;
    private String createdDate;
    private int runs;
    private int balls;
    private int fours;
    private int sixes;
    private float overs;
    private int bowlingRun;
    private String teamName;
    private String searchKeyword;
    private String field1;
    private String field2;
    private String field3;
    private String field4;
    private String field5;

    public float getOvers() {
        return overs;
    }

    public void setOvers(float overs) {
        this.overs = overs;
    }

    public int getBowlingRun() {
        return bowlingRun;
    }

    public void setBowlingRun(int bowlingRun) {
        this.bowlingRun = bowlingRun;
    }



    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }



    public int getRuns() {
        return runs;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public int getBalls() {
        return balls;
    }

    public void setBalls(int balls) {
        this.balls = balls;
    }

    public int getFours() {
        return fours;
    }

    public void setFours(int fours) {
        this.fours = fours;
    }

    public int getSixes() {
        return sixes;
    }

    public void setSixes(int sixes) {
        this.sixes = sixes;
    }



    public String getCaptainEmailId() {
        return captainEmailId;
    }

    public void setCaptainEmailId(String captainEmailId) {
        this.captainEmailId = captainEmailId;
    }



    public String getPlayerId() {
        return playerId;
    }
    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }



    public String getCaptainName() {
        return captainName;
    }

    public void setCaptainName(String captainName) {
        this.captainName = captainName;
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
    public TeamPlayer() {
    }

    // Parcelling part
    public TeamPlayer(Parcel in){
        this.name = in.readString();
        this.desc= in.readString();
        this.groupId= in.readString();
        this.teamId= in.readString();
        this.playerId= in.readString();
        this.captainName= in.readString();
        this.captainEmailId= in.readString();
        this.createdBy= in.readString();

        this.runs= in.readInt();
        this.balls= in.readInt();
        this.fours= in.readInt();
        this.sixes= in.readInt();
        this.teamName= in.readString();

        this.imageId= in.readString();
        this.status= in.readString();
        this.createdDate= in.readString();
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
        dest.writeString(this.playerId);
        dest.writeString(this.captainName);
        dest.writeString(this.captainEmailId);
        dest.writeString(createdBy);

        dest.writeInt(runs);
        dest.writeInt(balls);
        dest.writeInt(fours);
        dest.writeInt(sixes);
        dest.writeString(teamName);

        dest.writeString(imageId);
        dest.writeString(status);
        dest.writeString(createdDate);
        dest.writeString(searchKeyword);
        dest.writeString(field1);
        dest.writeString(field2);
        dest.writeString(field3);
        dest.writeString(field4);
        dest.writeString(field5);
    }

}