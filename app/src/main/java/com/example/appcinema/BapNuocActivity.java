package com.example.appcinema;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.hoadon_bap.HoaDon_Bap;
import com.example.appcinema.admin.hoadon_nuoc.HoaDon_Nuoc;
import com.example.appcinema.admin.suatchieu.SuatChieuAndKey;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.ui.fooddrink.BapFragment;
import com.example.appcinema.ui.fooddrink.NuocFragment;
import com.example.appcinema.ui.payment.PaymentFragment;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class BapNuocActivity extends AppCompatActivity {

    TextView txtBap, txtNuoc, txtXemDon;
    SearchView searchBapNuoc;
    SuatChieuAndKey suatChieuAndKey;
    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference hoadonRef = mDatabase.child("hoadon");
    DatabaseReference hoaDonBapRef = mDatabase.child("hoadon_bap");
    DatabaseReference hoaDonNuocRef = mDatabase.child("hoadon_nuoc");

    String keyHoaDon = "";
    boolean currentBap = true;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bap_nuoc);

        txtBap = findViewById(R.id.txtBap);
        txtNuoc = findViewById(R.id.txtNuoc);
        txtXemDon = findViewById(R.id.txtXemDon);
        txtXemDon.setClickable(true);
        searchBapNuoc = findViewById(R.id.searchBapNuoc);

        suatChieuAndKey = new SuatChieuAndKey();
        try {
            Bundle b = getIntent().getExtras();
            keyHoaDon = b.getString("keyHoaDon");
            suatChieuAndKey = (SuatChieuAndKey) b.getSerializable("suatChieuAndKey");

            hoadonRef.child(keyHoaDon).child("tongGiaTien").addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if(snapshot.exists()){
                        double tongGiaTien = snapshot.getValue(Double.class);

                        Bundle b = new Bundle();
                        b.putString("keyHoaDon", keyHoaDon);
                        b.putSerializable("suatChieuAndKey", suatChieuAndKey);
                        b.putDouble("tongGiaTien", tongGiaTien);

                        BapFragment bapFragment = new BapFragment();
                        NuocFragment nuocFragment = new NuocFragment();

                        bapFragment.setArguments(b);
                        nuocFragment.setArguments(b);

                        LoadFragment(bapFragment);

                        txtBap.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                currentBap = true;
                                LoadFragment(bapFragment);
                            }
                        });

                        txtNuoc.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                currentBap = false;
                                LoadFragment(nuocFragment);
                            }
                        });

                        searchBapNuoc.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                            @Override
                            public boolean onQueryTextSubmit(String query) {return false;}
                            @Override
                            public boolean onQueryTextChange(String newText) {
                                if(newText != null){
                                    Bundle b1 = new Bundle(b);
                                    b1.putString("searchKeyWord",newText);

                                    if(currentBap){
                                        BapFragment bapFragment1 = new BapFragment();
                                        bapFragment1.setArguments(b1);
                                        LoadFragment(bapFragment1);
                                    }
                                    else{
                                        NuocFragment nuocFragment1 = new NuocFragment();
                                        nuocFragment1.setArguments(b1);
                                        LoadFragment(nuocFragment1);
                                    }

                                }
                                return false;
                            }
                        });
                    }
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {}
            });

            txtXemDon.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    hoaDonBapRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
                        double tongTien = 0;
                        int soLuongBap = 0;
                        int soLuongNuoc = 0;
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.exists())
                                for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                                    HoaDon_Bap hoaDon_bap = dataSnapshot.getValue(HoaDon_Bap.class);
                                    tongTien = tongTien + hoaDon_bap.getTongGiaTien();
                                    soLuongBap = soLuongBap + hoaDon_bap.getSoLuong();
                                }

                            hoaDonNuocRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot snapshot) {
                                    if(snapshot.exists())
                                        for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                                            HoaDon_Nuoc hoaDon_nuoc = dataSnapshot.getValue(HoaDon_Nuoc.class);
                                            tongTien = tongTien + hoaDon_nuoc.getTongGiaTien();
                                            soLuongNuoc = soLuongNuoc + hoaDon_nuoc.getSoLuong();
                                        }

                                    hoadonRef.child(keyHoaDon).child("tongGiaTien").addListenerForSingleValueEvent(new ValueEventListener() {
                                        @Override
                                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                                            if(snapshot.exists()){
                                                double tienVe = snapshot.getValue(Double.class);
                                                tongTien = tienVe + tongTien;

                                                hoadonRef.child(keyHoaDon).child("soLuongBap").setValue(soLuongBap);
                                                hoadonRef.child(keyHoaDon).child("soLuongNuoc").setValue(soLuongNuoc);
                                                hoadonRef.child(keyHoaDon).child("tongGiaTien").setValue(tongTien).addOnSuccessListener(new OnSuccessListener<Void>() {
                                                    @Override
                                                    public void onSuccess(Void unused) {
                                                        txtXemDon.setClickable(false);
                                                        Intent i = new Intent(BapNuocActivity.this, ChiTietHoaDonKHActivity.class);
                                                        Bundle b = new Bundle();
                                                        b.putString("keyHoaDon", keyHoaDon);
                                                        b.putSerializable("suatChieuAndKey", suatChieuAndKey);
                                                        i.putExtras(b);
                                                        startActivity(i);
                                                    }
                                                });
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
                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {}
                    });

                }
            });
            /*hoadonRef.child(keyHoaDon).child("tongGiaTien").addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if(snapshot.exists()){
                        double giaTienOnlyVe = snapshot.getValue(Double.class);

                        b.putDouble("giaTienOnlyVe", giaTienOnlyVe);

                        bapFragment.setArguments(b);
                        nuocFragment.setArguments(b);

                        LoadFragment(bapFragment);

                        txtBap.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                currentBap = true;
                                LoadFragment(bapFragment);
                            }
                        });
                        txtNuoc.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                currentBap = false;
                                LoadFragment(nuocFragment);
                            }
                        });
                        txtXemDon.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {

                                Intent i = new Intent(BapNuocActivity.this, ChiTietHoaDonKHActivity.class);
                                Bundle b = new Bundle();
                                b.putString("keyHoaDon", keyHoaDon);
                                b.putSerializable("suatChieuAndKey", suatChieuAndKey);
                                i.putExtras(b);
                                startActivity(i);


                            }
                        });

                        searchBapNuoc.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                            @Override
                            public boolean onQueryTextSubmit(String query) {
                                return false;
                            }

                            @Override
                            public boolean onQueryTextChange(String newText) {
                                Bundle b1 = new Bundle();
                                b1.putString("keyHoaDon", keyHoaDon);
                                b1.putSerializable("suatChieuAndKey", suatChieuAndKey);
                                b1.putString("searchKeyWord", newText);
                                b1.putDouble("giaTienOnlyVe", giaTienOnlyVe);

                                if(currentBap){
                                    BapFragment bapFragment1 = new BapFragment();
                                    bapFragment1.setArguments(b1);
                                    LoadFragment(bapFragment1);
                                }
                                else{
                                    NuocFragment nuocFragment1 = new NuocFragment();
                                    nuocFragment1.setArguments(b1);
                                    LoadFragment(nuocFragment1);
                                }
                                return false;
                            }
                        });
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                }
            });*/


        } catch (Exception e) {
        }
    }

    void LoadFragment(Fragment fragment){
        getSupportFragmentManager().beginTransaction().replace(R.id.frame_bap_nuoc_activity, fragment).commit();
    }
}