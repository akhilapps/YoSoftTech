package com.yosofttech.yosofttech.navigation;

import androidx.annotation.Keep;

@Keep
public class DataModel {

    public int icon;
    public String name;

    // Constructor.
    public DataModel(int icon, String name) {

        this.icon = icon;
        this.name = name;
    }

    public DataModel(String name) {

        this.icon = 0;
        this.name = name;
    }
}
