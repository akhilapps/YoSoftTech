package com.yosofttech.yosofttech.navigation;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.bumptech.glide.Glide;
import com.yosofttech.yosofttech.R;
import com.yosofttech.yosofttech.home1.ImageModel;
import com.yosofttech.yosofttech.home1.ShowFullImagesActivity;
import com.yosofttech.yosofttech.news.BreakingNewsWebViewActivity;


public class FragmentSlider19 extends Fragment implements View.OnClickListener {
// make sure you import android.support.v4.app.Fragment

        String url;
        String page;
        @Nullable
        @Override
        public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
                View view = inflater.inflate(R.layout.fragment_slider_one_layout, container, false);
                ImageView iv = view.findViewById(R.id.Image1);
                iv.setOnClickListener(this);
                page = getArguments().getString("page18");
                if (page!=null && page.length()>0) {
                        Glide.with(getActivity()).load(page).into((ImageView) view.findViewById(R.id.Image1));
                } else {
                        page="https://firebasestorage.googleapis.com/v0/b/yosofttech-yomeal.appspot.com/o/ADVERTISEMENT_ADMIN%2FCapture.PNG?alt=media&token=74e6920d-571c-47c1-96e1-ce7414b85cdf";
                        url = getArguments().getString("url18");
                        Glide.with(getActivity()).load(page).into((ImageView) view.findViewById(R.id.Image1));
                        iv.setOnClickListener(this);
                }
                return view;

        }
        @Override
        public void onClick(View v) {
                ImageModel imageModel = new ImageModel();
                imageModel.setImageUrl(page);
                imageModel.setName("");
                Intent intent = new Intent(getContext(), ShowFullImagesActivity.class);
                intent.putExtra("imageModel", imageModel);
                intent.putExtra("url", page);
                getContext().startActivity(intent);
        }
}