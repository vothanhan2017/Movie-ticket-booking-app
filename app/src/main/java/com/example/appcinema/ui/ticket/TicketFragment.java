package com.example.appcinema.ui.ticket;

import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.appcinema.Profile;
import com.example.appcinema.R;
import com.example.appcinema.admin.khachhang.KhachHang;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.databinding.FragmentTicketBinding;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class TicketFragment extends Fragment {

   /* private FragmentTicketBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        TicketViewModel notificationsViewModel =
                new ViewModelProvider(this).get(TicketViewModel.class);

        binding = FragmentTicketBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        //final TextView textView = binding.textNotifications;
        //notificationsViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }*/

    TextView txtViewName;
    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference khachhangRef = mDatabase.child("khachhang");
    Button btnXemThongTin;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        txtViewName = view.findViewById(R.id.txtViewName);
        btnXemThongTin = view.findViewById(R.id.btnXemThongTin);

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
        }

        return view;

    }


}