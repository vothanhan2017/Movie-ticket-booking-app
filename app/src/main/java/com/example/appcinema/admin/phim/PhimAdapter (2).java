package com.example.appcinema.admin.phim;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.appcinema.R;
import com.example.appcinema.admin.khachhang.KhachHangAdminActivity;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.orhanobut.dialogplus.DialogPlus;
import com.orhanobut.dialogplus.ViewHolder;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class PhimAdapter extends FirebaseRecyclerAdapter<Phim ,PhimAdapter.PhimViewHolder> {
    Context mcontext;
    Activity activity;

    PhimAdminFragment phimAdminFragment;



    public PhimAdapter(@NonNull FirebaseRecyclerOptions<Phim> options, Context context,Activity activity, PhimAdminFragment phimAdminFragment) {
        super(options);
        mcontext=context;
        this.activity=activity;
        this.phimAdminFragment=phimAdminFragment;
    }

    @Override
    protected void onBindViewHolder(@NonNull PhimViewHolder holder, @SuppressLint("RecyclerView") int position, @NonNull Phim model) {
        Glide.with(holder.imageFilm.getContext())
                .load(model.getAnhPhim())
                .placeholder(R.drawable.ic_launcher_foreground)
                .optionalCenterCrop()
                .into(holder.imageFilm);
        holder.phim_txt.setText(String.valueOf(position+1));
        holder.nameFilm_txt.setText(model.getTenPhim());
        holder.theLoai_txt.setText(model.getTheLoai());
        holder.thoiLuong_txt.setText(String.valueOf(model.thoiLuong));

        holder.detailFilm_txt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fragmentManager = ( (AppCompatActivity) mcontext).getSupportFragmentManager();

                ChiTietPhimFragment chiTietPhimFragment = new ChiTietPhimFragment();
                Bundle b = new Bundle();
                b.putSerializable("phim", model);
                chiTietPhimFragment.setArguments(b);

                fragmentManager.beginTransaction().replace(R.id.adminMain_frame, chiTietPhimFragment).commit();
            }
        });
        holder.ivEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference();
                DatabaseReference phimRef = databaseReference.child("phim");

                AlertDialog.Builder alertDialog = new AlertDialog.Builder(activity);
                alertDialog.setTitle("Thêm mới");
                LayoutInflater inflater = phimAdminFragment.getLayoutInflater();
                View dialogView = inflater.inflate(R.layout.dialog_add_phim,null);
                alertDialog.setView(dialogView);
                EditText edAvatar = (EditText) dialogView.findViewById(R.id.edAvatar);
                EditText edDaodien = (EditText) dialogView.findViewById(R.id.edDaodien);
                EditText edTenphim = (EditText) dialogView.findViewById(R.id.edTenphim);
                EditText edTheloai = (EditText) dialogView.findViewById(R.id.edTheloai);
                EditText edThoiluong = (EditText) dialogView.findViewById(R.id.edThoiluong);
                EditText edNgaychieu = (EditText) dialogView.findViewById(R.id.edNgaychieu);
                EditText edDotuoi = (EditText) dialogView.findViewById(R.id.edDotuoi);
                EditText edGiatien = (EditText) dialogView.findViewById(R.id.edGiatien);
                EditText edTomtat = (EditText) dialogView.findViewById(R.id.edTomtat);
                EditText edTrailer = (EditText) dialogView.findViewById(R.id.edTrailer);

                edAvatar.setText(model.getAnhPhim());
                edDaodien.setText(model.getDaoDien());
                edTenphim.setText(model.getTenPhim());
                edTheloai.setText(model.getTheLoai());
                edThoiluong.setText(String.valueOf(model.getThoiLuong()));
                edNgaychieu.setText(model.getNgayChieu());
                edDotuoi.setText(String.valueOf(model.getDoTuoi()));
                edGiatien.setText(String.valueOf(model.getGiaTien()));
                edTomtat.setText(model.getTomTat());
                edTrailer.setText(model.getTrailer());

                alertDialog.setPositiveButton("Đồng ý", (dialog, which) -> {
                            String avatar = edAvatar.getText().toString();
                            String daoDien = edDaodien.getText().toString();
                            String name = edTenphim.getText().toString();
                            String theLoai = edTheloai.getText().toString();
                            int thoiLuong = Integer.parseInt(edThoiluong.getText().toString());
                            String ngayChieu = edNgaychieu.getText().toString();
                            int doTuoi = Integer.parseInt(edDotuoi.getText().toString());
                            double giaTien = Double.parseDouble(edGiatien.getText().toString());
                            String tomTat = edTomtat.getText().toString();
                            String traiLer = edTrailer.getText().toString();

                            if (name.isEmpty() || avatar.isEmpty() || daoDien.isEmpty() || theLoai.isEmpty() || ngayChieu.isEmpty() || tomTat.isEmpty() || traiLer.isEmpty()) {
                                Toast.makeText(activity, "Cập nhật dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show();
                            }
                            else {

                                phimRef.orderByChild("tenPhim").addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        if(snapshot.exists()){
                                            for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                                                Phim phim = dataSnapshot.getValue(Phim.class);
                                                if(phim.getTrailer().equals(traiLer)) {
                                                    Toast.makeText(mcontext, "Không được trùng trailer", Toast.LENGTH_SHORT).show();
                                                    edTrailer.setError("Không được trùng trailer");
                                                }
                                                if(phim.getTomTat().equals(tomTat)) {
                                                    Toast.makeText(mcontext, "Không được trùng tóm tắt", Toast.LENGTH_SHORT).show();
                                                    edTomtat.setError("Không được trùng tóm tắt");
                                                }
                                                if(phim.getAnhPhim().equals(avatar)){
                                                    Toast.makeText(mcontext, "Không được trùng ảnh phim", Toast.LENGTH_SHORT).show();
                                                    edAvatar.setError("Không được trùng ảnh phim");
                                                }
                                            }
                                        }
                                        if(edTrailer.getError() == null
                                                && edTomtat.getError() == null
                                                && edAvatar.getError() == null)
                                        {
                                            Phim phim = new Phim(avatar, name, theLoai, thoiLuong, daoDien, doTuoi, giaTien, ngayChieu, tomTat, traiLer);

                                            //Phim => map
                                            Map<String, Object> map = new HashMap<>();
                                            Class<?> clazz = phim.getClass();
                                            Field[] fields = clazz.getDeclaredFields();
                                            for (Field field : fields) {
                                                field.setAccessible(true);
                                                try {
                                                    Object value = field.get(phim);
                                                    map.put(field.getName(), value);
                                                } catch (IllegalAccessException e) {
                                                }
                                            }
                                            phimRef.child(getRef(position).getKey()).updateChildren(map).addOnSuccessListener(new OnSuccessListener<Void>() {
                                                @Override
                                                public void onSuccess(Void unused) {
                                                    Toast.makeText(activity, "Cập nhật thành công", Toast.LENGTH_SHORT).show();

                                                    notifyItemChanged(position);
                                                    dialog.dismiss();
                                                }
                                            });
                                        }
                                    }

                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {}
                                });
                            }
                        }
                );
                alertDialog.setNegativeButton("Hủy", (dialog,which) -> {
                    dialog.dismiss();
                });
                alertDialog.create();
                alertDialog.show();
            }
        });

        holder.ivDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                builder.setTitle("Chắc chưa");
                builder.setPositiveButton("Rồi", (dialog, which) -> {
                    FirebaseDatabase .getInstance().getReference().child("phim")
                            .child(getRef(position).getKey()).removeValue();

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
    public PhimViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_layout_film,parent,false);
        return new PhimViewHolder(view);
    }

    public class PhimViewHolder extends RecyclerView.ViewHolder{
        ImageView imageFilm;
        TextView phim_txt,nameFilm_txt,theLoai_txt,thoiLuong_txt,detailFilm_txt;

        ImageView ivDelete,ivEdit;

        public PhimViewHolder(@NonNull View itemView) {
            super(itemView);
            imageFilm=itemView.findViewById(R.id.imageFilm);
            phim_txt=itemView.findViewById(R.id.phim_txt);
            nameFilm_txt=itemView.findViewById(R.id.nameFilm_txt);
            theLoai_txt=itemView.findViewById(R.id.theLoai_txt);
            thoiLuong_txt=itemView.findViewById(R.id.thoiLuong_txt);
            detailFilm_txt=itemView.findViewById(R.id.detailFilm_txt);

            ivDelete=itemView.findViewById(R.id.ivDelete);
            ivEdit=itemView.findViewById(R.id.ivEdit);
        }
    }


}
