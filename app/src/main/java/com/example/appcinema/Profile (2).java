package com.example.appcinema;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.appcinema.admin.khachhang.KhachHang;
import com.example.appcinema.admin.khachhang.KhachHangAndKey;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.admin.taikhoan.TaiKhoanAdapter;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.orhanobut.dialogplus.DialogPlus;
import com.orhanobut.dialogplus.ViewHolder;

import java.util.HashMap;
import java.util.Map;

public class Profile extends AppCompatActivity {
    TextView tvDelete, tvDoiMatKhau;
    Toolbar toolbar;
    EditText edtTen, edtQuan, edtKhuVuc, edtNgaySinh, edtSoDT;
    Button btnSuaThongTin;
    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference khachhangRef = mDatabase.child("khachhang");
    DatabaseReference taikhoanRef = mDatabase.child("taikho an");
    TaiKhoan taiKhoan;
    KhachHang khachHang;
    String keyKhachHang;
    TaiKhoanAdapter taiKhoanAdapter;

    @SuppressLint("RestrictedApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        edtTen = findViewById(R.id.edtTen);
        edtQuan = findViewById(R.id.edtQuan);
        edtKhuVuc = findViewById(R.id.edtKhuVuc);
        edtNgaySinh = findViewById(R.id.edtNgaySinh);
        edtSoDT = findViewById(R.id.edtSoDT);
        btnSuaThongTin = findViewById(R.id.btnSuaThongTin);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Quay về");


        try {
            taiKhoan = (TaiKhoan) getIntent().getExtras().get("taikhoan");


            khachhangRef.orderByChild("soDT").equalTo(taiKhoan.getSoDT())
                    .addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.exists()) {
                                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                    KhachHangAndKey khachHangAndKey = new KhachHangAndKey();
                                    khachHangAndKey.setKhachHang(dataSnapshot.getValue(KhachHang.class));
                                    khachHangAndKey.setKey(dataSnapshot.getKey());

                                    khachHang = khachHangAndKey.getKhachHang();
                                    keyKhachHang = khachHangAndKey.getKey();

                                    edtTen.setText(khachHang.getTenKH());
                                    edtSoDT.setText(khachHang.getSoDT());
                                    edtSoDT.setEnabled(false);
                                    edtNgaySinh.setText(khachHang.getNgaySinh());
                                    edtKhuVuc.setText(khachHang.getThanhPho());
                                    edtQuan.setText(khachHang.getQuan());

                                    btnSuaThongTin.setOnClickListener(new View.OnClickListener() {
                                        @Override
                                        public void onClick(View v) {
                                            KhachHang newKhachHang = new KhachHang(
                                                    edtTen.getText().toString()+"",
                                                    edtSoDT.getText().toString()+"",
                                                    khachHang.isGioiTinh(),
                                                    edtNgaySinh.getText().toString()+"",
                                                    khachHang.getSoTaiKhoan(),
                                                    khachHang.getSoDu(),
                                                    edtKhuVuc.getText().toString()+"",
                                                    edtQuan.getText().toString()+""
                                            );
                                            khachhangRef.child(keyKhachHang).setValue(newKhachHang)
                                                    .addOnSuccessListener(new OnSuccessListener<Void>() {
                                                        @Override
                                                        public void onSuccess(Void unused) {
                                                            Toast.makeText(Profile.this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
                                                        }
                                                    });;
                                        }
                                    });
                                }
                            }
                            else{

                                edtSoDT.setText(taiKhoan.getSoDT());
                                edtSoDT.setEnabled(false);

                                btnSuaThongTin.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        KhachHang newKhachHang = new KhachHang(
                                                edtTen.getText().toString()+"",
                                                taiKhoan.getSoDT(),
                                                false,
                                                edtNgaySinh.getText().toString()+"",
                                                "",
                                                0,
                                                edtKhuVuc.getText().toString()+"",
                                                edtQuan.getText().toString()+""
                                        );
                                        khachhangRef.push().setValue(newKhachHang)
                                                .addOnSuccessListener(new OnSuccessListener<Void>() {
                                                    @Override
                                                    public void onSuccess(Void unused) {
                                                        Toast.makeText(Profile.this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
                                                    }
                                                });
                                    }
                                });
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });


        } catch (Exception e){}

        tvDelete = findViewById(R.id.tvDelete);
        tvDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new  AlertDialog.Builder(Profile.this);
                builder.setTitle("Bạn có chắc muốn xóa tài khoản không?");
                builder.setMessage("Tài khoản sẽ bị xóa vĩnh viễn.");

                builder.setPositiveButton("Xóa", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        FirebaseDatabase.getInstance().getReference("taikhoan")
                                .addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        if(snapshot.exists()){
                                            for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                                                TaiKhoan taiKhoan1 = dataSnapshot.getValue(TaiKhoan.class);
                                                if(taiKhoan1.getSoDT().contains(khachHang.getSoDT())){/*
                                                    Toast.makeText(Profile.this, taikhoanRef.child(dataSnapshot.getKey())+"", Toast.LENGTH_SHORT).show();
                                                    Toast.makeText(Profile.this, keyKhachHang+"", Toast.LENGTH_SHORT).show();*/
                                                    FirebaseDatabase.getInstance().getReference().child("taikhoan")
                                                            .child(dataSnapshot.getKey()).removeValue();
                                                    FirebaseDatabase.getInstance().getReference().child("khachhang")
                                                            .child(keyKhachHang).removeValue();
                                                }
                                            }
                                        }
                                        startActivity(new Intent(Profile.this,LoginActivity.class));
                                    }

                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {

                                    }
                                });
                    }
                });
                builder.setNegativeButton("Hủy", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(Profile.this, "Đã hủy", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    }
                }) ;
                builder.show();
            }
        });
        tvDoiMatKhau = findViewById(R.id.tvDoiMatKhau);
        tvDoiMatKhau.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final DialogPlus dialogPlus = DialogPlus.newDialog(Profile.this)
                        .setContentHolder(new ViewHolder(R.layout.doimatkhau))
                        .setExpanded(true,1200)
                        .create();

                View view= dialogPlus.getHolderView();

                EditText matKhauHienTai = view.findViewById(R.id.edtMatKhauHienTai);
                EditText matKhauMoi = view.findViewById(R.id.edtMatKhauMoi);
                EditText xacNhan = view.findViewById(R.id.edtXacNhan);
                Button btnXacNhan = view.findViewById(R.id.btnXacNhan);

                dialogPlus.show();

                btnXacNhan.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        FirebaseDatabase.getInstance().getReference("taikhoan").orderByChild("soDT").equalTo(taiKhoan.getSoDT())
                                .addValueEventListener(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        if(snapshot.exists()){
                                            for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                                TaiKhoan taiKhoan1 = dataSnapshot.getValue(TaiKhoan.class);
                                                if(!(matKhauHienTai.getText().toString()).equals(taiKhoan.getMatKhau())){
                                                    matKhauHienTai.setError("Mật khẩu cũ không trùng khớp");}
                                                else{
                                                    String MatKhauMoi = matKhauMoi.getText().toString();
                                                    String XacNhan = xacNhan.getText().toString();
                                                    if (MatKhauMoi.length() < 8){
                                                        matKhauMoi.setError("Mật khẩu mới phải có ít nhất 8 kí tự");}
                                                    else if ((matKhauMoi.getText().toString()).equals(taiKhoan.getMatKhau())){
                                                        matKhauMoi.setError("Bạn không để đặt mật khẩu trùng với mật khẩu cũ");
                                                    }
                                                    else if (!MatKhauMoi.equals(XacNhan)){
                                                        xacNhan.setError("Xác nhận mật khẩu phải giống với mật khẩu mới");
                                                    }
                                                    else {
                                                        taiKhoan.setMatKhau(MatKhauMoi);
                                                        FirebaseDatabase.getInstance().getReference("taikhoan").child(dataSnapshot.getKey()).setValue(taiKhoan);
                                                        dialogPlus.dismiss();
                                                        Toast.makeText(Profile.this, "Đổi mật khẩu thành công", Toast.LENGTH_SHORT).show();
                                                    }
                                                }

                                            }
                                        }
                                    }

                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {

                                    }
                                });
                    }
                });


            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == android.R.id.home){
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}