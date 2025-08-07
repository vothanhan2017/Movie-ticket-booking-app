package com.example.appcinema.admin.rap;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.R;
import com.example.appcinema.admin.ghe.Ghe;
import com.example.appcinema.admin.phong.Phong;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RapAdapter extends RecyclerView.Adapter<RapAdapter.RapViewHolder> {
    Context mcontext;
    Activity activity;
    RapAdminFragment rapAdminFragment;
    List<RapAndKey> rapAndKeyList;

    public RapAdapter(Context mcontext, Activity activity, RapAdminFragment rapAdminFragment, List<RapAndKey> rapAndKeyList) {
        this.mcontext = mcontext;
        this.activity = activity;
        this.rapAdminFragment = rapAdminFragment;
        this.rapAndKeyList = rapAndKeyList;
        notifyDataSetChanged();
    }


    @NonNull
    @Override
    public RapViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.admin_layout_rap, parent, false);
        return new RapViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RapViewHolder holder, @SuppressLint("RecyclerView") int position) {
        RapAndKey rapAndKey = rapAndKeyList.get(position);
        Rap rap = rapAndKey.getRap();
        String rapKey = rapAndKey.getKey();

        holder.rap_txt.setText(String.valueOf(position + 1));
        holder.sdtRap_txt.setText(rap.getSoDTRap());
        holder.gioMoCua_txt.setText(rap.getGioMoCua());
        holder.gioDongCua_txt.setText(rap.getGioDongCua());
        holder.quan_txt.setText(rap.getQuanRap());
        holder.thanhPhoRap_txt.setText(rap.getThanhPhoRap());


        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference phongRef = mDatabase.child("phong");
        DatabaseReference gheRef = mDatabase.child("ghe");

        String maRap = rapKey;

        holder.rapDetail_txt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FragmentManager fragmentManager = ((AppCompatActivity) mcontext).getSupportFragmentManager();
                ChiTietRapFragment chiTietRapFragment = new ChiTietRapFragment();
                Bundle b = new Bundle();
                b.putSerializable("rap", rap);
                b.putString("rapKey", rapKey);
                chiTietRapFragment.setArguments(b);
                fragmentManager.beginTransaction().replace(R.id.adminMain_frame, chiTietRapFragment).commit();
            }
        });


        holder.ivEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference();
                DatabaseReference rapRef = databaseReference.child("rap");

                AlertDialog.Builder alertDialog = new AlertDialog.Builder(activity);
                alertDialog.setTitle("Thêm mới");
                LayoutInflater inflater = rapAdminFragment.getLayoutInflater();
                View dialogView = inflater.inflate(R.layout.dialog_add_rap, null);
                alertDialog.setView(dialogView);
                alertDialog.setCancelable(false);

                EditText edSDT = (EditText) dialogView.findViewById(R.id.edSDT);
                EditText edEmailRap = (EditText) dialogView.findViewById(R.id.edEmailRap);
                EditText edGioMoCua = (EditText) dialogView.findViewById(R.id.edGioMoCua);
                EditText edGioDongCua = (EditText) dialogView.findViewById(R.id.edGioDongCua);
                EditText edNgayThanhLap = (EditText) dialogView.findViewById(R.id.edNgayThanhLap);
                EditText edQuan = (EditText) dialogView.findViewById(R.id.edQuan);
                EditText edThanhPhoRap = (EditText) dialogView.findViewById(R.id.edThanhPhoRap);
                EditText edDoanhThu = (EditText) dialogView.findViewById(R.id.edDoanhThu);
                EditText edSoPhong = (EditText) dialogView.findViewById(R.id.edSoPhong);
                EditText edSoGhe = (EditText) dialogView.findViewById(R.id.edSoGhe);
                EditText edSoHang = (EditText) dialogView.findViewById(R.id.edSoHang);

                edSDT.setText(rap.getSoDTRap());
                edEmailRap.setText(rap.getEmailRap());
                edGioMoCua.setText(rap.getGioMoCua());
                edGioDongCua.setText(rap.getGioDongCua());
                edNgayThanhLap.setText(rap.getNgayThanhLap());
                edQuan.setText(rap.getQuanRap());
                edThanhPhoRap.setText(rap.getThanhPhoRap());
                edDoanhThu.setText(String.valueOf(rap.doanhThuRap));

                DatabaseReference phonRef = databaseReference.child("phong");
                phonRef.orderByChild("maRap").equalTo(rapKey).addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        // snapshot.getChildrenCount();
                        edSoPhong.setText(snapshot.getChildrenCount() + "");
                        if (snapshot.exists()) {
                            for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                edSoGhe.setText(dataSnapshot.getValue(Phong.class).getSoLuongGhe() + "");
                                edSoHang.setText(dataSnapshot.getValue(Phong.class).getSoLuongHang() + "");
                                break;
                            }
                        } else {
                            edSoGhe.setText("0");
                            edSoHang.setText("0");
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

                alertDialog.setPositiveButton("Đồng ý", (dialog, which) -> {
                            String sdt = edSDT.getText().toString();
                            String email = edEmailRap.getText().toString();
                            String gioMoCua = edGioMoCua.getText().toString();
                            String gioDongCua = edGioDongCua.getText().toString();
                            String ngayThanhLap = edNgayThanhLap.getText().toString();
                            String quan = edQuan.getText().toString();
                            String thanhPhoRap = edThanhPhoRap.getText().toString();
                            double doanhThu = Double.parseDouble(edDoanhThu.getText().toString());
                            int soPhong = Integer.parseInt(edSoPhong.getText().toString());
                            int soGhe = Integer.parseInt(edSoGhe.getText().toString());
                            int soHang = Integer.parseInt(edSoHang.getText().toString());

                            if (sdt.isEmpty() || email.isEmpty() || gioMoCua.isEmpty() || quan.isEmpty() || thanhPhoRap.isEmpty() || soPhong < 0 || soGhe < 0 || soHang < 0)
                            {
                                Toast.makeText(mcontext, "Cập nhật dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show();
                            }
                            if (sdt.length() != 10) {
                                Toast.makeText(mcontext, "SDT không hợp lệ", Toast.LENGTH_SHORT).show();
                            }
                            if (gioMoCua.length() > 5 && gioDongCua.length() >5)
                            {
                                Toast.makeText(mcontext, "Giờ mở cửa hoặc đóng cửa không hợp lệ", Toast.LENGTH_SHORT).show();
                            }
                            if (email.contains("~") || email.contains("`") || email.contains("!") || email.contains("#") || email.contains("%") || email.contains("^") || email.contains("&") || email.contains("*") || email.contains("(") || email.contains(")") || email.contains("-") || email.contains("+") || email.contains("=") || email.contains(":") || email.contains(";") || email.contains("'")||email.contains(",")||email.contains("<") || email.contains(">") || email.contains("/") ||email.contains("?"))
                            {
                                Toast.makeText(mcontext, "Email không hợp lệ", Toast.LENGTH_SHORT).show();
                            }

                            else {
                                Rap rapEdit = new Rap(doanhThu, email, gioDongCua, gioMoCua, ngayThanhLap, quan, sdt, thanhPhoRap);
                                //=================================
                                phongRef.orderByChild("maRap")
                                        .equalTo(maRap)
                                        .addListenerForSingleValueEvent(new ValueEventListener() {
                                            @Override
                                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                                if (snapshot.exists()) {
                                                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                                        gheRef.orderByChild("maRap").equalTo(maRap)
                                                                .addListenerForSingleValueEvent(new ValueEventListener() {
                                                                    @Override
                                                                    public void onDataChange(@NonNull DataSnapshot snapshot1) {
                                                                        if (snapshot1.exists()) {
                                                                            for (DataSnapshot dataSnapshot1 : snapshot1.getChildren()) {

                                                                                if (dataSnapshot1.getValue(Ghe.class).getMaPhong()
                                                                                        .equals(dataSnapshot.getKey())) {
                                                                                    gheRef.child(dataSnapshot1.getKey()).removeValue();
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    @Override
                                                                    public void onCancelled(@NonNull DatabaseError error) {
                                                                    }
                                                                });

                                                        phongRef.child(dataSnapshot.getKey()).removeValue();
                                                    }
                                                }
                                                //========
                                                if(!maRap.isEmpty()) {
                                                    for (int index = 0; index < soPhong; index++) {
                                                        Phong phong = new Phong(rapKey, soGhe, soHang);
                                                        DatabaseReference phongRefPush = phongRef.push();
                                                        phongRefPush.setValue(phong).addOnSuccessListener(new OnSuccessListener<Void>() {
                                                            @Override
                                                            public void onSuccess(Void unused) {
                                                                for (int hang = 1; hang <= soHang; hang++) {
                                                                    for (int sttGhe = 1; sttGhe <= soGhe / soHang; sttGhe++) {
                                                                        String hangInLetter = String.valueOf((char) (hang + 'A' - 1));
                                                                        Ghe ghe = new Ghe();
                                                                        if (soGhe % soHang > 0 && sttGhe == soGhe / soHang && hang == soHang) {
                                                                            for (int sttGheDu = sttGhe;
                                                                                 sttGheDu <= (sttGhe + (soGhe % soHang)); sttGheDu++) {
                                                                                ghe = new Ghe(phongRefPush.getKey(), rapKey,
                                                                                        String.valueOf(sttGheDu), String.valueOf(hangInLetter));
                                                                                gheRef.push().setValue(ghe);
                                                                            }
                                                                        } else {
                                                                            ghe = new Ghe(phongRefPush.getKey(), rapKey,
                                                                                    String.valueOf(sttGhe), String.valueOf(hangInLetter));
                                                                            gheRef.push().setValue(ghe);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        });
                                                    }
                                                }
                                            }
                                            @Override
                                            public void onCancelled(@NonNull DatabaseError error) {

                                            }
                                        });


                                //Phim => map
                                Map<String, Object> map = new HashMap<>();
                                Class<?> clazz = rapEdit.getClass();
                                Field[] fields = clazz.getDeclaredFields();
                                for (Field field : fields) {
                                    field.setAccessible(true);
                                    try {
                                        Object value = field.get(rapEdit);
                                        map.put(field.getName(), value);
                                    } catch (IllegalAccessException e) {
                                    }
                                }

                                rapRef.child(rapKey).updateChildren(map).addOnSuccessListener(new OnSuccessListener<Void>() {
                                    @Override
                                    public void onSuccess(Void unused) {
                                        Toast.makeText(activity, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
                                        rapAndKeyList.set(position, new RapAndKey(rapKey, rapEdit));
                                        notifyItemChanged(position);
                                        //dialog.dismiss();
                                    }
                                });
                            }
                        }
                );
                alertDialog.setNegativeButton("Hủy", (dialog, which) -> {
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
                builder.setPositiveButton("Rồi", (dialog, which) ->
                {

                    phongRef.orderByChild("maRap")
                            .equalTo(maRap)
                            .addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot snapshot) {
                                    if (snapshot.exists()) {
                                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {

                                            gheRef.orderByChild("maRap").equalTo(maRap)
                                                    .addListenerForSingleValueEvent(new ValueEventListener() {
                                                        @Override
                                                        public void onDataChange(@NonNull DataSnapshot snapshot1) {
                                                            if (snapshot1.exists()) {
                                                                Log.e("aloRA2", snapshot1.getChildrenCount() + "");
                                                                for (DataSnapshot dataSnapshot1 : snapshot1.getChildren()) {

                                                                    if (dataSnapshot1.getValue(Ghe.class).getMaPhong()
                                                                            .equals(dataSnapshot.getKey())) {
                                                                        gheRef.child(dataSnapshot1.getKey()).removeValue();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        @Override
                                                        public void onCancelled(@NonNull DatabaseError error) {

                                                        }
                                                    });

                                            phongRef.child(dataSnapshot.getKey()).removeValue();
                                        }
                                    }
                                }

                                @Override
                                public void onCancelled(@NonNull DatabaseError error) {

                                }
                            });


                    FirebaseDatabase.getInstance().getReference().child("rap")
                            .child(rapKey).removeValue();
                    rapAndKeyList.remove(position);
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

    @Override
    public int getItemCount() {
        return rapAndKeyList.size();
    }

    public class RapViewHolder extends RecyclerView.ViewHolder {

        TextView rap_txt, sdtRap_txt, gioMoCua_txt, gioDongCua_txt, quan_txt, thanhPhoRap_txt, rapDetail_txt;
         Button ivEdit, ivDelete;


        public RapViewHolder(@NonNull View itemView) {
            super(itemView);
            rap_txt = itemView.findViewById(R.id.rap_txt);
            sdtRap_txt = itemView.findViewById(R.id.sdtRap_txt);
            gioMoCua_txt = itemView.findViewById(R.id.gioMoCua_txt);
            gioDongCua_txt = itemView.findViewById(R.id.gioDongCua_txt);
            quan_txt = itemView.findViewById(R.id.quan_txt);
            thanhPhoRap_txt = itemView.findViewById(R.id.thanhPhoRap_txt);
            rapDetail_txt = itemView.findViewById(R.id.rapDetail_txt);
            ivEdit = itemView.findViewById(R.id.ivEdit);
            ivDelete = itemView.findViewById(R.id.ivDelete);
        }
    }
}
