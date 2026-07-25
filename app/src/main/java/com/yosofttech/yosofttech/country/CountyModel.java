package com.yosofttech.yosofttech.country;


import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.database.IgnoreExtraProperties;

import androidx.annotation.Keep;


@Keep
@IgnoreExtraProperties
public class CountyModel implements Parcelable {

    public static final Creator CREATOR = new Creator() {
        public CountyModel createFromParcel(Parcel in) {
            return new CountyModel(in);
        }

        public CountyModel[] newArray(int size) {
            return new CountyModel[size];
        }
    };


    public String getCountryId() {
        return countryId;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLogo() {
        return logo;
    }

    public void setLogo(int logo) {
        this.logo = logo;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getAbb() {
        return abb;
    }

    public void setAbb(String abb) {
        this.abb = abb;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    private String countryId;
    private String name;
    private int logo;
    private String code;
    private String abb;
    private String currency;









    public CountyModel() {
    }

    public CountyModel(Parcel in){

        this.countryId = in.readString();
        this.name = in.readString();
        this.logo = in.readInt();
        this.code = in.readString();
        this.abb = in.readString();
        this.currency = in.readString();
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {


        dest.writeString(this.countryId);
        dest.writeString(this.name);
        dest.writeInt(this.logo);
        dest.writeString(this.code);
        dest.writeString(this.abb);
        dest.writeString(this.currency);

    }


    @Override
    public String toString() {
        return "CountyModel{" +
                "countryId='" + countryId + '\'' +
                ", name='" + name + '\'' +
                ", logo=" + logo +
                ", code='" + code + '\'' +
                ", abb='" + abb + '\'' +
                ", currency='" + currency + '\'' +
                '}';
    }
}