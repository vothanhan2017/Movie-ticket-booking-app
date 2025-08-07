package com.example.appcinema.admin.phim;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.example.appcinema.R;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


public class ChiTietPhimFragment extends Fragment {
    DatabaseReference databaseReference;
    TextView nameFilm_txt,mota_txt,theLoai_txt,thoiLuong_txt,gioiHanTuoi_txt,tenDaoDien_txt,ngayChieu_txt;
    WebView vidTrailer;
    ImageView btnBack;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view =  inflater.inflate(R.layout.admin_layout_film_detail, container, false);

        // Inflate the layout for this fragment
        databaseReference = FirebaseDatabase.getInstance().getReference();
        Phim phim = new Phim();
        try{
            phim = (Phim) getArguments().get("phim");
        } catch (Exception e){}
        nameFilm_txt = view.findViewById(R.id.nameFilm_txt);
        mota_txt = view.findViewById(R.id.mota_txt);
        theLoai_txt = view.findViewById(R.id.theLoai_txt);
        thoiLuong_txt = view.findViewById(R.id.thoiLuong_txt);
        gioiHanTuoi_txt = view.findViewById(R.id.gioiHanTuoi_txt);
        tenDaoDien_txt = view.findViewById(R.id.tenDaoDien_txt);
        ngayChieu_txt = view.findViewById(R.id.ngayChieu_txt);
        vidTrailer=view.findViewById(R.id.vidTrailer);
        btnBack =view.findViewById(R.id.btnBack);

        //
        if (phim.getTenPhim() != null)
        {
            nameFilm_txt.setText(phim.getTenPhim());
        }
        if (phim.getTomTat() != null)
        {
            mota_txt.setText(phim.getTomTat());
        }
        if (phim.getTheLoai() != null)
        {
            theLoai_txt.setText(phim.getTheLoai());
        }
        if (String.valueOf(phim.getThoiLuong()) != null)
        {
            thoiLuong_txt.setText(String.valueOf(phim.getThoiLuong()));
        }
        if (String.valueOf(phim.getDoTuoi()) != null)
        {
            gioiHanTuoi_txt.setText(String.valueOf(phim.getDoTuoi()));
        }
        if (phim.getDaoDien() != null)
        {
            tenDaoDien_txt.setText(phim.getDaoDien());
        }
        if (phim.getNgayChieu() != null)
        {
            ngayChieu_txt.setText(phim.getNgayChieu());
        }
        if (phim.getTrailer() != null)
        {
            String video = phim.getTrailer();
            vidTrailer.loadData(video, "text/html", "utf-8");
            vidTrailer.getSettings().setJavaScriptEnabled(true);
            vidTrailer.setWebChromeClient(new WebChromeClient());
        }
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fragmentManager = getActivity().getSupportFragmentManager();

                PhimAdminFragment phimAdminFragment = new PhimAdminFragment();

                fragmentManager.beginTransaction().replace(R.id.adminMain_frame, phimAdminFragment).commit();
            }
        });

        return view;
    }
}