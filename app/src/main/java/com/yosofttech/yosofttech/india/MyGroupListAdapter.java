package com.yosofttech.yosofttech.india;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.model.State;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * Created by valokafor on 8/26/17.
 */

public class MyGroupListAdapter extends RecyclerView.Adapter<MyGroupViewHolder> {

    private List<State> noteList;
    private Context context;
    private String role;

    public MyGroupListAdapter(List<State> notes, Context context){
       this.noteList = notes;
        this.context = context;
        this.role = role;

    }

    @Override
    public MyGroupViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowView = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_row_offer_list, parent, false);
        MyGroupViewHolder itemViewHolder = new MyGroupViewHolder(rowView);
        return itemViewHolder;
    }

    @Override
    public void onBindViewHolder(MyGroupViewHolder holder, int position) {
        //String status ="Pending for Acceptance";
        State note = noteList.get(position);
            holder.noteTitle.setText(note.getName());
            //holder.noteCreateDate.setText(getReadableDateWithTime(note.getDateModified()));
           //String fullDesc = getDetailsDesc(note.getDescription(),note.getApplications());

            //holder.offerPrice.setText("ServiceProduct Price : " + note.getOfferPrice() + " Rs");
            /*if(note.getStatus()!=null && note.getStatus().equalsIgnoreCase("A")){
                status = "Live";
            } else if (note.getStatus()!=null && note.getStatus().equalsIgnoreCase("I")){
                status = "Inactive";
            }*/
            //holder..setText(note.getExpFrom() +"-" + note.getExpTo() + " yrs.");
           try {
               Glide.with(context)
                       //.load(URLDecoder.decode(note.getImageId(), "UTF-8"))
                       .load(note.getImageId())
                       .into(holder.attachmentImage);
           }catch (Exception r) {

           }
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
