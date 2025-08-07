package com.example.appcinema.admin.khachhang;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.appcinema.R;
import com.example.appcinema.admin.rap.RapAdminFragment;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.admin.taikhoan.TaiKhoanAdminFragment;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class KhachHangAdminActivity extends AppCompatActivity {

    DatabaseReference databaseReference;
    Activity activity;

    EditText name_txt,
            phonenumber_txt,
            gender_txt,
            date_txt,
            district_txt,
            city_txt,
            accountNumber_txt,
            sodu_txt;
    ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_layout_account_detail);

        databaseReference = FirebaseDatabase.getInstance().getReference();

        String soDT = (String) getIntent().getExtras().get("soDT");

        name_txt = findViewById(R.id.name_txt);
        phonenumber_txt = findViewById(R.id.phonenumber_txt);
        gender_txt = findViewById(R.id.gender_txt);
        date_txt = findViewById(R.id.date_txt);
        district_txt = findViewById(R.id.district_txt);
        city_txt = findViewById(R.id.city_txt);
        accountNumber_txt = findViewById(R.id.accountNumber_txt);
        sodu_txt = findViewById(R.id.sodu_txt);
        btnBack=findViewById(R.id.btnBack);


        DatabaseReference khachhangRef = databaseReference.child("khachhang");

        Query query = khachhangRef.orderByChild("soDT").equalTo(soDT);

        query.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {

                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        KhachHang khachHang = dataSnapshot.getValue(KhachHang.class);
                        if (khachHang.getTenKH() != null)
                            name_txt.setText(khachHang.getTenKH());
                        if (khachHang.getSoDT() != null)
                            phonenumber_txt.setText(khachHang.getSoDT());
                        if (khachHang.isGioiTinh())
                            gender_txt.setText("Nam");
                        else
                            gender_txt.setText("Nu");
                        if (khachHang.getNgaySinh() != null)
                            date_txt.setText(khachHang.getNgaySinh());
                        if (khachHang.getQuan() != null)
                            district_txt.setText(khachHang.getQuan());
                        if (khachHang.getThanhPho() != null)
                            city_txt.setText(khachHang.getThanhPho());
                        if (khachHang.getSoTaiKhoan() != null)
                            accountNumber_txt.setText(khachHang.getSoTaiKhoan());
                        sodu_txt.setText(String.valueOf(khachHang.getSoDu()));
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.adminMain_frame, new TaiKhoanAdminFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        /*  */
    }
}