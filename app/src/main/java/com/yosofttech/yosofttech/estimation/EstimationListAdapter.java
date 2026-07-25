package com.yosofttech.yosofttech.estimation;

import android.content.Context;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.model.News;
import com.yosofttech.yosofttech.news.NewsViewHolder;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import androidx.recyclerview.widget.RecyclerView;



public class EstimationListAdapter extends RecyclerView.Adapter<EstimationViewHolder> {

    private List<EstimationModel> noteList;
    private Context context;
    private String role;

    public EstimationListAdapter(List<EstimationModel> notes, Context context){
       this.noteList = notes;
        this.context = context;
        this.role = role;

    }

    @Override
    public EstimationViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowView = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_row_news_list, parent, false);
        EstimationViewHolder itemViewHolder = new EstimationViewHolder(rowView);
        return itemViewHolder;
    }

    @Override
    public void onBindViewHolder(EstimationViewHolder holder, int position) {
        //String status ="Pending for Acceptance";
        EstimationModel note = noteList.get(position);
            holder.noteTitle.setText(note.getCustomerName());
            //holder.noteCreateDate.setText(getReadableDateWithTime(note.getDateModified()));
           //String fullDesc = getDetailsDesc(note.getDescription(),note.getApplications());
            holder.noteDesc.setText(note.getCreatedDate());
            //holder.offerPrice.setText("ServiceProduct Price : " + note.getOfferPrice() + " Rs");
            /*if(note.getStatus()!=null && note.getStatus().equalsIgnoreCase("A")){
                status = "Live";
            } else if (note.getStatus()!=null && note.getStatus().equalsIgnoreCase("I")){
                status = "Inactive";
            }*/
            holder.noOfCases.setText(note.getCreatedBy());
            holder.noOfDeaths.setText("More...");


            Glide.with(context)
                    .load(note.getImageId())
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

    public String getCurrentDate() {
        Calendar c = Calendar.getInstance();
        System.out.println("Current time => " + c.getTime());

        SimpleDateFormat df = new SimpleDateFormat("dd-MM-yyyy");
        String formattedDate = df.format(c.getTime());

        return formattedDate;
    }

    public String getCurrentTime(){

        SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss a");
        Date date = new Date();
        System.out.println(formatter.format(date));
        return formatter.format(date);
    }
}
