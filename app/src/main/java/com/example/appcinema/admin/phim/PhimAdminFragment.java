package com.example.appcinema.admin.phim;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.appcinema.LoginActivity;
import com.example.appcinema.R;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;


public class PhimAdminFragment extends Fragment {
    RecyclerView rvPhim;
    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference();
    PhimAdapter phimAdapter;
    DatabaseReference phimRef = databaseReference.child("phim");
    FloatingActionButton add_Button;
    ImageView btnLogOut;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_phim_admin, container, false);

        FirebaseRecyclerOptions<Phim> options = new FirebaseRecyclerOptions.Builder<Phim>()
                .setQuery(phimRef.orderByChild("tenPhim"), Phim.class)
                .build();

        phimAdapter = new PhimAdapter(options,getContext(),getActivity(), this);
        rvPhim= view.findViewById(R.id.rvPhim);
        rvPhim.setLayoutManager(new LinearLayoutManager(getContext()));
        rvPhim.setAdapter(phimAdapter);


        add_Button=view.findViewById(R.id.add_Button);
        btnLogOut=view.findViewById(R.id.btnLogOut);
        btnLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getActivity(), LoginActivity.class);
                startActivity(i);
            }
        });
        add_Button.setOnClickListener(v ->{
            addPhimDialog();
        });
        rvPhim.setLayoutManager(new LinearLayoutManager(getContext()));
        rvPhim.setAdapter(phimAdapter);

        // Inflate the layout for this fragment
        return view;
    }

    void addPhimDialog(){
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(getActivity());
        alertDialog.setTitle("Thêm mới");
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_phim,null);
        alertDialog.setView(dialogView);
        EditText edAvatar = (EditText) dialogView.findViewById(R.id.edAvatar);
        EditText edDaodien = (EditText) dialogView.findViewById(R.id.edDaodien);
        EditText edTenphim = (EditText) dialogView.findViewById(R.id.edTenphim);
        EditText edTheloai = (EditText) dialogView.findViewById(R.id.edTheloai);
        EditText edThoiluong = (EditText) dialogView.findViewById(R.id.edThoiluong);
        EditText edNgaychieu = (EditText) dialogView.findViewById(R.id.edNgaychieu);
        EditText edDotuoi = (EditText) dialogView.findViewById(R.id.edDotuoi);
        EditText edGiatien = (EditText) dialogView.findViewById(R.id.edGiatien);
        EditText edTomtat = (EditText) dialogView.findViewById(R.id.edTomtat);
        EditText edTrailer = (EditText) dialogView.findViewById(R.id.edTrailer);
        alertDialog.setPositiveButton("Đồng ý", (dialog, which) -> {
                    String avatar = edAvatar.getText().toString();
                    String daoDien = edDaodien.getText().toString();
                    String name = edTenphim.getText().toString();
                    String theLoai = edTheloai.getText().toString();
                    int thoiLuong = Integer.parseInt(edThoiluong.getText().toString());
                    String ngayChieu = edNgaychieu.getText().toString();
                    int doTuoi = Integer.parseInt(edDotuoi.getText().toString());
                    double giaTien = Double.parseDouble(edGiatien.getText().toString());
                    String tomTat = edTomtat.getText().toString();
                    String traiLer = edTrailer.getText().toString();


                    if (name.isEmpty() || avatar.isEmpty() || daoDien.isEmpty() || theLoai.isEmpty() || ngayChieu.isEmpty() || tomTat.isEmpty() || traiLer.isEmpty()) {
                        Toast.makeText(getActivity(), "Cập nhật dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        phimRef.orderByChild("tenPhim").addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if(snapshot.exists()){
                                    for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                                        Phim phim = dataSnapshot.getValue(Phim.class);
                                        if(phim.getTrailer().equals(traiLer)) {
                                            Toast.makeText(getActivity(), "Không được trùng trailer", Toast.LENGTH_SHORT).show();
                                            edTrailer.setError("Không được trùng trailer");
                                        }
                                        if(phim.getTomTat().equals(tomTat)) {
                                            Toast.makeText(getActivity(), "Không được trùng tóm tắt", Toast.LENGTH_SHORT).show();
                                            edTomtat.setError("Không được trùng tóm tắt");
                                        }
                                        if(phim.getAnhPhim().equals(avatar)){
                                            Toast.makeText(getActivity(), "Không được trùng ảnh phim", Toast.LENGTH_SHORT).show();
                                            edAvatar.setError("Không được trùng ảnh phim");
                                        }
                                    }
                                }
                                if(edTrailer.getError() == null
                                        && edTomtat.getError() == null
                                        && edAvatar.getError() == null)
                                {
                                    Phim phim = new Phim(avatar,name,theLoai,thoiLuong,daoDien,doTuoi,giaTien,ngayChieu,tomTat,traiLer);
                                    phimRef.push().setValue(phim).addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(Void unused) {
                                            Toast.makeText(getActivity(),"Thêm phim thành công",Toast.LENGTH_SHORT).show();
                                            phimAdapter.notifyDataSetChanged();
                                            dialog.dismiss();
                                        }
                                    });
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
    @Override
    public void onStart() {
        super.onStart();
        phimAdapter.startListening();
    }

    @Override
    public void onStop() {
        super.onStop();
        phimAdapter.stopListening();
    }
}