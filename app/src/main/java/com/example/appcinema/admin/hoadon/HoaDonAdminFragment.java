package com.example.appcinema.admin.hoadon;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.example.appcinema.LoginActivity;
import com.example.appcinema.R;
import com.example.appcinema.admin.phim.Phim;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


public class HoaDonAdminFragment extends Fragment {
    RecyclerView rvHoaDon;
    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference();
    HoaDonAdapter hoaDonAdapter;

    ImageView btnLogOut;

    DatabaseReference hoaDonref = databaseReference.child("hoadon");
    DatabaseReference khachHangRef = databaseReference.child("khachhang");


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        View view = inflater.inflate(R.layout.fragment_hoa_don_admin, container, false);

        FirebaseRecyclerOptions<HoaDon> options = new FirebaseRecyclerOptions.Builder<HoaDon>()
                .setQuery(hoaDonref.orderByChild("soDT"), HoaDon.class)
                .build();



        hoaDonAdapter = new HoaDonAdapter(options, getContext(), getActivity(), this);
        rvHoaDon=view.findViewById(R.id.rvHoaDon);
        btnLogOut = view.findViewById(R.id.btnLogOut);
        btnLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getActivity(), LoginActivity.class);
                startActivity(i);
            }
        });
        rvHoaDon.setLayoutManager(new LinearLayoutManager(getContext()));
        rvHoaDon.setAdapter(hoaDonAdapter);

        return  view;
    }

    @Override
    public void onStart() {
        super.onStart();
        hoaDonAdapter.startListening();
    }

    @Override
    public void onStop() {
        super.onStop();
        hoaDonAdapter.stopListening();
    }
}