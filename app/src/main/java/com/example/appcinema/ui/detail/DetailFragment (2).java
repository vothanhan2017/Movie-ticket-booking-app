package com.example.appcinema.ui.detail;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import com.example.appcinema.R;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.phim.PhimAndKey;


public class DetailFragment extends Fragment {
    WebView trailer;
    TextView txtMoTa,txtNgayChieu,txtThoiLuong,txtTacGia,txtTheLoai;
    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        trailer=view.findViewById(R.id.trailer);
        txtMoTa=view.findViewById(R.id.txtMoTa);
        txtNgayChieu=view.findViewById(R.id.txtNgayChieu);
        txtThoiLuong=view.findViewById(R.id.txtThoiLuong);
        txtTacGia=view.findViewById(R.id.txtTacGia);
        txtTheLoai=view.findViewById(R.id.txtTheLoai);

        PhimAndKey phimAndKey = new PhimAndKey();
        try{
            phimAndKey = (PhimAndKey) getArguments().get("phimAndKey");
            Phim phim = phimAndKey.getPhim();
            String key = phimAndKey.getKey();

            String video= phim.getTrailer();
            trailer.loadData(video, "text/html", "utf-8");
            trailer.getSettings().setJavaScriptEnabled(true);
            trailer.setWebChromeClient(new WebChromeClient());
            trailer.setWebViewClient(new WebViewClient() {
                @Override
                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                    // Lấy kích thước của WebView
                    int webViewWidth = view.getWidth();
                    int webViewHeight = view.getHeight();

                    // Tạo mã JavaScript để chỉnh kích thước video
                    StringBuilder javascript = new StringBuilder();
                    javascript.append("var video = document.querySelector('video');");
                    javascript.append("video.style.width = '" + webViewWidth + "px';");
                    javascript.append("video.style.height = '" + webViewHeight + "px';");

                    // Thực thi mã JavaScript trong WebView
                    view.evaluateJavascript(javascript.toString(), null);

                    return super.shouldOverrideUrlLoading(view, request);
                }
            });

            txtMoTa.setText(phim.getTomTat());
            txtNgayChieu.setText(phim.getNgayChieu());
            txtThoiLuong.setText(phim.getThoiLuong()+" phút");
            txtTacGia.setText(phim.getDaoDien());
            txtTheLoai.setText(phim.getTheLoai());
        }
        catch (Exception e){}

        return view;

    }
}