package com.example.appcinema.ui.chitiethoadonkh;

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
import com.example.appcinema.admin.hoadon_nuoc.HoaDon_Nuoc;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class CTTHnuocAdapter extends FirebaseRecyclerAdapter<HoaDon_Nuoc, CTTHnuocAdapter.CTTHnuocViewHolder> {
    Context context;
    TextView tongCongNuoc, soLuongNuoc, tongTien;
    String keyHoaDon;
    public CTTHnuocAdapter(@NonNull FirebaseRecyclerOptions<HoaDon_Nuoc> options, Context context, String keyHoaDon, TextView tongCongNuoc, TextView soLuongNuoc, TextView tongTien) {
        super(options);
        this.context = context;
        this.tongCongNuoc = tongCongNuoc;
        this.tongTien = tongTien;
        this.soLuongNuoc = soLuongNuoc;
        this.keyHoaDon = keyHoaDon;
    }

    @Override
    protected void onBindViewHolder(@NonNull CTTHnuocViewHolder holder, int position, @NonNull HoaDon_Nuoc model) {
        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference hoaDonNuocRef = mDatabase.child("hoadon_nuoc");
        DatabaseReference hoaDonRef = mDatabase.child("hoadon");

        DatabaseReference posi = getRef(position);
        String keyHDN = posi.getKey();
        HoaDon_Nuoc hoaDonNuoc = model;

        holder.position.setText((position + 1) + "");
        holder.txtGheOrBapNuoc.setText(hoaDonNuoc.getTenNuoc());
        holder.soLuongMoiLoai.setText(hoaDonNuoc.getSoLuong()+"");
        holder.giaTienMoiLoai.setText(hoaDonNuoc.getTongGiaTien()+"");


        hoaDonRef.child(keyHoaDon).child("trangThai").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    if(snapshot.getValue(String.class).equals("Chua thanh toan"))
                        holder.btnHuy.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                double tongCongNuocHD = Double.parseDouble(tongCongNuoc.getText().toString());
                                double tongTienHD = Double.parseDouble(tongTien.getText().toString());
                                int soLuongNuocHD = Integer.parseInt(soLuongNuoc.getText().toString());

                                soLuongNuocHD = soLuongNuocHD - hoaDonNuoc.getSoLuong();
                                tongCongNuocHD = tongCongNuocHD - hoaDonNuoc.getTongGiaTien();
                                tongTienHD = tongTienHD - hoaDonNuoc.getTongGiaTien();

                                hoaDonRef.child(keyHoaDon).child("soLuongNuoc").setValue(soLuongNuocHD);
                                hoaDonRef.child(keyHoaDon).child("tongGiaTien").setValue(tongTienHD);

                                soLuongNuoc.setText(soLuongNuocHD+"");
                                tongTien.setText(tongTienHD+"");
                                tongCongNuoc.setText(tongCongNuocHD+"");

                                hoaDonNuocRef.child(keyHDN).removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {
                                        Toast.makeText(context, "Hủy bắp thành công", Toast.LENGTH_SHORT).show();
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
    public CTTHnuocViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rv_ctthdkh_item, parent, false);
        return new CTTHnuocViewHolder(view);
    }

    public class CTTHnuocViewHolder extends RecyclerView.ViewHolder {
        TextView txtGheOrBapNuoc, giaTienMoiLoai, soLuongMoiLoai, position;
        ImageView btnHuy;

        public CTTHnuocViewHolder(@NonNull View itemView) {
            super(itemView);
            txtGheOrBapNuoc = itemView.findViewById(R.id.txtGheOrBapNuoc);
            giaTienMoiLoai = itemView.findViewById(R.id.giaTienMoiLoai);
            soLuongMoiLoai = itemView.findViewById(R.id.soLuongMoiLoai);
            position = itemView.findViewById(R.id.position);
            btnHuy = itemView.findViewById(R.id.btnHuy);
        }
    }
}
