package com.yosofttech.yosofttech.country;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;


import com.yosofttech.yosofttech.R;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import androidx.recyclerview.widget.RecyclerView;


public class CountryListAdapter extends RecyclerView.Adapter<CountyViewHolder> implements Filterable {

    private List<CountyModel> noteList;
    private List<CountyModel> tempNoteList;
    private Context context;
    private String role;

    public CountryListAdapter(List<CountyModel> notes, Context context){
        this.noteList = notes;
        this.tempNoteList = notes;
        this.context = context;
        this.role = role;

    }
    public CountryListAdapter(){

        this.context = context;
        this.role = role;

    }
    @Override
    public CountyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View rowView = LayoutInflater.from(parent.getContext()).inflate(R.layout.country_row_list, parent, false);
        CountyViewHolder itemViewHolder = new CountyViewHolder(rowView);
        return itemViewHolder;
    }

    @Override
    public void onBindViewHolder(CountyViewHolder holder, int position) {

        CountyModel countryModel = noteList.get(position);
           holder.countryName.setText(countryModel.getName()+" ("+countryModel.getAbb()+")");
           holder.countryCode.setText(countryModel.getCode());
           holder.countryImage.setBackgroundResource(countryModel.getLogo());
           holder.countryCurrency.setText(countryModel.getCurrency());
           holder.tag.setText(String.valueOf(position));

         /*   Glide.with(context)
                    .load(countryModel.getImagePath())
                    //.placeholder(R.drawable.image_not_found)
                    .into(holder.attachmentImage);*/
        }

    @Override
    public int getItemCount() {
        return noteList.size();
    }

    private String getReadableDateWithTime(long date){

        String displayDate = new SimpleDateFormat("MMM dd, yyyy - h:mm a").format(new Date(date));
        return displayDate;
    }

    private Filter fRecords;
    //return the filter class object
    @Override
    public Filter getFilter() {
        if(fRecords == null) {
            fRecords=new RecordFilter();
        }
        return fRecords;
    }

    //filter class
    private class RecordFilter extends Filter {

        @Override
        protected FilterResults performFiltering(CharSequence constraint) {

            System.out.println("constraint" + constraint);
            FilterResults results = new FilterResults();
            noteList=tempNoteList;
            if (constraint == null || constraint.length() == 0) {
                //No need for filter
                results.values = noteList;
                results.count = noteList.size();
                System.out.println("noteList" + noteList.size());

            } else {
                //Need Filter
                // it matches the text  entered in the edittext and set the data in adapter list
                ArrayList<CountyModel> fRecords = new ArrayList<CountyModel>();

                for (CountyModel s: noteList) {
                    if (s.getName().toUpperCase().trim().contains(constraint.toString().toUpperCase().trim())
                            || s.getCode().contains(constraint.toString().toUpperCase().trim())
                            || s.getAbb().contains(constraint.toString().toUpperCase().trim())) {
                        fRecords.add(s);
                    }
                }
                System.out.println("fRecords" + fRecords);
                results.values = fRecords;
                results.count = fRecords.size();
            }
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint,FilterResults results) {
            //noteList.clear();
            //it set the data from filter to adapter list and refresh the recyclerview adapter
            noteList = (ArrayList<CountyModel>) results.values;
            notifyDataSetChanged();
        }
    }

}
