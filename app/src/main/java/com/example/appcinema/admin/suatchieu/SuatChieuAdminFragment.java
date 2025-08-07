package com.example.appcinema.admin.suatchieu;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.appcinema.LoginActivity;
import com.example.appcinema.R;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.rap.Rap;
import com.example.appcinema.admin.rap.RapAdapter;
import com.example.appcinema.admin.rap.RapAdminFragment;
import com.example.appcinema.admin.rap.RapAndKey;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;


public class SuatChieuAdminFragment extends Fragment {
    RecyclerView rvSuatChieu;
    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference();
    SuatChieuAdapter suatChieuAdapter;
    DatabaseReference suatChieuRef = databaseReference.child("suatchieu");
    DatabaseReference phimRef = databaseReference.child("phim");
    DatabaseReference rapRef = databaseReference.child("rap");
    DatabaseReference phongRef = databaseReference.child("phong");

    DatabaseReference veRef = databaseReference.child("ve");
    FloatingActionButton add_Button;
    ImageView btnLogOut;

    ArrayList<String> spinnerList;

    ArrayAdapter<Phim> arrayAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_suat_chieu_admin, container, false);

        /*FirebaseRecyclerOptions<SuatChieu> options = new FirebaseRecyclerOptions.Builder<SuatChieu>()
                .setQuery(suatChieuRef, SuatChieu.class)
                .build();*/

        rvSuatChieu = view.findViewById(R.id.rvSuatChieu);
        add_Button = view.findViewById(R.id.add_Button);
        btnLogOut = view.findViewById(R.id.btnLogOut);
        spinnerList = new ArrayList<>();
        arrayAdapter = new ArrayAdapter<Phim>(getActivity(), R.layout.dialog_add_suatchieu);

        SuatChieuAdminFragment suatChieuAdminFragment = this;

        btnLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getActivity(), LoginActivity.class);
                startActivity(i);
            }
        });

        suatChieuRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<SuatChieuAndKey> suatChieuAndKeyList;
                if (snapshot.exists())
                {
                    suatChieuAndKeyList = new ArrayList<>();
                    for (DataSnapshot dataSnapshot : snapshot.getChildren())
                    {
                        suatChieuAndKeyList.add(new SuatChieuAndKey(dataSnapshot.getKey(),dataSnapshot.getValue(SuatChieu.class)));
                    }
                    suatChieuAdapter = new SuatChieuAdapter(getContext(),getActivity(),suatChieuAdminFragment,suatChieuAndKeyList);
                    rvSuatChieu.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.VERTICAL,false));
                    rvSuatChieu.setAdapter(suatChieuAdapter);
                }
                add_Button.setOnClickListener(v-> {
                    addSuatChieuDialog();
                });
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        return view;
    }
    void addSuatChieuDialog()
    {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(getActivity());
        alertDialog.setTitle("Thêm mới");
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogview = inflater.inflate(R.layout.dialog_add_suatchieu,null);
        alertDialog.setView(dialogview);

        Spinner edMaPhim = (Spinner) dialogview.findViewById(R.id.edMaPhim);
        EditText edGioBatDau = (EditText) dialogview.findViewById(R.id.edGioBatDau);
        EditText edMaPhong = (EditText) dialogview.findViewById(R.id.edMaPhong);
        EditText edMaRap = (EditText) dialogview.findViewById(R.id.edMaRap);
        EditText edNgayChieu = (EditText) dialogview.findViewById(R.id.edNgayChieu);

        alertDialog.setPositiveButton("Đồng ý", (dialog,which) -> {
            String maPhim = edMaPhim.getSelectedItem().toString();
            String gioBatDau = edGioBatDau.getText().toString();
            String maPhong = edMaPhong.getText().toString();
            String maRap = edMaRap.getText().toString();
            String ngayChieu = edNgayChieu.getText().toString();
            String key = databaseReference.push().getKey();
            databaseReference.child(key).setValue(maPhim);
            spinnerList.clear();
            arrayAdapter.notifyDataSetChanged();

            if(maPhim.isEmpty() || gioBatDau.isEmpty() || maPhong.isEmpty() || maRap.isEmpty() || ngayChieu.isEmpty())
            {
                Toast.makeText(getActivity(),"Thêm dữ liệu không hợp lệ",Toast.LENGTH_SHORT).show();
            }
            else {
                edMaPhim.setAdapter(arrayAdapter);
                suatChieuRef.orderByChild("maPhim").addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if(snapshot.exists())
                        {
                            for (DataSnapshot dataSnapshot : snapshot.getChildren())
                            {
                                spinnerList.add(dataSnapshot.getValue().toString());
                               SuatChieu suatChieu = new SuatChieu(gioBatDau,maPhim,maPhong,maRap,ngayChieu);
                               suatChieuRef.push().setValue(suatChieu).addOnSuccessListener(new OnSuccessListener<Void>() {
                                   @Override
                                   public void onSuccess(Void unused) {
                                       Toast.makeText(getActivity(),"Thêm phim thành công",Toast.LENGTH_SHORT).show();
                                       suatChieuAdapter.notifyDataSetChanged();
                                       dialog.dismiss();
                                   }
                               });
                            }
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
            }
        }
        );
        alertDialog.setNegativeButton("Hủy", (dialog,which) -> {
            dialog.dismiss();
        });
        alertDialog.create();
        alertDialog.show();
    }
}