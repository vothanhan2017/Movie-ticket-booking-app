package com.example.appcinema.admin.hoadon;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.R;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.orhanobut.dialogplus.DialogPlus;
import com.orhanobut.dialogplus.ViewHolder;

public class HoaDonAdapter extends FirebaseRecyclerAdapter<HoaDon,HoaDonAdapter.HoaDonViewHolder> {

    Context mcontext;

    Activity activity;
    HoaDonAdminFragment hoaDonAdminFragment;
    public HoaDonAdapter(@NonNull FirebaseRecyclerOptions<HoaDon> options, Context context, Activity activity, HoaDonAdminFragment hoaDonAdminFragment) {
        super(options);
        mcontext=context;
        this.activity=activity;
        this.hoaDonAdminFragment=hoaDonAdminFragment;
    }

    @Override
    protected void onBindViewHolder(@NonNull HoaDonViewHolder holder,  @SuppressLint("RecyclerView") int position, @NonNull HoaDon model) {

        String hoaDonKey = getRef(position).getKey();
        HoaDon hoaDon = model;
        DatabaseReference posi = getRef(position);

        holder.hoaDon_txt.setText(String.valueOf(position+1));
        holder.phonenumber_txt.setText(hoaDon.getSoDT());
        holder.ngayDat_txt.setText(hoaDon.getNgayDat());
        holder.tongGiaTien_txt.setText(String.valueOf(hoaDon.getTongGiaTien()));
        holder.trangThai_txt.setText(hoaDon.trangThai);

        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference khachhangRef = mDatabase.child("khachhang");
        DatabaseReference veRef = mDatabase.child("ve");

        holder.deTailHoaDon_txt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DialogPlus a = DialogPlus.newDialog(mcontext)
                        .setContentHolder(new ViewHolder(R.layout.fragment_chi_tiet_hoa_don))
                        .setExpanded(true, 1600)
                        .setGravity(Gravity.TOP)
                        .create();
                a.show();
            }
        });
        if (hoaDon.trangThai.equals("Chua thanh toan"))
        {
            holder.trangThai_txt.setTextColor(Color.RED);
        }
        else {
            holder.trangThai_txt.setTextColor(Color.GREEN);
        }

        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                builder.setTitle("Chắc chưa");
                builder.setPositiveButton("Rồi", (dialog, which) -> {

                    veRef.orderByChild("maHD").equalTo(posi.getKey()).addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if (snapshot.exists()){
                                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                                        veRef.child(dataSnapshot.getKey()).removeValue();
                                }
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {
                        }
                    });


                    FirebaseDatabase .getInstance().getReference().child("hoadon")
                            .child(posi.getKey()).removeValue();

                    notifyItemRemoved(position);
                    notifyDataSetChanged();

                    Toast.makeText(activity, "Delete Success", Toast.LENGTH_SHORT).show();
                });
                builder.setNegativeButton("Chưa", (dialog, which) -> {
                    Toast.makeText(activity, "Delete Fail", Toast.LENGTH_SHORT).show();
                });
                builder.show();
            }
        });
    }

    @NonNull
    @Override
    public HoaDonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_layout_hoadon,parent,false);
        return  new HoaDonViewHolder(view);
    }

    public class HoaDonViewHolder extends RecyclerView.ViewHolder{

        TextView hoaDon_txt,phonenumber_txt,ngayDat_txt,tongGiaTien_txt,trangThai_txt,deTailHoaDon_txt;
        ImageView ivDelete;
        public HoaDonViewHolder(@NonNull View itemView)
        {
            super(itemView);
            hoaDon_txt=itemView.findViewById(R.id.hoaDon_txt);
            phonenumber_txt=itemView.findViewById(R.id.phonenumber_txt);
            ngayDat_txt=itemView.findViewById(R.id.ngayDat_txt);
            tongGiaTien_txt=itemView.findViewById(R.id.tongGiaTien_txt);
            trangThai_txt=itemView.findViewById(R.id.trangThai_txt);
            deTailHoaDon_txt=itemView.findViewById(R.id.deTailHoaDon_txt);

            ivDelete=itemView.findViewById(R.id.ivDelete);
        }
    }
}
