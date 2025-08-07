package com.example.appcinema;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.PackageManagerCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.hoadon_bap.HoaDon_Bap;
import com.example.appcinema.admin.hoadon_nuoc.HoaDon_Nuoc;
import com.example.appcinema.admin.khachhang.KhachHang;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.rap.Rap;
import com.example.appcinema.admin.suatchieu.SuatChieu;
import com.example.appcinema.admin.suatchieu.SuatChieuAndKey;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.admin.the.The;
import com.example.appcinema.admin.ve.Ve;
import com.example.appcinema.ui.chitiethoadonkh.CTTHbapAdapter;
import com.example.appcinema.ui.chitiethoadonkh.CTTHnuocAdapter;
import com.example.appcinema.ui.chitiethoadonkh.CTTHveAdapter;
import com.example.appcinema.ui.payment.PaymentFragment;
import com.firebase.ui.database.FirebaseRecyclerOptions;

import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;


//////////

import org.json.JSONException;
import org.json.JSONObject;

import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import vn.momo.momo_partner.AppMoMoLib;
import vn.momo.momo_partner.MoMoParameterNameMap;
/////////////////////////


///////////////////////////

public class ChiTietHoaDonKHActivity extends AppCompatActivity {

    private String amount = "10000";
    private String fee = "0";
    int environment = 0;//developer default
    private String merchantName = "Demo SDK";
    private String merchantCode = "41071818";
    private String merchantNameLabel = "Nhà cung cấp";
    private String description = "Thanh toán dịch vụ ABC";


    private String qrLink = "https://me-uat.mservice.com.vn/me/vjIyuZskF1U9UVUxUzUN";
    Button btnMoMo;
    ImageView qrcode_imageview;
    ///////////////////

    Button btnSumbitProof;



    ImageView imageFilm;
    TextView tongTien, ngayDat, phong, diaChi, ngayChieu, nameFilm, tongCongNuoc, soLuongNuoc, tongCongVe, soLuongVe, tongCongBap, soLuongBap, thoiLuong, gioChieu, giaPhim;
    Button btnBuy, btnHuyHoaDon;
    RecyclerView rvBap, rvVe, rvNuoc;
    CTTHveAdapter cttHveAdapter;
    CTTHbapAdapter cttHbapAdapter;
    CTTHnuocAdapter cttHnuocAdapter;

    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference veRef = mDatabase.child("ve");
    DatabaseReference suatchieuRef = mDatabase.child("suatchieu");
    DatabaseReference phimRef = mDatabase.child("phim");
    DatabaseReference rapRef = mDatabase.child("rap");
    DatabaseReference hoadonRef = mDatabase.child("hoadon");
    DatabaseReference hoadonXMRef = mDatabase.child("hoadon_xacminh");
    DatabaseReference hoadon_bapRef = mDatabase.child("hoadon_bap");
    DatabaseReference hoadon_nuocRef = mDatabase.child("hoadon_nuoc");
    DatabaseReference theRef = mDatabase.child("the");
    DatabaseReference khachhangRef = mDatabase.child("khachhang");
    DatabaseReference taikhoanRef = mDatabase.child("taikhoan");
    String keyHoaDon = "";
    AlertDialog.Builder alertDialog;
    /*SuatChieuAndKey suatChieuAndKey;*/
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_hoa_don_khactivity);
        /*AppMoMoLib.getInstance().setEnvironment(AppMoMoLib.ENVIRONMENT.DEVELOPMENT); */// AppMoMoLib.ENVIRONMENT.PRODUCTION

        btnMoMo = findViewById(R.id.btnMoMo);
        qrcode_imageview = findViewById(R.id.qrcode_imageview);

        btnSumbitProof = findViewById(R.id.btnSumbitProof);

        rvVe = findViewById(R.id.rvVe);
        rvBap = findViewById(R.id.rvBap);
        rvNuoc = findViewById(R.id.rvNuoc);
        tongTien = findViewById(R.id.tongTien);
        ngayDat = findViewById(R.id.ngayDat);
        phong = findViewById(R.id.phong);
        diaChi = findViewById(R.id.diaChi);
        ngayChieu = findViewById(R.id.ngayChieu);
        nameFilm = findViewById(R.id.nameFilm);
        tongCongNuoc = findViewById(R.id.tongCongNuoc);
        soLuongNuoc = findViewById(R.id.soLuongNuoc);
        tongCongVe = findViewById(R.id.tongCongVe);
        tongCongBap = findViewById(R.id.tongCongBap);
        soLuongBap = findViewById(R.id.soLuongBap);
        soLuongVe = findViewById(R.id.soLuongVe);
        imageFilm = findViewById(R.id.imageFilm);
        btnBuy = findViewById(R.id.btnBuy);
        btnHuyHoaDon = findViewById(R.id.btnHuyHoaDon);
        thoiLuong = findViewById(R.id.thoiLuong);
        gioChieu = findViewById(R.id.gioChieu);
        giaPhim = findViewById(R.id.giaPhim);


        ///
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){
            if(ContextCompat.checkSelfPermission(ChiTietHoaDonKHActivity.this,
                    Manifest.permission.POST_NOTIFICATIONS)!=
                    PackageManager.PERMISSION_GRANTED){
                ActivityCompat.requestPermissions(ChiTietHoaDonKHActivity.this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},101);
            }
        }
        ///


        alertDialog = new AlertDialog.Builder(ChiTietHoaDonKHActivity.this);

        LifecycleOwner lifecycleOwner = this;

        try{
            keyHoaDon = getIntent().getExtras().getString("keyHoaDon");
            /*suatChieuAndKey = (SuatChieuAndKey) getIntent().getExtras().get("suatChieuAndKey");*/

            LockIfDaThanhToan();

            SetDuLieuChoCTTHD();

            //Ve
            FirebaseRecyclerOptions<Ve> options =
                    new FirebaseRecyclerOptions.Builder<Ve>()
                            .setQuery(veRef.orderByChild("maHD").equalTo(keyHoaDon), Ve.class)
                            .setLifecycleOwner(lifecycleOwner)
                            .build();
            cttHveAdapter = new CTTHveAdapter(options, ChiTietHoaDonKHActivity.this, keyHoaDon,
                    tongCongVe, soLuongVe, tongTien, giaPhim);
            rvVe.setLayoutManager(new LinearLayoutManager(ChiTietHoaDonKHActivity.this));
            rvVe.setAdapter(cttHveAdapter);

            //HD_Bap
            FirebaseRecyclerOptions<HoaDon_Bap> options1 =
                    new FirebaseRecyclerOptions.Builder<HoaDon_Bap>()
                            .setQuery(hoadon_bapRef.orderByChild("maHD").equalTo(keyHoaDon), HoaDon_Bap.class)
                            .setLifecycleOwner(lifecycleOwner)
                            .build();

            cttHbapAdapter = new CTTHbapAdapter(options1, ChiTietHoaDonKHActivity.this,
                    keyHoaDon, tongCongBap, soLuongBap, tongTien);
            rvBap.setLayoutManager(new LinearLayoutManager(ChiTietHoaDonKHActivity.this));
            rvBap.setAdapter(cttHbapAdapter);

            //HoaDon_Nuoc
            FirebaseRecyclerOptions<HoaDon_Nuoc> options2 =
                    new FirebaseRecyclerOptions.Builder<HoaDon_Nuoc>()
                            .setQuery(hoadon_nuocRef.orderByChild("maHD").equalTo(keyHoaDon), HoaDon_Nuoc.class)
                            .setLifecycleOwner(lifecycleOwner)
                            .build();

            cttHnuocAdapter = new CTTHnuocAdapter(options2, ChiTietHoaDonKHActivity.this,
                    keyHoaDon, tongCongNuoc, soLuongNuoc, tongTien);
            rvNuoc.setLayoutManager(new LinearLayoutManager(ChiTietHoaDonKHActivity.this));
            rvNuoc.setAdapter(cttHnuocAdapter);

            //Khoa neu da thanh toan
            LockIfDaThanhToan();

            //btnBuy
            btnBuy.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ShowDialogTheThanhToan();
                    /*makeNotification();*/
                }
            });

            //btnHuy
            btnHuyHoaDon.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    hoadonRef.child(keyHoaDon).child("trangThai").addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.exists()){
                                String trangThai = snapshot.getValue(String.class);
                                if(trangThai.equals("Da thanh toan")) {
                                    SetTrangThaiDaHuyVaHoanTien();

                                    TaoGuiIntentBundleTKQuaMainA(false);
                                }
                                else {
                                    DeleteHoaDonRelate();
                                    TaoGuiIntentBundleTKQuaMainA(true);
                                }
                            }
                        }
                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {}
                    });
                    /*DeleteHoaDonRelate();
                    TaoGuiIntentBundleTKQuaMainA(true);*/
                }
            });


        } catch(Exception e){}


        //////////////////////////////

        //////////////////

        btnMoMo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                /*requestPayment();*/


                Display display = getWindowManager().getDefaultDisplay();
                Point size = new Point();
                display.getSize(size);
                int width = size.x;
                int height = size.y;
                int smallerDimension = width < height ? width : height;
                smallerDimension = smallerDimension * 3 / 4;

                QRCodeWriter qrCodeWriter = new QRCodeWriter();
                try {
                    BitMatrix bitMatrix = qrCodeWriter.encode(qrLink, BarcodeFormat.QR_CODE, smallerDimension, smallerDimension);
                    int matrixWidth = bitMatrix.getWidth();
                    int matrixHeight = bitMatrix.getHeight();
                    int[] pixels = new int[matrixWidth * matrixHeight];
                    for (int y = 0; y < matrixHeight; y++) {
                        int offset = y * matrixWidth;
                        for (int x = 0; x < matrixWidth; x++) {
                            pixels[offset + x] = bitMatrix.get(x, y) ? getResources().getColor(R.color.black) : getResources().getColor(R.color.white);
                        }
                    }
                    Bitmap bitmap = Bitmap.createBitmap(matrixWidth, matrixHeight, Bitmap.Config.ARGB_8888);
                    bitmap.setPixels(pixels, 0, matrixWidth, 0, 0, matrixWidth, matrixHeight);
                    qrcode_imageview.setImageBitmap(bitmap);
                } catch (Exception e) {}
            }
        });
        ///////////////

        btnSumbitProof.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(ChiTietHoaDonKHActivity.this, SubmitThanhToanActivity.class);
                Bundle b = new Bundle();
                b.putString("keyHoaDon",keyHoaDon);
                i.putExtras(b);
                startActivity(i);
            }
        });
    }




    void LockIfDaThanhToan() {
        hoadonRef.child(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    HoaDon hoaDon = snapshot.getValue(HoaDon.class);
                    if(hoaDon.getTrangThai().equals("Da thanh toan")) {
                        btnBuy.setEnabled(false);
                        btnBuy.setBackgroundColor(Color.GRAY);
                        btnMoMo.setEnabled(false);
                        btnMoMo.setBackgroundColor(Color.GRAY);

                        hoadonXMRef.child(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if(snapshot.exists()){
                                    String imgLink = snapshot.getValue(String.class);
                                    Glide.with(ChiTietHoaDonKHActivity.this).load(imgLink).centerCrop().fitCenter().into(qrcode_imageview);

                                    btnSumbitProof.setText("Xem ảnh");
                                }
                            }
                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {}
                        });

                    } else if (hoaDon.getTrangThai().equals("Da huy")) {
                        btnBuy.setEnabled(false);
                        btnBuy.setBackgroundColor(Color.GRAY);
                        btnHuyHoaDon.setEnabled(false);
                        btnHuyHoaDon.setBackgroundColor(Color.GRAY);
                        btnMoMo.setEnabled(false);
                        btnMoMo.setBackgroundColor(Color.GRAY);
                        hoadonXMRef.child(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if(snapshot.exists()){
                                    String imgLink = snapshot.getValue(String.class);
                                    Glide.with(ChiTietHoaDonKHActivity.this).load(imgLink).centerCrop().into(qrcode_imageview);
                                }
                            }
                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {}
                        });
                    }
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    void ShowDialogTheThanhToan(){

        alertDialog.setTitle("Thêm mới");
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.fragment_payment,null);
        alertDialog.setView(dialogView);

        EditText cvvCode = dialogView.findViewById(R.id.cvvCode);
        EditText dayOfcard = dialogView.findViewById(R.id.dayOfcard);
        EditText bank = dialogView.findViewById(R.id.bank);
        EditText cardNumber = dialogView.findViewById(R.id.cardNumber);
        EditText sodu_txt = dialogView.findViewById(R.id.sodu_txt);
        TextView totalPrice = dialogView.findViewById(R.id.totalPrice);

        hoadonRef.child(keyHoaDon).child("soDT").addListenerForSingleValueEvent(new ValueEventListener() {
            String soDT = "";
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()) {
                    soDT = snapshot.getValue(String.class);

                    khachhangRef.orderByChild("soDT").equalTo(soDT).addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.exists())
                                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                                    KhachHang khachHang = dataSnapshot.getValue(KhachHang.class);

                                    theRef.orderByChild("soTaiKhoan").equalTo(khachHang.getSoTaiKhoan()).addListenerForSingleValueEvent(new ValueEventListener() {
                                        @Override
                                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                                            if (snapshot.exists())
                                                for (DataSnapshot dataSnapshot1 : snapshot.getChildren()){
                                                    The the = dataSnapshot1.getValue(The.class);

                                                    cardNumber.setText(the.getSoTaiKhoan()+"");
                                                    sodu_txt.setText(the.getSoDu()+"");
                                                    totalPrice.setText(tongTien.getText().toString()+"");
                                                    bank.setText(the.getNganHang());
                                                    dayOfcard.setText(the.getHanThe());
                                                    cvvCode.setText(the.getCVV());

                                                    alertDialog.setPositiveButton("Đồng ý", (dialog, which) -> {

                                                        double soDu = the.getSoDu();
                                                        double totalprice = Double.parseDouble(tongTien.getText().toString());

                                                        if(soDu >= totalprice) {
                                                            double newSoDu = soDu - totalprice;

                                                            khachhangRef.child(dataSnapshot.getKey()).child("soDu").setValue(newSoDu);
                                                            theRef.child(dataSnapshot1.getKey()).child("soDu").setValue(newSoDu);
                                                            hoadonRef.child(keyHoaDon).child("trangThai").setValue("Da thanh toan");

                                                            TaoGuiIntentBundleTKQuaMainA(false);
                                                        }
                                                        else{
                                                            sodu_txt.setError("Số dư không đủ");
                                                        }

                                                    });
                                                    alertDialog.setNegativeButton("Hủy", (dialog,which) -> {
                                                        dialog.dismiss();
                                                    });
                                                    alertDialog.create();
                                                    alertDialog.show();

                                                    break;
                                                }

                                        }
                                        @Override
                                        public void onCancelled(@NonNull DatabaseError error) {}
                                    });

                                    break;
                                }
                        }
                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {}
                    });
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

    }

    //////
    void SetDuLieuChoCTTHD(){

        //hoadon
        hoadonRef.child(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()) {
                    HoaDon hoaDon = snapshot.getValue(HoaDon.class);
                    tongTien.setText(hoaDon.getTongGiaTien()+"");
                    soLuongVe.setText(hoaDon.getSoLuongVe()+"");
                    soLuongBap.setText(hoaDon.getSoLuongBap()+"");
                    soLuongNuoc.setText(hoaDon.getSoLuongNuoc()+"");
                    ngayDat.setText(hoaDon.getNgayDat()+"");
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        //ve + tongTienVe + suat + rap + phim
        veRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                        Ve ve = dataSnapshot.getValue(Ve.class);

                        //suatchieu + maPhong
                        suatchieuRef.child(ve.getMaSuat()).addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if(snapshot.exists()){
                                    SuatChieu suatChieu = snapshot.getValue(SuatChieu.class);
                                    ngayChieu.setText(suatChieu.getNgayChieu()+"");
                                    gioChieu.setText(suatChieu.getGioBatDau()+"");
                                    phong.setText(suatChieu.getMaPhong()+"");

                                    //rap
                                    rapRef.child(suatChieu.getMaRap()).addListenerForSingleValueEvent(new ValueEventListener() {
                                        @Override
                                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                                            if(snapshot.exists()){
                                                Rap rap = snapshot.getValue(Rap.class);
                                                diaChi.setText(rap.getQuanRap() + ", " +rap.getThanhPhoRap());
                                            }
                                        }
                                        @Override
                                        public void onCancelled(@NonNull DatabaseError error) {}
                                    });

                                    //phim
                                    phimRef.child(suatChieu.getMaPhim()).addListenerForSingleValueEvent(new ValueEventListener() {
                                        @Override
                                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                                            if(snapshot.exists()){
                                                Phim phim = snapshot.getValue(Phim.class);
                                                nameFilm.setText(phim.getTenPhim()+"");
                                                thoiLuong.setText(phim.getThoiLuong()+"");
                                                giaPhim.setText(phim.getGiaTien()+"");
                                                Glide.with(ChiTietHoaDonKHActivity.this).load(phim.getAnhPhim())
                                                        .centerCrop().into(imageFilm);

                                                //tongTienVe
                                                double tongTienVe = Integer.parseInt(soLuongVe.getText().toString())
                                                        * Double.parseDouble(giaPhim.getText().toString());
                                                tongCongVe.setText(tongTienVe+"");
                                            }
                                        }
                                        @Override
                                        public void onCancelled(@NonNull DatabaseError error) {}
                                    });
                                }
                            }
                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {}
                        });

                        break;
                    }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        //tongTienBap
        hoadon_bapRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            double tongTienBap = 0;
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                        HoaDon_Bap hoaDonBap = dataSnapshot.getValue(HoaDon_Bap.class);
                        tongTienBap = tongTienBap + hoaDonBap.getTongGiaTien();
                    }
                tongCongBap.setText(tongTienBap+"");
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        //tongTienNuoc
        hoadon_nuocRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            double tongTienNuoc = 0;
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                        HoaDon_Nuoc hoaDonNuoc = dataSnapshot.getValue(HoaDon_Nuoc.class);
                        tongTienNuoc = tongTienNuoc + hoaDonNuoc.getTongGiaTien();
                    }
                tongCongNuoc.setText(tongTienNuoc+"");
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

    }

    void DeleteHoaDonRelate(){
        //Xóa vé
        veRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren())
                        veRef.child(dataSnapshot.getKey()).removeValue();
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        //Xoa hdb
        hoadon_bapRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren())
                        hoadon_bapRef.child(dataSnapshot.getKey()).removeValue();
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        //Xoa hdn
        hoadon_nuocRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren())
                        hoadon_nuocRef.child(dataSnapshot.getKey()).removeValue();
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    void SetTrangThaiDaHuyVaHoanTien(){
        hoadonRef.child(keyHoaDon).child("trangThai").setValue("Da huy");

        //hoan tien kh + the
        hoadonRef.child(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    HoaDon hoaDon = snapshot.getValue(HoaDon.class);

                    khachhangRef.orderByChild("soDT").equalTo(hoaDon.getSoDT()).addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.exists())
                                for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                                    double newSoDu = dataSnapshot.getValue(KhachHang.class).getSoDu() + hoaDon.getTongGiaTien();

                                    khachhangRef.child(dataSnapshot.getKey()).child("soDu").setValue(newSoDu);

                                    theRef.orderByChild("soTaiKhoan").equalTo(dataSnapshot.getValue(KhachHang.class).getSoTaiKhoan()).addListenerForSingleValueEvent(new ValueEventListener() {
                                        @Override
                                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                                            if(snapshot.exists())
                                                for (DataSnapshot dataSnapshot1 : snapshot.getChildren()){
                                                    theRef.child(dataSnapshot1.getKey()).child("soDu").setValue(newSoDu);

                                                    break;
                                                }
                                        }
                                        @Override
                                        public void onCancelled(@NonNull DatabaseError error) {}
                                    });

                                    break;
                                }
                        }
                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {}
                    });
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    void TaoGuiIntentBundleTKQuaMainA(boolean dangXoa){
        hoadonRef.child(keyHoaDon).child("soDT").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists())
                    taikhoanRef.orderByChild("soDT").equalTo(snapshot.getValue(String.class)).addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.exists())
                                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                    TaiKhoan taiKhoan = dataSnapshot.getValue(TaiKhoan.class);
                                    Intent i = new Intent(ChiTietHoaDonKHActivity.this, MainActivity.class);
                                    Bundle b = new Bundle();
                                    b.putSerializable("taikhoan", taiKhoan);
                                    b.putBoolean("loadCartFirst", true);
                                    i.putExtras(b);

                                    //Xoa hd
                                    if(dangXoa)
                                        hoadonRef.child(keyHoaDon).removeValue();

                                    startActivity(i);

                                    break;
                                }
                        }
                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {}
                    });
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }


    ///////////////////////

    void makeNotification(){

        /*String chanelID = "CHANNEL_ID_NOTIFICATION";
        Intent i = new Intent(getApplicationContext(), MainActivity.class);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), chanelID);
        builder.setSmallIcon(R.drawable.ic_notifications_black_24dp)
                .setContentTitle("Hoa don da duoc huy")
                .setContentText("Kiem tra hoa don")
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);

        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                getApplicationContext(), 0, i, PendingIntent.FLAG_MUTABLE);
        builder.setContentIntent(pendingIntent);

        NotificationManager notificationManager = (NotificationManager)
                getSystemService(Context.NOTIFICATION_SERVICE);

        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel(chanelID);
            if(notificationChannel == null){
                int importance = NotificationManager.IMPORTANCE_HIGH;
                notificationChannel = new NotificationChannel(
                        chanelID,"bla bla",importance);
                notificationChannel.setLightColor(Color.GREEN);
                notificationChannel.enableVibration(true);
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }

        notificationManager.notify(0, builder.build());*/

        hoadonRef.child(keyHoaDon).child("soDT").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists())
                    taikhoanRef.orderByChild("soDT").equalTo(snapshot.getValue(String.class)).addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.exists()){}
                            for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                                TaiKhoan taiKhoan = dataSnapshot.getValue(TaiKhoan.class);

                                String chanelID = "CHANNEL_ID_NOTIFICATION";

                                NotificationCompat.Builder builder = new NotificationCompat.Builder(getApplicationContext(), chanelID);
                                builder.setSmallIcon(R.drawable.ic_notifications_black_24dp)
                                        .setContentTitle("Hoa don da duoc huy")
                                        .setContentText("Kiem tra hoa don")
                                        .setAutoCancel(true)
                                        .setPriority(NotificationCompat.PRIORITY_DEFAULT);

                                Intent i = new Intent(getApplicationContext(), MainActivity.class);
                                Bundle b = new Bundle();
                                b.putSerializable("taikhoan", taiKhoan);
                                b.putBoolean("loadNotifyFirst", true);
                                i.putExtras(b);
                                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

                                PendingIntent pendingIntent = PendingIntent.getActivity(
                                        getApplicationContext(), 0, i, PendingIntent.FLAG_MUTABLE);
                                builder.setContentIntent(pendingIntent);

                                NotificationManager notificationManager = (NotificationManager)
                                        getSystemService(Context.NOTIFICATION_SERVICE);

                                if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
                                    NotificationChannel notificationChannel = notificationManager.getNotificationChannel(chanelID);
                                    if(notificationChannel == null){
                                        int importance = NotificationManager.IMPORTANCE_HIGH;
                                        notificationChannel = new NotificationChannel(
                                                chanelID,"bla bla",importance);
                                        notificationChannel.setLightColor(Color.GREEN);
                                        notificationChannel.enableVibration(true);
                                        notificationManager.createNotificationChannel(notificationChannel);
                                    }
                                }

                                notificationManager.notify(0, builder.build());

                                break;
                            }
                        }
                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {}
                    });
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

    }


    //////////////////////////////

    //Get token through MoMo app
    private void requestPayment() {
        AppMoMoLib.getInstance().setAction(AppMoMoLib.ACTION.PAYMENT);
        AppMoMoLib.getInstance().setActionType(AppMoMoLib.ACTION_TYPE.GET_TOKEN);
        /*if (tongTien.getText().toString() != null && tongTien.getText().toString().trim().length() != 0)
            amount = tongTien.getText().toString().trim();*/

        Map<String, Object> eventValue = new HashMap<>();
        //client Required
        eventValue.put("merchantname", merchantName); //Tên đối tác. được đăng ký tại https://business.momo.vn. VD: Google, Apple, Tiki , CGV Cinemas
        eventValue.put("merchantcode", merchantCode); //Mã đối tác, được cung cấp bởi MoMo tại https://business.momo.vn
        eventValue.put("amount", amount); //Kiểu integer
        eventValue.put("orderId", "orderId123456789"); //uniqueue id cho Bill order, giá trị duy nhất cho mỗi đơn hàng
        eventValue.put("orderLabel", "Mã đơn hàng"); //gán nhãn

        //client Optional - bill info
        eventValue.put("merchantnamelabel", "Dịch vụ");//gán nhãn
        eventValue.put("fee", "0"); //Kiểu integer
        eventValue.put("description", description); //mô tả đơn hàng - short description

        //client extra data
        eventValue.put("requestId",  merchantCode+"merchant_billId_"+System.currentTimeMillis());
        eventValue.put("partnerCode", merchantCode);
        //Example extra data
        JSONObject objExtraData = new JSONObject();
        try {
            objExtraData.put("site_code", "008");
            objExtraData.put("site_name", "CGV Cresent Mall");
            objExtraData.put("screen_code", 0);
            objExtraData.put("screen_name", "Special");
            objExtraData.put("movie_name", "Kẻ Trộm Mặt Trăng 3");
            objExtraData.put("movie_format", "2D");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        eventValue.put("extraData", objExtraData.toString());

        eventValue.put("extra", "");
        AppMoMoLib.getInstance().requestMoMoCallBack(this, eventValue);


    }
    //Get token callback from MoMo app an submit to server side
    /*public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == AppMoMoLib.getInstance().REQUEST_CODE_MOMO && resultCode == -1) {
            if(data != null) {
                if(data.getIntExtra("status", -1) == 0) {
                    //TOKEN IS AVAILABLE
                    Log.e("thanhcong","message: " + "Get token " + data.getStringExtra("message"));
                    String token = data.getStringExtra("data"); //Token response
                    String phoneNumber = data.getStringExtra("phonenumber");
                    String env = data.getStringExtra("env");
                    if(env == null){
                        env = "app";
                    }

                    if(token != null && !token.equals("")) {
                        // TODO: send phoneNumber & token to your server side to process payment with MoMo server
                        // IF Momo topup success, continue to process your order
                    } else {
                        Log.e("thanhcong", "message: not_receive_info");
                    }
                } else if(data.getIntExtra("status", -1) == 1) {
                    //TOKEN FAIL
                    String message = data.getStringExtra("message") != null?data.getStringExtra("message"):"Thất bại";
                    Log.e("thanhcong","message: " + message);
                } else if(data.getIntExtra("status", -1) == 2) {
                    //TOKEN FAIL
                    Log.e("thanhcong","message: not_receive_info ");
                } else {
                    //TOKEN FAIL
                    Log.e("thanhcong","message: not_receive_info" );
                }
            } else {
                Log.e("thanhcong","message: not_receive_info" );
            }
        } else {
            Log.e("thanhcong","message: not_receive_info" );
        }
    }*/

    ///////////////////////////////

    ///////////////////////////////////////
}