package com.example.appcinema.ui.chitiethoadonkh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.R;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.hoadon_bap.HoaDon_Bap;
import com.example.appcinema.admin.ve.Ve;
import com.example.appcinema.ui.fooddrink.Rap_NuocAdapter;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class CTTHveAdapter extends FirebaseRecyclerAdapter<Ve, CTTHveAdapter.CTTHveViewHolder> {

    Context context;
    String keyHoaDon;
    TextView tongCongVe, soLuongVe, tongTien, giaPhim;
    public CTTHveAdapter(@NonNull FirebaseRecyclerOptions<Ve> options, Context context, String keyHoaDon, TextView tongCongVe, TextView soLuongVe, TextView tongTien, TextView giaPhim) {
        super(options);
        this.context = context;
        this.soLuongVe = soLuongVe;
        this.tongTien = tongTien;
        this.tongCongVe = tongCongVe;
        this.giaPhim = giaPhim;
        this.keyHoaDon = keyHoaDon;
    }

    @Override
    protected void onBindViewHolder(@NonNull CTTHveViewHolder holder, @SuppressLint("RecyclerView") int position, @NonNull Ve model) {
        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference veRef = mDatabase.child("ve");
        DatabaseReference hoaDonRef = mDatabase.child("hoadon");
        DatabaseReference hoaDonBapRef = mDatabase.child("hoadon_bap");
        DatabaseReference hoaDonNuocRef = mDatabase.child("hoadon_nuoc");

        DatabaseReference posi = getRef(position);
        String keyVe = posi.getKey();
        Ve ve = model;

        holder.position.setText((position + 1) + "");
        holder.txtGheOrBapNuoc.setText(ve.getSttHang() + ve.getSttGhe() + "");

        //Chech trangThai HD để ẩn mở nút
        hoaDonRef.child(keyHoaDon).child("trangThai").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String trangThai = snapshot.getValue(String.class);
                    if (trangThai.equals("Chua thanh toan"))
                        holder.btnHuy.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {

                                double tongTienHD = Double.parseDouble(tongTien.getText().toString());
                                int soLuongVeHD = Integer.parseInt(soLuongVe.getText().toString());
                                double tongCongVeHD = Double.parseDouble(tongCongVe.getText().toString());
                                double giaPhimHD = Double.parseDouble(giaPhim.getText().toString());

                                soLuongVeHD = soLuongVeHD - 1;
                                tongTienHD = tongTienHD - giaPhimHD;
                                tongCongVeHD = tongCongVeHD - giaPhimHD;

                                hoaDonRef.child(keyHoaDon).child("soLuongVe").setValue(soLuongVeHD);
                                hoaDonRef.child(keyHoaDon).child("tongGiaTien").setValue(tongTienHD);

                                soLuongVe.setText(soLuongVeHD+"");
                                tongTien.setText(tongTienHD+"");
                                tongCongVe.setText(tongCongVeHD+"");

                                //Xoa ve + hoadon + hoadonBap +hoadonNuoc
                                veRef.child(keyVe).removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {
                                        notifyItemRemoved(position);
                                        Toast.makeText(context, "Hủy vé thành công", Toast.LENGTH_SHORT).show();

                                        veRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
                                            @Override
                                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                                if(snapshot.getChildrenCount() <= 0) {
                                                    hoaDonRef.child(keyHoaDon).removeValue();
                                                    //Xoa HDB
                                                    hoaDonBapRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
                                                        @Override
                                                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                                                            if(snapshot.exists())
                                                                for (DataSnapshot dataSnapshot : snapshot.getChildren())
                                                                    hoaDonBapRef.child(dataSnapshot.getKey()).removeValue();
                                                        }
                                                        @Override
                                                        public void onCancelled(@NonNull DatabaseError error) {}
                                                    });
                                                    //Xoa HDN
                                                    hoaDonNuocRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
                                                        @Override
                                                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                                                            if(snapshot.exists())
                                                                for (DataSnapshot dataSnapshot : snapshot.getChildren())
                                                                    hoaDonNuocRef.child(dataSnapshot.getKey()).removeValue();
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
                                });
                            }
                        });
                    else
                        holder.btnHuy.setVisibility(View.INVISIBLE);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

    }

    @Override
    public long getItemId(int position) {
        return position;
    }
    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @NonNull
    @Override
    public CTTHveViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rv_ctthdkh_item, parent, false);
        return new CTTHveViewHolder(view);
    }

    public class CTTHveViewHolder extends RecyclerView.ViewHolder{
        TextView txtGheOrBapNuoc, position;
        ImageView btnHuy;
        public CTTHveViewHolder(@NonNull View itemView) {
            super(itemView);
            txtGheOrBapNuoc = itemView.findViewById(R.id.txtGheOrBapNuoc);
            position = itemView.findViewById(R.id.position);
            btnHuy = itemView.findViewById(R.id.btnHuy);
        }
    }
}
