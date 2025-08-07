package com.example.appcinema.admin.rap;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.appcinema.R;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.phim.PhimAdminFragment;
import com.example.appcinema.admin.phong.Phong;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class ChiTietRapFragment extends Fragment {
    DatabaseReference databaseReference;
    TextView sdtRap_txt,emailRap_txt,gioMoCua_txt,gioDongCua_txt,quan_txt,thanhPho_txt,doanhThu_txt,soPhong_txt,soGhe_txt,soHang_txt;
    ImageView btnBack;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view =  inflater.inflate(R.layout.admin_layout_rap_detail, container, false);
        databaseReference = FirebaseDatabase.getInstance().getReference();
        Rap rap = new Rap();
        String rapKey ="";
        try{
            rap = (Rap) getArguments().get("rap");
            rapKey = getArguments().getString("rapKey");
        } catch (Exception e){}
        sdtRap_txt=view.findViewById(R.id.sdtRap_txt);
        emailRap_txt=view.findViewById(R.id.emailRap_txt);
        gioMoCua_txt=view.findViewById(R.id.gioMoCua_txt);
        gioDongCua_txt=view.findViewById(R.id.gioDongCua_txt);
        quan_txt=view.findViewById(R.id.quan_txt);
        thanhPho_txt=view.findViewById(R.id.thanhPho_txt);
        doanhThu_txt=view.findViewById(R.id.doanhThu_txt);
        soPhong_txt=view.findViewById(R.id.soPhong_txt);
        soGhe_txt=view.findViewById(R.id.soGhe_txt);
        soHang_txt=view.findViewById(R.id.soHang_txt);
        btnBack=view.findViewById(R.id.btnBack);

        if(rap.getSoDTRap() != null)
        {
            sdtRap_txt.setText(rap.getSoDTRap());
        }
        if(rap.getEmailRap() != null)
        {
            emailRap_txt.setText(rap.getEmailRap());
        }
        if(rap.getGioMoCua() != null)
        {
            gioMoCua_txt.setText(rap.getGioMoCua());
        }
        if(rap.getGioDongCua() != null)
        {
            gioDongCua_txt.setText(rap.getGioDongCua());
        }
        if(rap.getQuanRap() != null)
        {
            quan_txt.setText(rap.getQuanRap());
        }
        if(rap.getThanhPhoRap() != null)
        {
            thanhPho_txt.setText(rap.getThanhPhoRap());
        }
        if(String.valueOf(rap.getDoanhThuRap()) != null)
        {
            sdtRap_txt.setText(String.valueOf(rap.getDoanhThuRap()));
        }
        DatabaseReference phonRef = databaseReference.child("phong");
        phonRef.orderByChild("maRap").equalTo(rapKey).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                // snapshot.getChildrenCount();
                soPhong_txt.setText(snapshot.getChildrenCount() + "");
                if(snapshot.exists()){
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                        soGhe_txt.setText(dataSnapshot.getValue(Phong.class).getSoLuongGhe()+"");
                        soHang_txt.setText(dataSnapshot.getValue(Phong.class).getSoLuongHang()+"");
                        break;
                    }
                } else{
                    soGhe_txt.setText("0");
                    soHang_txt.setText("0");
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fragmentManager = getActivity().getSupportFragmentManager();

                RapAdminFragment rapAdminFragment = new RapAdminFragment();

                fragmentManager.beginTransaction().replace(R.id.adminMain_frame, rapAdminFragment).commit();
            }
        });
        return view;
    }
}