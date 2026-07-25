package com.yosofttech.yosofttech.country;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.yosofttech.yosofttech.R;

import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;

/**
 *
 */
public class CountyViewHolder extends RecyclerView.ViewHolder {

    @BindView(R.id.country_img)
    ImageView countryImage;
    @BindView(R.id.country_name)
    TextView countryName;
    @BindView(R.id.country_code)
    TextView countryCode;
    @BindView(R.id.country_currency)
    TextView countryCurrency;
    @BindView(R.id.tag)
    TextView tag;

    public CountyViewHolder(View itemView) {
        super(itemView);
        ButterKnife.bind(this, itemView);
    }


 /*   public void setFestivalName(String festivalName) {
        this.festivalName.setText(festivalName);
    }

    public void setCityShortName(String cityShortName) {
        this.cityShortName.setText(cityShortName);
    }*/
}
