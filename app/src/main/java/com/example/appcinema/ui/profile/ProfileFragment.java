package com.example.appcinema.ui.profile;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.appcinema.LoginActivity;
import com.example.appcinema.Profile;
import com.example.appcinema.R;
import com.example.appcinema.admin.khachhang.KhachHang;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.databinding.FragmentProfileBinding;
import com.example.appcinema.ui.notifications.NotificationsViewModel;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class ProfileFragment extends Fragment {

    TextView txtViewName;
    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference khachhangRef = mDatabase.child("khachhang");
    Button btnXemThongTin, btnLogout;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        txtViewName = view.findViewById(R.id.txtViewName);
        btnXemThongTin = view.findViewById(R.id.btnXemThongTin);
        btnLogout = view.findViewById(R.id.btnLogout);

        TaiKhoan taiKhoan;
        if (getArguments().get("taikhoan") != null) {
            taiKhoan = (TaiKhoan) getArguments().get("taikhoan");

            Query khQuery = khachhangRef.orderByChild("soDT").equalTo(taiKhoan.getSoDT());
            khQuery.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if(snapshot.exists()){
                        for(DataSnapshot dataSnapshot : snapshot.getChildren()) {
                            KhachHang khachHang = dataSnapshot.getValue(KhachHang.class);

                            txtViewName.setText(khachHang.getTenKH());
                        }
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });

            btnXemThongTin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent i = new Intent(getActivity(), Profile.class);
                    Bundle b = new Bundle();
                    b.putSerializable("taikhoan",taiKhoan);
                    i.putExtras(b);
                    startActivity(i);
                }
            });
            btnLogout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(getActivity(), "Bạn đã đăng xuất", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getActivity(), LoginActivity.class));
                }
            });
        }

        return view;

    }


}