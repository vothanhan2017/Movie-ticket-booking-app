package com.example.appcinema.ui.seat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.appcinema.BapNuocActivity;
import com.example.appcinema.R;
import com.example.appcinema.admin.ghe.Ghe;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.suatchieu.SuatChieu;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.suatchieu.SuatChieuAndKey;
import com.example.appcinema.admin.phim.PhimAndKey;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.admin.ve.Ve;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class SeatFragment extends Fragment {

    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference gheRef = mDatabase.child("ghe");
    DatabaseReference phimRef = mDatabase.child("phim");
    DatabaseReference hoaDonRef = mDatabase.child("hoadon");
    DatabaseReference veRef = mDatabase.child("ve");
    Button btnBuy;
    TextView txtGheDat, txtNgayDat, txtTongCong;
    RecyclerView rv_ghe_booking;

    @SuppressLint("MissingInflatedId")
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_seat, container, false);

        btnBuy = view.findViewById(R.id.btnBuy);
        txtGheDat = view.findViewById(R.id.txtGheDat);
        txtNgayDat = view.findViewById(R.id.txtNgayDat);
        txtTongCong = view.findViewById(R.id.txtTongCong);
        rv_ghe_booking = view.findViewById(R.id.rv_ghe_booking);

         try{
             TaiKhoan taiKhoan = (TaiKhoan) getArguments().get("taikhoan");

             SuatChieuAndKey suatChieuAndKey = (SuatChieuAndKey) getArguments().get("suatChieuAndKey");
             SuatChieu suatChieu = suatChieuAndKey.getSuatChieu();
             String suatChieuKey = suatChieuAndKey.getKey();
             txtNgayDat.setText(suatChieu.getNgayChieu());
             PhimAndKey phimAndKey = (PhimAndKey) getArguments().get("phimAndKey");
             Phim phim = phimAndKey.getPhim();

             gheRef.orderByChild("sttHang").addListenerForSingleValueEvent(new ValueEventListener() {
                 @Override
                 public void onDataChange(@NonNull DataSnapshot snapshot) {
                     List<Ghe> gheList = new ArrayList<>();
                     int gridHeight = 0;
                     if(snapshot.exists()){
                         for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                             Ghe ghe = dataSnapshot.getValue(Ghe.class);
                             if(ghe.getMaPhong().equals(suatChieu.getMaPhong())
                             && ghe.getMaRap().equals(suatChieu.getMaRap())) {
                                 gheList.add(ghe);

                                 int gheTrenHang = (ghe.getSttGhe().trim().toCharArray()[0] - '0' + 0)/(ghe.getSttHang().trim().toCharArray()[0] - 'A' + 1);
                                 if (gridHeight < gheTrenHang)
                                     gridHeight = gheTrenHang;
                             }
                         }

                         GheBookingAdapter adapter = new GheBookingAdapter(getContext(),
                                 gheList,
                                 txtGheDat, txtTongCong,
                                 phim.getGiaTien(),
                                 suatChieuAndKey,
                                 taiKhoan);
                         RecyclerView.LayoutManager layoutManager = new GridLayoutManager(getContext(), gridHeight, GridLayoutManager.VERTICAL, false);
                         rv_ghe_booking.setLayoutManager(layoutManager);
                         rv_ghe_booking.setAdapter(adapter);
                     }
                 }

                 @Override
                 public void onCancelled(@NonNull DatabaseError error) {

                 }
             });

             btnBuy.setOnClickListener(new View.OnClickListener() {
                 @Override
                 public void onClick(View v) {

                     //Tạo hóa đơn
                     Calendar calendar = Calendar.getInstance();
                     int day = calendar.get(Calendar.DAY_OF_MONTH);
                     //Thang bat dau tu 0
                     int month = calendar.get(Calendar.MONTH) + 1;
                     int year = calendar.get(Calendar.YEAR);
                     String currentDate = day + "/" + month + "/" + year;

                     //Lay 1 mang ghe da chon
                     String[] bookedMaGheArray = txtGheDat
                             .getText().toString().split(" - ");

                     if (bookedMaGheArray.length - 1 > 0) {

                         //Tao hoa don chua thanh toan
                         HoaDon hoaDon = new HoaDon(currentDate, taiKhoan.getSoDT(),
                                 0,
                                 0,
                                 bookedMaGheArray.length - 1, //trừ phần đầu vì mảng rỗng
                                 Double.parseDouble(txtTongCong.getText().toString()),
                                 "Chua thanh toan");

                         DatabaseReference newHoaDon = hoaDonRef.push();
                         String keyHoaDon = newHoaDon.getKey();
                         newHoaDon.setValue(hoaDon).addOnSuccessListener(new OnSuccessListener<Void>() {
                             @Override
                             public void onSuccess(Void unused) {
                                 try {
                                     //Tao ve da dat o hoa don
                                     for (int i = 0; i < bookedMaGheArray.length; i++) {
                                         if (!(bookedMaGheArray[i].length() == 0)) {
                                             String bookedMaGhe = bookedMaGheArray[i];
                                             String sttHang = bookedMaGhe.substring(0, 1);
                                             String sttGhe = bookedMaGhe.substring(1);
                                             Ve ve = new Ve(keyHoaDon, suatChieuKey, sttGhe, sttHang);
                                             veRef.push().setValue(ve);
                                         }
                                     }


                                     Intent i = new Intent(getContext(), BapNuocActivity.class);
                                     Bundle b = new Bundle();
                                     b.putSerializable("suatChieuAndKey", suatChieuAndKey);
                                     b.putString("keyHoaDon", keyHoaDon);
                                     i.putExtras(b);
                                     startActivity(i);
                                 } catch (Exception e) {
                                     Toast.makeText(getContext(), "Lỗi tạo hóa đơn và vé", Toast.LENGTH_SHORT).show();
                                 }
                             }
                         });
                     }
                     else Toast.makeText(getContext(), "Vui lòng chọn ghế", Toast.LENGTH_SHORT).show();
                 }
             });

         } catch (Exception e){}

        return view;


    }

}