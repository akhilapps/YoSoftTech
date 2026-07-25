package com.yosofttech.yosofttech.home1;

import android.Manifest;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.business.CatalogueModel;
import com.yosofttech.yosofttech.business.ViewDetailsCatalogueActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;


import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;


public class ClientServiceListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder>  implements Filterable {

    private List<CatalogueModel> noteList;
    private List<CatalogueModel> tempNoteList;
    private Context context;
    private String role;
    View rowView;
    String rating;
    private Activity activity;
    private FirebaseAuth firebaseAuth;
    @BindView(R.id.note_recycler_view)
    RecyclerView recyclerView;
    ProgressDialog pd;
    ClickableSpan clickableSpan;
    int TYPE_FOOD=1;
    int TYPE_SHOP=2;
    int TYPE_SERVICES=3;
    int TYPE_CATALOGUE=4;
    int TYPE_LAST=0;

    private static final int PERMISSIONS_REQUEST_PHONE_CALL = 100;

    public ClientServiceListAdapter(List<CatalogueModel> notes, Context context, ProgressDialog pd){
       this.noteList = notes;
        this.tempNoteList = notes;
        this.context = context;
        this.role = role;
        this.pd =pd;
    }

    public ClientServiceListAdapter(){

    }


    public class ClientFoodViewHolder extends RecyclerView.ViewHolder  {
        @BindView(R.id.image_view_attachment)
        ImageView menuAttachmentImage;
        @BindView(R.id.txt_shop_name)
        TextView serviceName;
        @BindView(R.id.no_of_users)
        TextView users;
        @BindView(R.id.txt_shop_sort_details)
        TextView serviceShortDetails;


        @BindView(R.id.txt_call)
        TextView call;

        @BindView(R.id.txt_chat)
        TextView chat;

        @BindView(R.id.txt_product_category)
        TextView productCategory;

        @BindView(R.id.txt_view_offer_price)
        TextView offerPrice;

        @BindView(R.id.txt_view_more)
        TextView more;



        //@BindView(R.id.txt_view_menu)
        //TextView viewMenu;

        @BindView(R.id.txt_online)
        TextView online;

        @BindView(R.id.linear_layout_content_online)
        LinearLayout onlineMode;

        @BindView(R.id.layout_topPanel)
        LinearLayout layoutTopPanel;



        @BindView(R.id.txt_insta)
        TextView insta;

        @BindView(R.id.txt_catalogue)
        TextView catalogue;



        @BindView(R.id.txt_delivery)
        TextView delivery;

        @BindView(R.id.txt_view_menu_images)
        TextView menuImages;

        @BindView(R.id.txt_lastUpdateDateTime)
        TextView lastUpdateDateTime;

        @BindView(R.id.txt_image_click)
        TextView txtImageClick;

        @BindView(R.id.txt_delivery_charge)
        TextView deliveryCharge;

        @BindView(R.id.txt_product_name)
        TextView productName;




        public ClientFoodViewHolder(View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }

    public class ClientShopViewHolder extends RecyclerView.ViewHolder  {
        @BindView(R.id.image_view_attachment)
        ImageView menuAttachmentImage;

        @BindView(R.id.no_of_users)
        TextView users;
        @BindView(R.id.txt_shop_sort_details)
        TextView productDetails;


        @BindView(R.id.txt_call)
        TextView call;

        @BindView(R.id.txt_chat)
        TextView chat;

        @BindView(R.id.txt_view_price)
        TextView price;

        @BindView(R.id.txt_view_offer_price)
        TextView offerPrice;

        @BindView(R.id.txt_view_more)
        TextView more;



        //@BindView(R.id.txt_view_menu)
        //TextView viewMenu;

        @BindView(R.id.txt_online)
        TextView online;

        @BindView(R.id.linear_layout_content_online)
        LinearLayout onlineMode;

        @BindView(R.id.layout_topPanel)
        LinearLayout layoutTopPanel;



        @BindView(R.id.txt_insta)
        TextView insta;

        @BindView(R.id.txt_catalogue)
        TextView catalogue;



        @BindView(R.id.txt_delivery)
        TextView delivery;

        @BindView(R.id.txt_view_menu_images)
        TextView menuImages;

        @BindView(R.id.txt_lastUpdateDateTime)
        TextView lastUpdateDateTime;

        @BindView(R.id.txt_image_click)
        TextView txtImageClick;

        @BindView(R.id.txt_delivery_charge)
        TextView deliveryCharge;


        public ClientShopViewHolder(View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }


    public class ClientServicesViewHolder extends RecyclerView.ViewHolder  {
        @BindView(R.id.image_view_attachment)
        ImageView menuAttachmentImage;
        @BindView(R.id.no_of_users)
        TextView users;
        @BindView(R.id.txt_shop_sort_details)
        TextView productDetails;


        @BindView(R.id.txt_call)
        TextView call;

        @BindView(R.id.txt_chat)
        TextView chat;

        @BindView(R.id.txt_product_category)
        TextView productCategory;

        @BindView(R.id.txt_view_offer_price)
        TextView offerPrice;

        @BindView(R.id.txt_view_more)
        TextView more;

        @BindView(R.id.simpleSwitch1)
        Switch simpleSwitch1;


        //@BindView(R.id.txt_view_menu)
        //TextView viewMenu;

        @BindView(R.id.txt_online)
        TextView online;

        @BindView(R.id.linear_layout_content_online)
        LinearLayout onlineMode;

        @BindView(R.id.layout_topPanel)
        LinearLayout layoutTopPanel;



        @BindView(R.id.txt_insta)
        TextView insta;

        @BindView(R.id.txt_catalogue)
        TextView catalogue;



        @BindView(R.id.txt_delivery)
        TextView delivery;

        @BindView(R.id.txt_view_menu_images)
        TextView menuImages;

        @BindView(R.id.txt_lastUpdateDateTime)
        TextView lastUpdateDateTime;

        @BindView(R.id.txt_image_click)
        TextView txtImageClick;

        @BindView(R.id.txt_delivery_charge)
        TextView deliveryCharge;




        public ClientServicesViewHolder(View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }


    public class ClientCatalogueViewHolder extends RecyclerView.ViewHolder  {
        @BindView(R.id.image_view_attachment)
        ImageView menuAttachmentImage;

        @BindView(R.id.no_of_users)
        TextView users;
        @BindView(R.id.txt_shop_sort_details)
        TextView productDetails;


        @BindView(R.id.txt_call)
        TextView call;

        @BindView(R.id.txt_chat)
        TextView chat;

        @BindView(R.id.txt_view_price)
        TextView price;

        @BindView(R.id.txt_view_offer_price)
        TextView offerPrice;

        @BindView(R.id.txt_view_more)
        TextView more;




        //@BindView(R.id.txt_view_menu)
        //TextView viewMenu;

        @BindView(R.id.txt_online)
        TextView online;

        @BindView(R.id.linear_layout_content_online)
        LinearLayout onlineMode;

        @BindView(R.id.layout_topPanel)
        LinearLayout layoutTopPanel;



        @BindView(R.id.txt_insta)
        TextView insta;

        @BindView(R.id.txt_catalogue)
        TextView catalogue;



        @BindView(R.id.txt_delivery)
        TextView delivery;

        @BindView(R.id.txt_view_menu_images)
        TextView menuImages;

        @BindView(R.id.txt_lastUpdateDateTime)
        TextView lastUpdateDateTime;

        @BindView(R.id.txt_image_click)
        TextView txtImageClick;

        @BindView(R.id.txt_delivery_charge)
        TextView deliveryCharge;





        public ClientCatalogueViewHolder(View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }





    public class EmptyViewHolder extends RecyclerView.ViewHolder  {
        @BindView(R.id.image_view_attachment)
        ImageView emptyImage;
       /* @BindView(R.id.txt_view_all)
        TextView viewAll;*/

        public EmptyViewHolder(View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
            rowView = LayoutInflater.from(context).inflate(R.layout.product_service_row_list, parent, false);
            return new ClientFoodViewHolder(rowView);

    }



   /* @Override
    public ClientMenuViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
         rowView = LayoutInflater.from(parent.getContext()).inflate(R.layout.home_service_row_list, parent, false);

            LinearLayout linearLayout =  rowView.findViewById(R.id.linear_layout_content_online);
            //linearLayout.setVisibility(View.GONE);
         ClientMenuViewHolder itemViewHolder = new ClientMenuViewHolder(rowView);

         clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(View textView) {
            }
            @Override
            public void updateDrawState(TextPaint ds) {
                super.updateDrawState(ds);

            }
        };





        return itemViewHolder;
    }*/

    @Override
    public int getItemViewType(int position) {
        if ("FOOD".equalsIgnoreCase(noteList.get(position).getServiceCategory())) {
            return TYPE_FOOD;
        } else if ("SHOP".equalsIgnoreCase(noteList.get(position).getServiceCategory())) {
            return TYPE_SHOP;
        } else if ("SERVICE".equalsIgnoreCase(noteList.get(position).getServiceCategory())) {
            return TYPE_SERVICES;
        } else if ("CATALOGUE".equalsIgnoreCase(noteList.get(position).getServiceCategory())) {
            return TYPE_CATALOGUE;
        } else {
            return TYPE_LAST;
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {


            ClientFoodViewHolder holder = (ClientFoodViewHolder) viewHolder;
            CatalogueModel catalogueModel = noteList.get(position);
            holder.serviceName.setText(catalogueModel.getName());
            holder.productName.setText(catalogueModel.getName());
            holder.productCategory.setText(catalogueModel.getServiceCategory());
            if (!TextUtils.isEmpty(catalogueModel.getCatalogueText())) {
                holder.serviceShortDetails.setText(catalogueModel.getCatalogueText());
            } else {
                holder.serviceShortDetails.setText(catalogueModel.getCatalogueText());
            }
            Glide.with(context)
                    .load(catalogueModel.getCatalogueImage())
                    .placeholder(R.mipmap.new_logo)
                    .into(holder.menuAttachmentImage);

            holder.menuAttachmentImage.setOnClickListener(view -> {

                ImageModel imageModel = new ImageModel();
                imageModel.setImageUrl(catalogueModel.getCatalogueImage());
                imageModel.setName(catalogueModel.getServiceName());
                Intent intent = new Intent(context, ShowFullImagesActivity.class);
                intent.putExtra("imageModel", imageModel);
                intent.putExtra("url", catalogueModel.getCatalogueImage());
                context.startActivity(intent);
            });
            holder.more.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(context, ViewDetailsCatalogueActivity.class);
                    intent.putExtra("catalogueModel", catalogueModel);
                    context.startActivity(intent);
                }
            });
        }


    @Override
    public int getItemCount() {
        return noteList.size();
    }

    private String getReadableDateWithTime(long date){

        String displayDate = new SimpleDateFormat("MMM dd, yyyy - h:mm a").format(new Date(date));
        return displayDate;
    }

    private void chat() {
        SharedPreferences sharedpreferences = context.getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        String whatsAppNo = sharedpreferences.getString("whatsAppNo", null);
        PackageManager packageManager = context.getPackageManager();
        Intent i = new Intent(Intent.ACTION_VIEW);
        try {
            String url = "https://api.whatsapp.com/send?phone=+91" + whatsAppNo + "&text=" + URLEncoder.encode("", "UTF-8");
            if (isAppInstalled("com.whatsapp")) {
                i.setPackage("com.whatsapp");
            } else {
                i.setPackage("com.whatsapp.w4b");
            }
            i.setData(Uri.parse(url));
            if (i.resolveActivity(packageManager) != null) {
                context.startActivity(i);
            }
        } catch (Exception e) {
            Toast.makeText(context, "Whats app not installed", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }

    }

    private void call(String mobile) {
        // Check the SDK version and whether the permission is already granted or not.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && context.checkSelfPermission(Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions((Activity)context,
                    new String[]{Manifest.permission.CALL_PHONE},
                    PERMISSIONS_REQUEST_PHONE_CALL);
            //context.requestPermissions(new String[]{Manifest.permission.CALL_PHONE}, PERMISSIONS_REQUEST_PHONE_CALL);
        } else {
            //Open call function
            /*String serviceName = Context.TELEPHONY_SERVICE;
            TelephonyManager m_telephonyManager = (TelephonyManager) context.getSystemService(serviceName);
            String IMEI,IMSI;
            IMEI = m_telephonyManager.getDeviceId();
            IMSI = m_telephonyManager.getSubscriberId();*/

            Intent intent = new Intent(Intent.ACTION_CALL);
            intent.setData(Uri.parse("tel:" + mobile));
            context.startActivity(intent);
        }
    }


    private boolean isAppInstalled(String packageName) {
        PackageManager pm = context.getPackageManager();
        boolean app_installed;
        try {
            pm.getPackageInfo(packageName, PackageManager.GET_ACTIVITIES);
            app_installed = true;
        }
        catch (PackageManager.NameNotFoundException e) {
            app_installed = false;
        }
        return app_installed;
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
                ArrayList<CatalogueModel> fRecords = new ArrayList<CatalogueModel>();
                System.out.println("noteList" + noteList);
                System.out.println("noteList" + noteList.size());
                for (CatalogueModel s: noteList) {
                    if (!TextUtils.isEmpty(s.getCatalogueText()) && s.getCatalogueText().toUpperCase().contains(constraint.toString().toUpperCase().trim())) {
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
            noteList = (ArrayList<CatalogueModel>) results.values;
            notifyDataSetChanged();
        }
    }
}

