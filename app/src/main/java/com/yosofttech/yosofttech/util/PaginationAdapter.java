package com.yosofttech.yosofttech.util;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.model.News;

import java.util.List;


/**
 * Created by Suleiman on 19/10/16.
 */

public class PaginationAdapter extends RecyclerView.Adapter<NewsViewHolder> {

    private static final int ITEM = 0;
    private static final int LOADING = 1;

    private List<News> movies;
    private Context context;

    private boolean isLoadingAdded = false;

    /*public PaginationAdapter(Context context) {
        this.context = context;
        movies = new ArrayList<>();
    }*/
    public List<News> getMovies() {
        return movies;
    }

    public void setMovies(List<News> movies) {
        this.movies = movies;
    }

    private List<News> noteList;

    private String role;

    public PaginationAdapter(List<News> notes, Context context){
        this.noteList = notes;
        this.context = context;
        this.role = role;

    }

    /**
     * --------------------------View Holder -------------------
     * @param parent
     * @param viewType
     * @return
     */

    @Override
    public NewsViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        NewsViewHolder viewHolder = null;
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());

        switch (viewType) {
            case ITEM:
                viewHolder = getViewHolder(parent, inflater);
                break;
            case LOADING:
                View v2 = inflater.inflate(R.layout.item_progress, parent, false);
                viewHolder = new NewsViewHolder(v2);
                break;
        }
        return viewHolder;
    }

    @NonNull
    private NewsViewHolder getViewHolder(ViewGroup parent, LayoutInflater inflater) {
        View rowView = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_row_news_list, parent, false);
        NewsViewHolder itemViewHolder = new NewsViewHolder(rowView);
        return itemViewHolder;
    }
/*
    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {

        News movie = movies.get(position);

        switch (getItemViewType(position)) {
            case ITEM:
                MovieVH movieVH = (MovieVH) holder;
                movieVH.textView.setText("Title : " + movie.getName());
                Glide.with(context).load(movie.getImageId()).into(movieVH.imgView);
                ///movieVH.like.setText("Likes : "+movie.getLike());
                //movieVH.usrComments.setText("Comments : " + movie.getComments());
                break;
            case LOADING:
//                Do nothing
                break;
        }

    }*/



    /*@Override
    public NewsViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowView = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_row_news_list, parent, false);
        NewsViewHolder itemViewHolder = new NewsViewHolder(rowView);
        return itemViewHolder;
    }*/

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
        return movies == null ? 0 : movies.size();
    }

    @Override
    public int getItemViewType(int position) {
        return (position == movies.size() - 1 && isLoadingAdded) ? LOADING : ITEM;
    }

    /*
   Helpers
   _________________________________________________________________________________________________
    */

    public void add(News mc) {
        movies.add(mc);
        notifyItemInserted(movies.size() - 1);
    }

    public void addAll(List<News> mcList) {
        for (News mc : mcList) {
            add(mc);
        }
    }

    public void remove(News city) {
        int position = movies.indexOf(city);
        if (position > -1) {
            movies.remove(position);
            notifyItemRemoved(position);
        }
    }

    public void clear() {
        isLoadingAdded = false;
        while (getItemCount() > 0) {
            remove(getItem(0));
        }
    }

    public boolean isEmpty() {
        return getItemCount() == 0;
    }


    public void addLoadingFooter() {
        isLoadingAdded = true;
        add(new News());
    }

    public void removeLoadingFooter() {
        isLoadingAdded = false;

        int position = movies.size() - 1;
        News item = getItem(position);

        if (item != null) {
            movies.remove(position);
            notifyItemRemoved(position);
        }
    }

    public News getItem(int position) {
        return movies.get(position);
    }


   /*
   View Holders
   _________________________________________________________________________________________________
    */

    /**
     * Main list's content ViewHolder
     */
    protected class MovieVH extends RecyclerView.ViewHolder {
        private TextView textView;
        private ImageView imgView;
        private TextView like;
        private TextView usrComments;

        public MovieVH(View itemView) {
            super(itemView);


            //like = (TextView) itemView.findViewById(R.id.likeView);
            //usrComments = (TextView) itemView.findViewById(R.id.comments);

        }
    }


    protected class LoadingVH extends RecyclerView.ViewHolder {

        public LoadingVH(View itemView) {
            super(itemView);
        }
    }
}
