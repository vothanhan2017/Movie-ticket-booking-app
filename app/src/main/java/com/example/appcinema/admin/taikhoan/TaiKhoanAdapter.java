package com.example.appcinema.admin.taikhoan;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.R;
import com.example.appcinema.admin.khachhang.KhachHangAdminActivity;
import com.example.appcinema.admin.phim.Phim;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.ktx.Firebase;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class TaiKhoanAdapter extends FirebaseRecyclerAdapter<TaiKhoan, TaiKhoanAdapter.TaiKhoanViewHolder> {

    Context mContext;
    Activity activity;
    TaiKhoanAdminFragment taiKhoanAdminFragment;
    public TaiKhoanAdapter(@NonNull FirebaseRecyclerOptions<TaiKhoan> options, Context context, Activity activity,TaiKhoanAdminFragment taiKhoanAdminFragment) {
        super(options);
        mContext = context;
        this.activity=activity;
        this.taiKhoanAdminFragment=taiKhoanAdminFragment;
    }

    @Override
    protected void onBindViewHolder(@NonNull TaiKhoanViewHolder holder, @SuppressLint("RecyclerView") int position, @NonNull TaiKhoan model) {
        holder.taikhoan_txt.setText(String.valueOf(position+1));
        holder.phonenumber_txt.setText(model.getSoDT());
        holder.password_txt.setText(model.getMatKhau());
        if (model.isTrangThaiKhoa()){
            holder.status_txt.setText("Khóa");
        }
        else {
            holder.status_txt.setText("Hoạt động");
        }


        holder.button_detail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(mContext, KhachHangAdminActivity.class);
                i.putExtra("soDT", model.getSoDT());
                mContext.startActivity(i);
            }
        });
        holder.deleteBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                builder.setTitle("Bạn có chắc muốn xóa tài khoản ?");
                builder.setPositiveButton("Rồi", (dialog, which) -> {
                    FirebaseDatabase.getInstance().getReference().child("taikhoan")
                            .child(getRef(position).getKey()).removeValue();
                    Toast.makeText(activity, "Delete Success", Toast.LENGTH_SHORT).show();
                });
                builder.setNegativeButton("Chưa", (dialog, which) -> {
                    Toast.makeText(activity, "Delete Fail", Toast.LENGTH_SHORT).show();
                });
                builder.show();
            }
        });

        holder.updateStatusBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference();
                DatabaseReference taikhoanRef = databaseReference.child("taikhoan");

                taikhoanRef.child(getRef(position).getKey()).child("trangThaiKhoa").addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if(snapshot.exists()){
                            Boolean trangThaiKhoa = snapshot.getValue(Boolean.class);
                            if(trangThaiKhoa)
                                taikhoanRef.child(getRef(position).getKey()).child("trangThaiKhoa").setValue(false);
                            else
                                taikhoanRef.child(getRef(position).getKey()).child("trangThaiKhoa").setValue(true);
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

            }
        });

    }

    @NonNull
    @Override
    public TaiKhoanViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.rv_taikhoan_ad_item,parent,false);
        return new TaiKhoanViewHolder(view);

    }

    public class TaiKhoanViewHolder extends RecyclerView.ViewHolder {
        TextView phonenumber_txt,password_txt,taikhoan_txt,button_detail,status_txt;
        Button updateStatusBtn,deleteBtn;


        public TaiKhoanViewHolder(@NonNull View itemView) {
            super(itemView);
            phonenumber_txt=itemView.findViewById(R.id.phonenumber_txt);
            password_txt=itemView.findViewById(R.id.password_txt);
            taikhoan_txt=itemView.findViewById(R.id.taikhoan_txt);
            button_detail=itemView.findViewById(R.id.button_detail);
            status_txt=itemView.findViewById(R.id.status_txt);
            updateStatusBtn=itemView.findViewById(R.id.updateStatusBtn);
            deleteBtn=itemView.findViewById(R.id.deleteBtn);
        }
    }

}
