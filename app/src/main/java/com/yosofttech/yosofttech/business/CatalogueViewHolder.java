package com.yosofttech.yosofttech.business;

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
public class CatalogueViewHolder extends RecyclerView.ViewHolder {
    @BindView(R.id.image_view_attachment)
    ImageView attachmentImage;
    @BindView(R.id.txt_view_name)
    TextView name;
    @BindView(R.id.txt_view_price)
    TextView price;
    @BindView(R.id.txt_view_offer_price)
    TextView offerPrice;

    public CatalogueViewHolder(View itemView) {
        super(itemView);
        ButterKnife.bind(this, itemView);
    }
}
