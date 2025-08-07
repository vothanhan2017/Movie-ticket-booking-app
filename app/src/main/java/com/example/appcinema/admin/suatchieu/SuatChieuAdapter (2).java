package com.example.appcinema.admin.suatchieu;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.R;
import com.example.appcinema.admin.hoadon_bap.HoaDon_Bap;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.phim.PhimAdminFragment;
import com.example.appcinema.admin.rap.RapAdapter;
import com.example.appcinema.admin.rap.RapAdminFragment;
import com.example.appcinema.admin.rap.RapAndKey;
import com.example.appcinema.admin.ve.Ve;
import com.example.appcinema.admin.ve.VeAndKey;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.orhanobut.dialogplus.DialogPlus;
import com.orhanobut.dialogplus.ViewHolder;

import java.util.List;

public class SuatChieuAdapter extends RecyclerView.Adapter<SuatChieuAdapter.SuatChieuViewHolder> {
    Context mcontext;
    Activity activity;

    SuatChieuAdminFragment suatChieuAdminFragment;
    List<SuatChieuAndKey> suatChieuAndKeyList;


    public SuatChieuAdapter(Context mcontext, Activity activity, SuatChieuAdminFragment suatChieuAdminFragment, List<SuatChieuAndKey> suatChieuAndKeyList) {
        this.mcontext = mcontext;
        this.activity = activity;
        this.suatChieuAdminFragment = suatChieuAdminFragment;
        this.suatChieuAndKeyList = suatChieuAndKeyList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public SuatChieuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_layout_suatchieu, parent, false);
        return new SuatChieuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SuatChieuViewHolder holder,  @SuppressLint("RecyclerView") int position) {
    SuatChieuAndKey suatChieuAndKey = suatChieuAndKeyList.get(position);
    SuatChieu suatChieu = suatChieuAndKey.getSuatChieu();
    String suatChieuKey = suatChieuAndKey.getKey();

    holder.suatchieu_txt.setText(String.valueOf(position +1));
    holder.maPhim_txt.setText(suatChieu.getMaPhim());
    holder.gioBatDau_txt.setText(suatChieu.getGioBatDau());
    holder.gioBatDau_txt.setText(suatChieu.getGioBatDau());

        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference veRef = mDatabase.child("ve");
        DatabaseReference hoadonRef = mDatabase.child("hoadon");
        DatabaseReference hoadonbapRef = mDatabase.child("hoadon_bap");
        DatabaseReference hoadonnuocRef = mDatabase.child("hoadon_nuoc");


        holder.suatchieuDetail_txt.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            DialogPlus a = DialogPlus.newDialog(mcontext)
                    .setContentHolder(new ViewHolder(R.layout.fragment_chi_tiet_suat_chieu))
                    .setExpanded(true, 1600)
                    .setGravity(Gravity.TOP)
                    .create();
            a.show();
        }
    });
    holder.ivDelete.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            builder.setTitle("Chắc chưa ?");
            builder.setPositiveButton("Rồi", (dialog,which) -> {
                veRef.orderByChild("maSuat").equalTo(suatChieuKey).addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists())
                        {
                            for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                Ve ve = dataSnapshot.getValue(Ve.class);

                                hoadonRef.child(ve.getMaHD()).removeValue();
                                hoadonbapRef.orderByChild("maHD").equalTo(ve.getMaHD()).addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        if (snapshot.exists())
                                        {
                                            for (DataSnapshot dataSnapshot1 : snapshot.getChildren())
                                            {
                                                String maHDB = dataSnapshot1.getKey();
                                                hoadonbapRef.child(maHDB).removeValue();
                                            }
                                        }
                                    }
                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {
                                    }
                                });
                                hoadonnuocRef.orderByChild("maHD").equalTo(ve.getMaHD()).addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        if(snapshot.exists()){
                                            for (DataSnapshot dataSnapshot2 : snapshot.getChildren()){
                                                String maHDN = dataSnapshot2.getKey();
                                                hoadonnuocRef.child(maHDN).removeValue();
                                            }
                                        }
                                    }

                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {

                                    }
                                });
                                veRef.child(dataSnapshot.getKey()).removeValue();
                                mDatabase.child(suatChieuKey).removeValue();
                            }
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {}
                });

                FirebaseDatabase.getInstance().getReference().child("ve")
                        .child(suatChieuKey).removeValue();
                suatChieuAndKeyList.remove(position);
                notifyItemRemoved(position);

                Toast.makeText(mcontext, "Delete Success", Toast.LENGTH_SHORT).show();
            });
            builder.setNegativeButton("Chưa", (dialog, which) -> {
                Toast.makeText(mcontext, "Delete Fail", Toast.LENGTH_SHORT).show();
            });
            builder.show();
        }
    });

    }

    @Override
    public int getItemCount() {
        return suatChieuAndKeyList.size();
    }

    public class SuatChieuViewHolder extends RecyclerView.ViewHolder{
        TextView suatchieu_txt;
        TextView maPhim_txt,gioBatDau_txt,ngayChieu_txt,suatchieuDetail_txt;
        ImageView ivDelete,ivEdit;
        public SuatChieuViewHolder(@NonNull View itemView) {
            super(itemView);
            suatchieu_txt = itemView.findViewById(R.id.suatchieu_txt);
            maPhim_txt=itemView.findViewById(R.id.maPhim_txt);
            gioBatDau_txt=itemView.findViewById(R.id.gioBatDau_txt);
            ngayChieu_txt=itemView.findViewById(R.id.ngayChieu_txt);
            suatchieuDetail_txt=itemView.findViewById(R.id.suatchieuDetail_txt);
            ivDelete = itemView.findViewById(R.id.ivDelete);
            ivEdit=itemView.findViewById(R.id.ivEdit);
        }
    }
}
