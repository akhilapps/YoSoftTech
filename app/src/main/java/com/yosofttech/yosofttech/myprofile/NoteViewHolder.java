package com.yosofttech.yosofttech.myprofile;

import androidx.recyclerview.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.yosofttech.yosofttech.R;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * Created by valokafor on 8/26/17.
 */
public class NoteViewHolder extends RecyclerView.ViewHolder {
    @BindView(R.id.image_view_attachment)
    ImageView attachmentImage;
    @BindView(R.id.text_view_note_title)
    TextView noteTitle;
    @BindView(R.id.text_view_Desc)
    TextView noteDesc;
    @BindView(R.id.text_view_act_price)
    TextView actualPrice;

    @BindView(R.id.text_view_offer_price)
    TextView offerPrice;
    /*@BindView(R.id.image_view_delete)
    ImageView deleteButton;

    @BindView(R.id.selectItem)
    CheckBox selectItem;*/


    public NoteViewHolder(View itemView) {
        super(itemView);
        ButterKnife.bind(this, itemView);
    }

    public void setNoteTitle(String noteTitle) {
        this.noteTitle.setText(noteTitle);
    }

    public void setDesc(String noteDesc) {
        this.noteDesc.setText(noteDesc);
    }

    public void setActualPrice(String actualPrice) {
        this.actualPrice.setText(actualPrice);
    }

    public void setOfferPrice(String offerPrice) {
        this.actualPrice.setText(offerPrice);
    }

   /* public void setSelectItem(String selected) {
        this.selectItem.setText(selected);
    }*/
}
