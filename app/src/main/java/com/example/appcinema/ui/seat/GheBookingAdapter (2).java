package com.example.appcinema.ui.seat;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.BapNuocActivity;
import com.example.appcinema.R;
import com.example.appcinema.RegisterActivity;
import com.example.appcinema.admin.ghe.Ghe;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.suatchieu.SuatChieu;
import com.example.appcinema.admin.suatchieu.SuatChieuAndKey;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.admin.ve.Ve;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Calendar;
import java.util.List;

public class GheBookingAdapter extends  RecyclerView.Adapter<GheBookingAdapter.GheBookingViewHolder>{

    Context context;
    List<Ghe> gheList;
    TextView txtGheDat, txtTongCong;
    double giaTien;
    SuatChieuAndKey suatChieuAndKey;
    TaiKhoan taiKhoan;

    public GheBookingAdapter(Context context, List<Ghe> gheList, TextView txtGheDat, TextView txtTongCong, double giaTien, SuatChieuAndKey suatChieuAndKey, TaiKhoan taiKhoan) {
        this.context = context;
        this.gheList = gheList;
        this.txtGheDat = txtGheDat;
        this.txtTongCong = txtTongCong;
        this.giaTien = giaTien;
        this.suatChieuAndKey = suatChieuAndKey;
        this.taiKhoan = taiKhoan;
    }

    @NonNull
    @Override
    public GheBookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //Xai tam
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.rv_suatchieu_booking,parent,false);
        return new GheBookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GheBookingViewHolder holder, int position) {
        Ghe ghe = gheList.get(position);
        String maGhe = ghe.getSttHang() + "" + ghe.getSttGhe();
        holder.btnRap.setText(maGhe);

        //Tăng/Bỏ chọn ghế, tăng/giảm tổng tiền
        holder.btnRap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String beforeClick = txtGheDat.getText().toString();
                double giaBefore = Double.parseDouble(txtTongCong.getText().toString());

                if (!beforeClick.contains(maGhe)) {
                    String afterClick = beforeClick + " - " + maGhe;
                    txtGheDat.setText(afterClick);

                    String giaTienAfter = String.valueOf((giaBefore + giaTien));
                    txtTongCong.setText(giaTienAfter);
                } else {
                    String removedGhe = beforeClick.replace(" - " + maGhe, "");
                    txtGheDat.setText(removedGhe);

                    String giaTienAfter = String.valueOf((giaBefore - giaTien));
                    txtTongCong.setText(giaTienAfter);
                }
            }
        });


        DatabaseReference mDatabase =FirebaseDatabase.getInstance().getReference();
        DatabaseReference veRef = mDatabase.child("ve");

        //Neu co ve dat ghe roi thi ko cho an nut ghe
        String suatChieuKey = suatChieuAndKey.getKey();
        veRef.orderByChild("maSuat").equalTo(suatChieuKey)
                .addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                        Ve ve = dataSnapshot.getValue(Ve.class);
                        if(ve.getSttGhe().equals(ghe.getSttGhe())
                        && ve.getSttHang().equals(ghe.getSttHang())){
                            holder.btnRap.setEnabled(false);
                        }

                    }
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }

    @Override
    public int getItemCount() {
        return gheList.size();
    }

    /*@Override
    public long getItemId(int position) {
        return position;
    }*/

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    public class GheBookingViewHolder extends RecyclerView.ViewHolder {
        Button btnRap;
        public GheBookingViewHolder(@NonNull View itemView) {
            super(itemView);

            btnRap = itemView.findViewById(R.id.btnRap);

        }
    }
}