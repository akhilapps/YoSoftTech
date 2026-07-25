package com.yosofttech.yosofttech.business;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.yosofttech.yosofttech.R;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import androidx.recyclerview.widget.RecyclerView;


public class CatalogueListAdapter extends RecyclerView.Adapter<CatalogueViewHolder> {

    private List<CatalogueModel> noteList;
    private Context context;
    private String role;

    public CatalogueListAdapter(List<CatalogueModel> notes, Context context){
       this.noteList = notes;
        this.context = context;
        this.role = role;

    }

    @Override
    public CatalogueViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowView = LayoutInflater.from(parent.getContext()).inflate(R.layout.catalogue_row_list, parent, false);
        CatalogueViewHolder itemViewHolder = new CatalogueViewHolder(rowView);
        return itemViewHolder;
    }

    @Override
    public void onBindViewHolder(CatalogueViewHolder holder, int position) {

        CatalogueModel catalogueModel = noteList.get(position);
            holder.name.setText(catalogueModel.getName());
        if (catalogueModel.getProductPrice()>1) {
            holder.price.setText(context.getResources().getString(R.string.rs) + " " + String.format("%,.2f", catalogueModel.getProductPrice()));
        }
            if (catalogueModel.getOfferPrice()>1) {
                holder.offerPrice.setText(context.getResources().getString(R.string.rs) +" "+ String.format("%,.2f", catalogueModel.getOfferPrice()));
            }
            Glide.with(context)
                    .load(catalogueModel.getCatalogueImage())
                    .placeholder(R.drawable.ic_image_ash_24dp)
                    .into(holder.attachmentImage);
        }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    private String getReadableDateWithTime(long date){

        String displayDate = new SimpleDateFormat("MMM dd, yyyy - h:mm a").format(new Date(date));
        return displayDate;
    }
}
