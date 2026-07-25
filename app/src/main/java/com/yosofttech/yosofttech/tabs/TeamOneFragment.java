package com.yosofttech.yosofttech.tabs;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.appcompat.widget.Toolbar;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

import com.yosofttech.yosofttech.R;


public class TeamOneFragment extends Fragment {

    public TeamOneFragment() {
        super();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_one, container, false);
        WebView mywebview = (WebView) view.findViewById(R.id.webView);
        mywebview.getSettings().setJavaScriptEnabled(true);
        mywebview.getSettings().setSupportZoom(true);
        mywebview.getSettings().setBuiltInZoomControls(true);
        mywebview.getSettings().setDisplayZoomControls(true);
        mywebview.setLayerType(View.LAYER_TYPE_SOFTWARE, null);


        mywebview.setWebChromeClient(new WebChromeClient() {

        });
        mywebview.loadUrl("https://timesofindia.indiatimes.com");


        return view;
    }

}
