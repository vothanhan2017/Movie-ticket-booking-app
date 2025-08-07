package com.example.appcinema.admin.hoadon;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.appcinema.R;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.phim.PhimAdminFragment;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


public class ChiTietHoaDonFragment extends Fragment {
    DatabaseReference databaseReference;
    TextView ngayDatVe_txt,soDT_txt,soLuongBap_txt,soLuongNuoc_txt,soLuongVe_txt,tongGiaTien_txt,trangThai_txt;
    Button btnBack;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chi_tiet_hoa_don, container, false);

        databaseReference = FirebaseDatabase.getInstance().getReference();

        HoaDon hoaDon = new HoaDon();
        try {
            hoaDon = (HoaDon) getArguments().get("hoadon");
        }
        catch (Exception e){
            ngayDatVe_txt=view.findViewById(R.id.ngayDatVe_txt);
            soDT_txt=view.findViewById(R.id.soDT_txt);
            soLuongBap_txt=view.findViewById(R.id.soLuongBap_txt);
            soLuongNuoc_txt=view.findViewById(R.id.soLuongNuoc_txt);
            soLuongVe_txt=view.findViewById(R.id.soLuongVe_txt);
            tongGiaTien_txt=view.findViewById(R.id.tongGiaTien_txt);
            trangThai_txt=view.findViewById(R.id.trangThai_txt);
            btnBack=view.findViewById(R.id.btnBack);
        }
        if(hoaDon.getNgayDat()!=null){
            ngayDatVe_txt.setText(hoaDon.getNgayDat());
        }
        if(hoaDon.getSoDT()!=null){
            soDT_txt.setText(hoaDon.getSoDT());
        }
        if(String.valueOf(hoaDon.getSoLuongBap())!=null){
            soLuongBap_txt.setText(String.valueOf(hoaDon.getSoLuongBap()));
        }
        if(String.valueOf(hoaDon.getSoLuongNuoc())!=null){
            soLuongNuoc_txt.setText(String.valueOf(hoaDon.getSoLuongNuoc()));
        }
        if(String.valueOf(hoaDon.getSoLuongVe())!=null){
            soLuongVe_txt.setText(String.valueOf(hoaDon.getSoLuongVe()));
        }
        if(String.valueOf(hoaDon.getTongGiaTien())!=null){
            tongGiaTien_txt.setText(String.valueOf(hoaDon.getTongGiaTien()));
        }
        if(hoaDon.getTrangThai()!=null){
            trangThai_txt.setText(hoaDon.getTrangThai());
        }
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fragmentManager = getActivity().getSupportFragmentManager();

                ChiTietHoaDonFragment chiTietHoaDonFragment = new ChiTietHoaDonFragment();

                fragmentManager.beginTransaction().replace(R.id.adminMain_frame, chiTietHoaDonFragment).commit();
            }
        });
        return view;
    }
}