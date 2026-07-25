package com.yosofttech.yosofttech.estimation;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.yosofttech.yosofttech.R;

import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * Created by valokafor on 8/26/17.
 */
public class EstimationViewHolder extends RecyclerView.ViewHolder {
    @BindView(R.id.image_view_attachment)
    ImageView attachmentImage;
    @BindView(R.id.text_view_note_title)
    TextView noteTitle;
    @BindView(R.id.text_view_Desc)
    TextView noteDesc;
    @BindView(R.id.text_view_act_price)
    TextView noOfCases;
    @BindView(R.id.text_view_offer_price)
    TextView noOfDeaths;


    public EstimationViewHolder(View itemView) {
        super(itemView);
        ButterKnife.bind(this, itemView);
    }

    public void setNoteTitle(String noteTitle) {
        this.noteTitle.setText(noteTitle);
    }

    public void setDesc(String noteDesc) {
        this.noteDesc.setText(noteDesc);
    }

    public void setNoOfCases(String noOfCases) {
        this.noOfCases.setText(noOfCases);
    }

   public void setNoOfDeaths(String noOfDeaths) {
        this.noOfDeaths.setText(noOfDeaths);
    }
   /* public void setSelectItem(String selected) {
        this.selectItem.setText(selected);
    }*/
}
