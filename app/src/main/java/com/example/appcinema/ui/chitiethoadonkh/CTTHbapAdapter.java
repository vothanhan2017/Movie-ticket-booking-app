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
import com.example.appcinema.admin.bap.Bap;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.hoadon_bap.HoaDon_Bap;
import com.example.appcinema.admin.ve.Ve;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class CTTHbapAdapter extends FirebaseRecyclerAdapter<HoaDon_Bap, CTTHbapAdapter.CTTHbapViewHolder> {
    Context context;
    TextView tongCongBap, soLuongBap, tongTien;
    String keyHoaDon;
    public CTTHbapAdapter(@NonNull FirebaseRecyclerOptions<HoaDon_Bap> options, Context context, String keyHoaDon, TextView tongCongBap, TextView soLuongBap, TextView tongTien) {
        super(options);
        this.context = context;
        this.tongCongBap = tongCongBap;
        this.tongTien = tongTien;
        this.soLuongBap = soLuongBap;
        this.keyHoaDon = keyHoaDon;
    }

    @Override
    protected void onBindViewHolder(@NonNull CTTHbapViewHolder holder, int position, @NonNull HoaDon_Bap model) {
        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference hoaDonBapRef = mDatabase.child("hoadon_bap");
        DatabaseReference hoaDonRef = mDatabase.child("hoadon");

        DatabaseReference posi = getRef(position);
        String keyHDB = posi.getKey();
        HoaDon_Bap hoaDonBap = model;

        holder.position.setText((position + 1) + "");
        holder.txtGheOrBapNuoc.setText(hoaDonBap.getViBap());
        holder.soLuongMoiLoai.setText(hoaDonBap.getSoLuong()+"");
        holder.giaTienMoiLoai.setText(hoaDonBap.getTongGiaTien()+"");

        hoaDonRef.child(keyHoaDon).child("trangThai").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    if(snapshot.getValue(String.class).equals("Chua thanh toan"))
                        holder.btnHuy.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                double tongCongBapHD = Double.parseDouble(tongCongBap.getText().toString());
                                double tongTienHD = Double.parseDouble(tongTien.getText().toString());
                                int soLuongBapHD = Integer.parseInt(soLuongBap.getText().toString());

                                soLuongBapHD = soLuongBapHD - hoaDonBap.getSoLuong();
                                tongCongBapHD = tongCongBapHD - hoaDonBap.getTongGiaTien();
                                tongTienHD = tongTienHD - hoaDonBap.getTongGiaTien();

                                hoaDonRef.child(keyHoaDon).child("soLuongBap").setValue(soLuongBapHD);
                                hoaDonRef.child(keyHoaDon).child("tongGiaTien").setValue(tongTienHD);

                                soLuongBap.setText(soLuongBapHD+"");
                                tongTien.setText(tongTienHD+"");
                                tongCongBap.setText(tongCongBapHD+"");

                                hoaDonBapRef.child(keyHDB).removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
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
    public CTTHbapViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rv_ctthdkh_item, parent, false);
        return new CTTHbapViewHolder(view);
    }

    public class CTTHbapViewHolder extends RecyclerView.ViewHolder{
        TextView txtGheOrBapNuoc, giaTienMoiLoai, soLuongMoiLoai, position;
        ImageView btnHuy;
        public CTTHbapViewHolder(@NonNull View itemView) {
            super(itemView);
            txtGheOrBapNuoc = itemView.findViewById(R.id.txtGheOrBapNuoc);
            giaTienMoiLoai = itemView.findViewById(R.id.giaTienMoiLoai);
            soLuongMoiLoai = itemView.findViewById(R.id.soLuongMoiLoai);
            position = itemView.findViewById(R.id.position);
            btnHuy = itemView.findViewById(R.id.btnHuy);
        }
    }
}
