package com.yosofttech.yosofttech.navigation;

import android.os.Bundle;

import java.util.ArrayList;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

public class CustomViewPagerAdapter extends FragmentStatePagerAdapter {

    ArrayList<String> pages = new ArrayList<>();
    public CustomViewPagerAdapter(FragmentManager fm, ArrayList pages) {
        super(fm);
        this.pages = pages;
    }

    public CustomViewPagerAdapter(FragmentManager fm) {
        super(fm);
    }
    @Override
    public Fragment getItem(int position) {
        Fragment fragment;
        if (position == 0) {
            fragment = new FragmentSliderOne();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>0) {
                bundle.putString("page0", pages.get(0));
            }
            fragment.setArguments(bundle);

        } else if (position == 1) {
            fragment = new FragmentSliderTwo();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>1) {
                bundle.putString("page1", pages.get(1));
            }
            fragment.setArguments(bundle);
        } else if (position == 2) {
            fragment = new FragmentSliderThree();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>2) {
                bundle.putString("page2", pages.get(2));
            }
            fragment.setArguments(bundle);
        } else if (position == 3) {
            fragment = new FragmentSliderFour();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>3) {
                bundle.putString("page3", pages.get(3));
            }
            fragment.setArguments(bundle);
        } else if (position == 4) {
            fragment = new FragmentSliderFive();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>4) {
                bundle.putString("page4", pages.get(4));
            }
            fragment.setArguments(bundle);
        } else if (position == 5) {
            fragment = new FragmentSlider6();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>5) {
                bundle.putString("page5", pages.get(5));
            }
            fragment.setArguments(bundle);
        } else if (position == 6) {
            fragment = new FragmentSlider7();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>6) {
                bundle.putString("page6", pages.get(6));
            }
            fragment.setArguments(bundle);}
            else if (position == 7) {
            fragment = new FragmentSlider8();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>7) {
                bundle.putString("page7", pages.get(7));
            }
            fragment.setArguments(bundle);
        }
            else if (position == 8) {
            fragment = new FragmentSlider9();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>8) {
                bundle.putString("page3", pages.get(8));
            }
            fragment.setArguments(bundle);}
            else if (position == 9) {
            fragment = new FragmentSlider10();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>9) {
                bundle.putString("page9", pages.get(9));
            }
            fragment.setArguments(bundle);}
            else if (position == 10) {
            fragment = new FragmentSlider11();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>10) {
                bundle.putString("page10", pages.get(10));
            }
            fragment.setArguments(bundle);
        } else if (position == 11) {
            fragment = new FragmentSlider12();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>11) {
                bundle.putString("page11", pages.get(11));
            }
            fragment.setArguments(bundle);}
            else if (position == 12) {
            fragment = new FragmentSlider13();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>12) {
                bundle.putString("page12", pages.get(12));
            }
            fragment.setArguments(bundle);}
            else if (position == 13) {
            fragment = new FragmentSlider14();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>13) {
                bundle.putString("page13", pages.get(13));
            }
            fragment.setArguments(bundle);}
            else if (position == 14) {
            fragment = new FragmentSlider15();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>14) {
                bundle.putString("page14", pages.get(14));
            }
            fragment.setArguments(bundle);}
            else if (position == 15) {
            fragment = new FragmentSlider16();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>15) {
                bundle.putString("page15", pages.get(15));
            }
            fragment.setArguments(bundle);}
            else if (position == 16) {
            fragment = new FragmentSlider17();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>16) {
                bundle.putString("page16", pages.get(16));
            }
            fragment.setArguments(bundle);}
            else if (position == 17) {
            fragment = new FragmentSlider18();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>17) {
                bundle.putString("page17", pages.get(17));
            }
            fragment.setArguments(bundle);}
            else if (position == 18) {
            fragment = new FragmentSlider19();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>18) {
                bundle.putString("page18", pages.get(18));
            }
            fragment.setArguments(bundle);}
        else {
            fragment = new FragmentSlider20();
            Bundle bundle = new Bundle();
            if (pages!=null && pages.size()>19) {
                bundle.putString("page19", pages.get(19));
            }
            fragment.setArguments(bundle);
        }
        return fragment;
    }
    @Override
    public int getCount() {
        // return the number of your fragments,
        // we have 3 fragments
        return 20;
    }
}
