package com.example.appcinema.admin.taikhoan;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.appcinema.R;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.Firebase;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.sql.DatabaseMetaData;

public class TaiKhoanAdminFragment extends Fragment {
    RecyclerView rvTaiKhoan;
    DatabaseReference databaseReference;
    TaiKhoanAdapter taiKhoanAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        databaseReference = FirebaseDatabase.getInstance().getReference();

        View view = inflater.inflate(R.layout.fragment_tai_khoan_admin, container, false);

        DatabaseReference taikhoanRef = databaseReference.child("taikhoan");
        FirebaseRecyclerOptions<TaiKhoan> options = new FirebaseRecyclerOptions.Builder<TaiKhoan>()
                .setQuery(taikhoanRef, TaiKhoan.class)
                .build();

        taiKhoanAdapter = new TaiKhoanAdapter(options,getContext(),getActivity(), this);
        rvTaiKhoan = view.findViewById(R.id.rvTaiKhoan);
        rvTaiKhoan.setLayoutManager(new LinearLayoutManager(getContext()));
        rvTaiKhoan.setAdapter(taiKhoanAdapter);

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        taiKhoanAdapter.startListening();
    }

    @Override
    public void onStop() {
        super.onStop();
        taiKhoanAdapter.stopListening();
    }
}