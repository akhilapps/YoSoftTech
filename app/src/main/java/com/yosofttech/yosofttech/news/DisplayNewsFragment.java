package com.yosofttech.yosofttech.news;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;


import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.app.Constants;
import com.yosofttech.yosofttech.model.ServiceAdvertisement;
import com.yosofttech.yosofttech.navigation.CustomViewPagerAdapter;

import java.util.ArrayList;
import java.util.Collections;



public class DisplayNewsFragment extends Fragment implements View.OnClickListener {

    private FirebaseAuth auth;
    private static final long SLIDER_TIMER = 10000; // change slider interval
    private int currentPage = 0; // this will tell us the current page available on the view pager
    // please see ViewPager Listener on the onPageSelected method to see how we are updating
    // currentPage variable
    private boolean isCountDownTimerActive = false; // let the timer start if and only if it has completed previous task
    private Handler handler;
    private ViewPager viewPager;
    private final Runnable runnable = new Runnable() {
        @Override
        public void run() {
            if (!isCountDownTimerActive) {
                automateSlider();
            }
            handler.postDelayed(runnable, 1000);
            // our runnable should keep running for every 1000 milliseconds (1 seconds)
        }
    };

    private void automateSlider() {
        isCountDownTimerActive = true;
        new CountDownTimer(SLIDER_TIMER, 1000) {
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

    public DisplayNewsFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.fragment_display_service, container, false);
        /*Button b = (Button) rootView.findViewById(R.id.sign_up_button);
        b.setVisibility(View.INVISIBLE);
        b.setOnClickListener(this);*/


        handler = new Handler();
        handler.postDelayed(runnable, 1000);
        runnable.run();
        viewPager = rootView.findViewById(R.id.view_pager_slider);

        //pages.add("https://firebasestorage.googleapis.com/v0/b/xrbian-29b96.appspot.com/o/yobachelor%2Fad%2FAdvertisement.JPG?alt=media&token=f0db7574-9fc5-4b4b-a6c0-858a13f405d7");
        //pages = getAddList();

        final ArrayList<ServiceAdvertisement> serviceAdvertisements = new ArrayList<ServiceAdvertisement>();
        {
            FirebaseDatabase database = FirebaseDatabase.getInstance();
            DatabaseReference myRef = database.getReference(Constants.DATABASE_PATH_INDIA_BREAKING_NEWS);
            myRef.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    // This method is called once with the initial value and again
                    // whenever data at this location is updated.

                    for(DataSnapshot dataSnapshot1 :dataSnapshot.getChildren()){
                        ServiceAdvertisement value = dataSnapshot1.getValue(ServiceAdvertisement.class);
                        serviceAdvertisements.add(value);
                    }
                    Collections.reverse(serviceAdvertisements);
                    CustomViewPagerAdapter viewPagerAdapter = new CustomViewPagerAdapter(getFragmentManager(),serviceAdvertisements);
                    viewPager.setAdapter(viewPagerAdapter);
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    // Failed to read value
                    //Log.d("f", "Failed to read user", error.toException());
                }
            });
        }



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




        return rootView;
    }
    @Override
    public void onClick(View v) {
        //Intent intent = new Intent(getActivity(),FoodServiceListActivity.class);
        //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
        //intent.putExtra("Message", "Order Successfully Created");
        //startActivity(intent);
    }

    public ArrayList getAddList() {
        final ArrayList<String> product = new ArrayList<String>();
        {
            FirebaseDatabase database = FirebaseDatabase.getInstance();
            DatabaseReference myRef = database.getReference(Constants.DATABASE_PATH_INDIA_BREAKING_NEWS);
            myRef.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    // This method is called once with the initial value and again
                    // whenever data at this location is updated.

                    for(DataSnapshot dataSnapshot1 :dataSnapshot.getChildren()){
                        ServiceAdvertisement value = dataSnapshot1.getValue(ServiceAdvertisement.class);
                        String name = value.getImageId();
                        product.add(name);
                    }
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    // Failed to read value
                    //Log.d("f", "Failed to read user", error.toException());
                }
            });
        }


        return product;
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
}
