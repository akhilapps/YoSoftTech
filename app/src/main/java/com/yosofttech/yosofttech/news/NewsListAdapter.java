package com.yosofttech.yosofttech.news;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.bumptech.glide.Glide;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.model.News;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Created by valokafor on 8/26/17.
 */

public class NewsListAdapter extends RecyclerView.Adapter<NewsViewHolder> {

    private List<News> noteList;
    private Context context;
    private String role;

    public NewsListAdapter(List<News> notes, Context context){
       this.noteList = notes;
        this.context = context;
        this.role = role;

    }

    @Override
    public NewsViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowView = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_row_news_list, parent, false);
        NewsViewHolder itemViewHolder = new NewsViewHolder(rowView);
        return itemViewHolder;
    }

    @Override
    public void onBindViewHolder(NewsViewHolder holder, int position) {
        //String status ="Pending for Acceptance";
        News note = noteList.get(position);
            holder.noteTitle.setText(note.getName());
            //holder.noteCreateDate.setText(getReadableDateWithTime(note.getDateModified()));
           //String fullDesc = getDetailsDesc(note.getDescription(),note.getApplications());
            holder.noteDesc.setText(note.getCreatedDate());
            //holder.offerPrice.setText("ServiceProduct Price : " + note.getOfferPrice() + " Rs");
            /*if(note.getStatus()!=null && note.getStatus().equalsIgnoreCase("A")){
                status = "Live";
            } else if (note.getStatus()!=null && note.getStatus().equalsIgnoreCase("I")){
                status = "Inactive";
            }*/
            holder.noOfCases.setMovementMethod(LinkMovementMethod.getInstance());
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
