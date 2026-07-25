package com.yosofttech.yosofttech.myprofile;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.model.ServiceAdvertisement;

import java.util.ArrayList;


/**
 * Created by anupamchugh on 10/12/15.
 */
public class MyProfileFragment extends Fragment implements View.OnClickListener {

    private static final long SLIDER_TIMER = 2000; // change slider interval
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
    public MyProfileFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.fragment_myprofile, container, false);

        Button b = (Button) rootView.findViewById(R.id.sign_up_button);
        b.setVisibility(View.INVISIBLE);
        b.setOnClickListener(this);
        handler = new Handler();
        handler.postDelayed(runnable, 1000);
        runnable.run();
        viewPager = rootView.findViewById(R.id.view_pager_slider);


        final ArrayList<String> product = new ArrayList<String>();
        {
            FirebaseDatabase database = FirebaseDatabase.getInstance();
            DatabaseReference myRef = database.getReference("DATABASE_PATH_ADVERTISEMENT");
            myRef.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    // This method is called once with the initial value and again
                    // whenever data at this location is updated.

                    for (DataSnapshot dataSnapshot1 : dataSnapshot.getChildren()) {
                        ServiceAdvertisement value = dataSnapshot1.getValue(ServiceAdvertisement.class);
                        String name = value.getImageId();
                        product.add(name);
                    }
                    //CustomViewPagerAdapter viewPagerAdapter = new CustomViewPagerAdapter(getFragmentManager(), product);
                   //viewPager.setAdapter(viewPagerAdapter);
                }

                @Override
                public void onCancelled(DatabaseError error) {
                    // Failed to read value
                    //Log.d("f", "Failed to read user", error.toException());
                }
            });
        }

      /*  CustomViewPagerAdapter viewPagerAdapter = new CustomViewPagerAdapter(getFragmentManager());
        viewPager.setAdapter(viewPagerAdapter);*/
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
        Intent intent = new Intent(getActivity(),EditProfileActivity.class);
        //Intent intent = new Intent(DisplaySellerServiceActivity.this, ProductListActivity_1.class);
        //intent.putExtra("Message", "Order Successfully Created");
        startActivity(intent);
    }
}
