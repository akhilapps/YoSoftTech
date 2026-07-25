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
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.about.WebViewActivity;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.business.CatalogueModel;
import com.yosofttech.yosofttech.estimation.EstimationActivity;
import com.yosofttech.yosofttech.login.LoginActivity_Single_Sign_in;
import com.yosofttech.yosofttech.model.ServiceAdvertisement;
import com.yosofttech.yosofttech.model.SysConfig;
import com.yosofttech.yosofttech.navigation.CustomViewPagerAdapter;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.ButterKnife;

public class Home1Fragment extends Fragment {

    View view;
    private Activity activity;
    @BindView(R.id.note_recycler_view)
    RecyclerView recyclerView;
    private FirebaseAuth firebaseAuth;
    //Service service;
    TextView msg;
    Spinner spinner;
    ProgressDialog pd;
    List<String> folderList = new ArrayList<>();
    ClientServiceListAdapter noteListAdapter =new ClientServiceListAdapter();
    FloatingActionButton email, call, whatsApp, fab4;
    boolean flag = true;
    String societyId,filterBy=null;
    private static final long SLIDER_TIMER = 5000; // change slider interval
    private int currentPage = 0; // this will tell us the current page available on the view pager
    // please see ViewPager Listener on the onPageSelected method to see how we are updating
    // currentPage variable
    private boolean isCountDownTimerActive = false; // let the timer start if and only if it has completed previous task
    private Handler handler;
    private ViewPager viewPager;
    String societyName;
    String  whatsAppNo,mobileNo,emailAddress,emailCC;
    private static final int PERMISSIONS_REQUEST_PHONE_CALL = 100;

    private final Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (!isCountDownTimerActive) {
                automateSlider();
            }
            handler.postDelayed(runnable, 5000);
            // our runnable should keep running for every 1000 milliseconds (1 seconds)
        }
    };

    private void automateSlider() {
        isCountDownTimerActive = true;
        new CountDownTimer(SLIDER_TIMER, 5000) {
            @Override
            public void onTick(long millisUntilFinished) {
            }
            @Override
            public void onFinish() {
                int nextSlider = currentPage + 1;

                if (nextSlider == 20) {
                    nextSlider = 0; // if it's last Image, let it go to the first image
                }
                viewPager.setCurrentItem(nextSlider);
                isCountDownTimerActive = false;
            }
        }.start();
    }
    public Home1Fragment() {
    }










    @Override
    public View onCreateView (LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.home1_fragment, container, false);
         ButterKnife.bind(this,view);
        FirebaseApp.initializeApp(getActivity());
        firebaseAuth = FirebaseAuth.getInstance();
        recyclerView.setHasFixedSize(true);
        //recyclerView.setLayoutManager(new LinearLayoutManager(activity));
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false));

        SharedPreferences sharedpreferences = getContext().getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        whatsAppNo = sharedpreferences.getString("sysWhatsAppNo", null);
        mobileNo = sharedpreferences.getString("sysMobileNo", null);
        emailAddress = sharedpreferences.getString("sysEmail", null);
        emailCC = sharedpreferences.getString("sysEmailCC", null);



        if(whatsAppNo==null) {
            sysConfig();
        }


        email = (FloatingActionButton) view.findViewById(R.id.email);
        call = (FloatingActionButton) view.findViewById(R.id.call);
        whatsApp = (FloatingActionButton) view.findViewById(R.id.whatsApp);
        fab4 = (FloatingActionButton) view.findViewById(R.id.fab4);


        TextView txtServiceEstimation = (TextView) view.findViewById(R.id.txt_service_estimation);

        txtServiceEstimation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                  Intent i = new Intent(getContext(), EstimationActivity.class);
                  startActivity(i);
            }

        });

        email.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mail();
            }

        });


        email.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mail();
            }

        });

        call.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               call(mobileNo);
            }

        });

        whatsApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                chat();
            }

        });

        fab4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (flag) {
                    email.show();
                    call.show();
                    whatsApp.show();
                    email.animate().translationY(-(call.getCustomSize()+whatsApp.getCustomSize()+fab4.getCustomSize()));
                    call.animate().translationY(-(whatsApp.getCustomSize()+fab4.getCustomSize()));
                    whatsApp.animate().translationY(-(fab4.getCustomSize()));

                    fab4.setImageResource(R.mipmap.new_logo);
                    flag = false;

                }else {
                    email.hide();
                    call.hide();
                    whatsApp.hide();
                    email.animate().translationY(0);
                    call.animate().translationY(0);
                    whatsApp.animate().translationY(0);
                    fab4.setImageResource(R.mipmap.new_logo);
                    flag = true;

                }
            }
        });



        Bundle bundle = getArguments();
        societyId=bundle.getString("societyId");
        pd = new ProgressDialog(getContext());
        pd.setMessage("Loading...");
        pd.show();
        getServices();
        ads();
        handler = new Handler();
        handler.postDelayed(runnable, 5000);
        runnable.run();
        viewPager = view.findViewById(R.id.view_pager_slider);
        TextView txtFoodie = (TextView) view.findViewById(R.id.txt_foodie);
        TextView txtShop = (TextView) view.findViewById(R.id.txt_shop);
        TextView services = (TextView) view.findViewById(R.id.txt_service);
        TextView txtCatalogue = (TextView) view.findViewById(R.id.txt_catalogue);
        TextView txtSociety = (TextView) view.findViewById(R.id.txt_society);

        //TextView txtViewBySearch = (TextView) view.findViewById(R.id.txt_view_by_search);
        TextView txtCross = (TextView) view.findViewById(R.id.txt_cross);
        EditText txtViewSearchBox = (EditText) view.findViewById(R.id.txt_view_by_search_box);



        txtFoodie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               /* Intent i = new Intent(getContext(), WebViewActivity.class);
                i.putExtra("url", "https://yosofttech.com/products_offers.html");
                startActivity(i);*/
            }
        });

        txtShop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getContext(), WebViewActivity.class);
                i.putExtra("url", "https://yosofttech.com/products_offers.html");
                startActivity(i);
            }
        });

        services.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getContext(), WebViewActivity.class);
                i.putExtra("url", "https://yosofttech.com/services.html");
                startActivity(i);
            }
        });

        txtCatalogue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getContext(), WebViewActivity.class);
                i.putExtra("url", "https://yosofttech.com/about.html");
                startActivity(i);
            }
        });

        txtSociety.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getContext(), WebViewActivity.class);
                i.putExtra("url", "https://yosofttech.com/hire.html");
                startActivity(i);
            }
        });







        txtViewSearchBox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //txtCross.setVisibility(View.VISIBLE);
               // getServices();
            }
        });

        //txtViewSearchBox.setHint("Shop Name");
        txtViewSearchBox.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count,             int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(s.length()==0) {
                    txtCross.setVisibility(View.GONE);
                } else {
                    txtCross.setVisibility(View.VISIBLE);
                }
                noteListAdapter.getFilter().filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });


        txtCross.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtCross.setVisibility(View.GONE);
                txtViewSearchBox.setText("");
                pd = new ProgressDialog(getContext());
                pd.setMessage("Loading...");
                pd.show();
                //getServices();
            }
        });

        /*FloatingActionButton changeLocation = (FloatingActionButton) view.findViewById(R.id.change_location);
        changeLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });*/

        /*recyclerView.addOnItemTouchListener(
                new RecyclerItemClickListener(view.getContext(), new RecyclerItemClickListener.OnItemClickListener() {
                    @Override
                    public void onItemClick(View view, int position) {
                        //Toast.makeText(getApplicationContext(), "ServiceProduct Clicked" + position, Toast.LENGTH_LONG).show();

                        //Order service = order.get(position);
                        //Glide.with(getApplicationContext()).load(uploads.get(position).getUrl()).into(R.id.imageView);
                        *//*Intent intent = new Intent(view.getContext(), OrderSummeryActivity.class);
                        intent.putExtra("order",  orders.get(position));
                        startActivity(intent);*//*
                        //finish();
                        // TODO Handle item click
                    }
                })
        );*/
        // now it's time to think about our sliders
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }
            @Override
            public void onPageSelected(int position) {
                if (position == 0) {
                    currentPage = 0;
                } else if (position == 1) {
                    currentPage = 1;
                } else if (position == 2) {
                    currentPage = 2;
                } else if (position == 3) {
                    currentPage = 3;
                } else if (position == 4) {
                    currentPage = 4;
                } else if (position == 5) {
                    currentPage = 5;
                } else if (position == 6) {
                    currentPage = 6;
                } else if (position == 7) {
                    currentPage = 7;
                } else if (position == 8) {
                    currentPage = 8;
                } else if (position == 9) {
                    currentPage = 9;
                } else if (position == 10) {
                    currentPage = 10;
                } else if (position == 11) {
                    currentPage = 11;
                } else if (position == 12) {
                    currentPage = 12;}
                else if (position == 13) {
                    currentPage = 13;
                } else if (position == 14) {
                    currentPage = 14;
                } else if (position == 15) {
                    currentPage = 15;
                } else if (position == 16) {
                    currentPage = 16;
                } else if (position == 17) {
                    currentPage = 17;
                } else if (position == 18) {
                    currentPage = 18;
                } else if (position == 19) {
                    currentPage = 19;
                } else {
                    currentPage = 20;
                }
            }
            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });


        return view;
    }

    private void getServices() {
        ArrayList<CatalogueModel> services = new ArrayList<>();
        DatabaseReference reference = FirebaseDatabase.getInstance().getReference();
        Query query = reference.child(Constants.DATABASE_PATH_PRODUCT);
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                services.clear();
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                for(DataSnapshot dataSnapshot1 :dataSnapshot.getChildren()) {
                    CatalogueModel service = dataSnapshot1.getValue(CatalogueModel.class);
                        services.add(service);
                }
                Collections.reverse(services);
                Collections.sort(services, new DisplayFilter());
                noteListAdapter = new ClientServiceListAdapter(services, getActivity(),pd);
                recyclerView.setAdapter(noteListAdapter);
            }
            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.e("dd", "Failed to read user", error.toException());
            }
        });
        pd.hide();
    }
    @Override
    public void onPause() {

        super.onPause();
    }

    @Override
    public void onResume() {
        super.onResume();

    }

    @Override
    public void onDestroy() {

        super.onDestroy();
    }


    private void ads() {
        final ArrayList<String> product = new ArrayList<String>();
        final ArrayList<ServiceAdvertisement> serviceAdvertisements = new ArrayList<ServiceAdvertisement>();
        DatabaseReference database = FirebaseDatabase.getInstance().getReference();;
        Query query = database.child(Constants.DATABASE_PATH_ADVERTISEMENT).orderByChild("societyId").equalTo(societyId);
        query.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    // This method is called once with the initial value and again
                    // whenever data at this location is updated.
                    for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                        ServiceAdvertisement value = dataSnapshot1.getValue(ServiceAdvertisement.class);
                        serviceAdvertisements.add(value);
                    }
                    //Collections.sort(serviceAdvertisements, new AdsFilter());

                    for (ServiceAdvertisement serviceAdvertisement : serviceAdvertisements) {
                        product.add(serviceAdvertisement.getImageId());
                    }
                    if(getFragmentManager()!=null) {
                        CustomViewPagerAdapter viewPagerAdapter = new CustomViewPagerAdapter(getFragmentManager(), product);
                        if (viewPager != null) {
                            viewPager.setAdapter(viewPagerAdapter);
                        }
                    }
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    // Failed to read value
                    //Log.d("f", "Failed to read user", error.toException());
                }
            });
    }

    private void call(String mobileNo) {
        // Check the SDK version and whether the permission is already granted or not.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && getContext().checkSelfPermission(Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions((Activity)getContext(),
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
            intent.setData(Uri.parse("tel:" + mobileNo));
            getContext().startActivity(intent);
        }
    }


    private void sysConfig() {
        DatabaseReference database = FirebaseDatabase.getInstance().getReference();;
        Query query = database.child(Constants.DATABASE_PATH_SYS_CONFIG);
        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                // This method is called once with the initial value and again
                // whenever data at this location is updated.
                for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                    SysConfig value = dataSnapshot1.getValue(SysConfig.class);
                    SharedPreferences sharedpreferences = getContext().getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedpreferences.edit();
                    editor.putString("sysWhatsAppNo", value.getWhatsAppNo());
                    editor.putString("sysMobileNo", value.getMobileNo());
                    editor.putString("sysEmail", value.getEmail());
                    editor.putString("sysEmailCC", value.getEmailCC());
                    editor.commit();
                }
                //Collections.sort(serviceAdvertisements, new AdsFilter());
            }

            @Override
            public void onCancelled(DatabaseError error) {
                // Failed to read value
                //Log.d("f", "Failed to read user", error.toException());
            }
        });
    }

    private void chat() {
        SharedPreferences sharedpreferences = getContext().getSharedPreferences(LoginActivity_Single_Sign_in.MyPREFERENCES, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedpreferences.edit();
        // editor.
        String whatsAppNo = sharedpreferences.getString("whatsAppNo", null);
        PackageManager packageManager = getContext().getPackageManager();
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
                getContext().startActivity(i);
            }
        } catch (Exception e) {
            Toast.makeText(getContext(), "Whats app not installed", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }

    }


    private boolean isAppInstalled(String packageName) {
        PackageManager pm = getContext().getPackageManager();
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

private void mail() {
    Log.i("Send email", "");
    String[] TO = {emailAddress};
    String[] CC = {emailCC};
    Intent emailIntent = new Intent(Intent.ACTION_SEND);

    emailIntent.setData(Uri.parse("mailto:"));
    emailIntent.setType("text/plain");
    emailIntent.putExtra(Intent.EXTRA_EMAIL, TO);
    emailIntent.putExtra(Intent.EXTRA_CC, CC);
    //emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Your subject");
    //emailIntent.putExtra(Intent.EXTRA_TEXT, "Email message goes here");

    try {
        startActivity(Intent.createChooser(emailIntent, "Send mail..."));
        Log.i("Finished send email...", "");
    } catch (android.content.ActivityNotFoundException ex) {
        Toast.makeText(getActivity(), "There is no email client installed.", Toast.LENGTH_SHORT).show();
    }


}
}