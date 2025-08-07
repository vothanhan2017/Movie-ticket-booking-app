package com.example.appcinema.admin.nuoc;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.appcinema.R;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.orhanobut.dialogplus.DialogPlus;
import com.orhanobut.dialogplus.ViewHolder;

import java.util.HashMap;
import java.util.Map;

public class NuocAdapter extends FirebaseRecyclerAdapter<Nuoc, NuocAdapter.NuocViewHolder> {
    Context context;
    public NuocAdapter(@NonNull FirebaseRecyclerOptions<Nuoc> options, Context context) {
        super(options);
        this.context =  context;
    }

    @Override
    protected void onBindViewHolder(@NonNull NuocViewHolder holder, @SuppressLint("RecyclerView") int position, @NonNull Nuoc model) {
        Glide.with(context).load(model.getAnhNuoc()).into(holder.anhNuoc);
        holder.tenNuoc.setText(model.getTenNuoc());
        holder.giaTien.setText(String.valueOf(model.getGiaTien()));

        DatabaseReference posi = getRef(position);

        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final DialogPlus dialogPlus = DialogPlus.newDialog(context)
                        .setContentHolder(new ViewHolder(R.layout.updatenuoc))
                        .setExpanded(true,1400)
                        .create();

                View view = dialogPlus.getHolderView();

                EditText tenNuoc = view.findViewById(R.id.edtTenNuoc);
                EditText giaTien = view.findViewById(R.id.edtGiaTien);
                EditText anhNuoc = view.findViewById(R.id.edtAnhNuoc);

                Button btnUpdate = view.findViewById(R.id.btnUpdate);

                tenNuoc.setText(model.getTenNuoc());
                giaTien.setText(String.valueOf(model.getGiaTien()));
                anhNuoc.setText(model.getAnhNuoc());

                dialogPlus.show();

                btnUpdate.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Map<String, Object> map = new HashMap<>();
                        map.put("tenNuoc",tenNuoc.getText().toString());
                        map.put("giaTien",Double.parseDouble(giaTien.getText().toString()));
                        map.put("anhNuoc",anhNuoc.getText().toString());
                        FirebaseDatabase.getInstance().getReference().child("nuoc")
                                .child(posi.getKey()).updateChildren(map)
                                .addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {

                                        notifyItemChanged(position);

                                        Toast.makeText(context,"Cập nhật thành công",Toast.LENGTH_SHORT).show();
                                        dialogPlus.dismiss();
                                    }
                                })
                                .addOnFailureListener(new OnFailureListener() {
                                    @Override
                                    public void onFailure(@NonNull Exception e) {
                                        Toast.makeText(context,"Cập nhật thất bại",Toast.LENGTH_SHORT).show();
                                        dialogPlus.dismiss();
                                    }
                                });

                    }
                });
            }
        });
        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Bạn chắc chắn không?");
                builder.setMessage("Bạn sẽ xóa tất cả dữ liệu");

                builder.setPositiveButton("Xóa", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        FirebaseDatabase.getInstance().getReference().child("nuoc")
                                .child(posi.getKey()).removeValue();

                        notifyItemRemoved(position);
                        notifyDataSetChanged();
                    }
                });
                builder.setNegativeButton("Hủy", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(holder.tenNuoc.getContext(),"Đã hủy",Toast.LENGTH_SHORT).show();
                    }
                });
                builder.show();
            }
        });
    }

    @NonNull
    @Override
    public NuocViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.nuoc,parent,false);
        return new NuocViewHolder(view);
    }

    class NuocViewHolder extends RecyclerView.ViewHolder{
        ImageView anhNuoc;
        TextView tenNuoc, giaTien;
        Button btnDelete, btnEdit;

        public NuocViewHolder(@NonNull View itemView) {
            super(itemView);
            anhNuoc = itemView.findViewById(R.id.anhNuoc);
            tenNuoc = itemView.findViewById(R.id.tenNuoc);
            giaTien = itemView.findViewById(R.id.giaTien);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
