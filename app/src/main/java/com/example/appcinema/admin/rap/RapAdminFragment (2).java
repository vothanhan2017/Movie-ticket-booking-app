package com.example.appcinema.admin.rap;


import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.appcinema.LoginActivity;
import com.example.appcinema.R;
import com.example.appcinema.admin.ghe.Ghe;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.phong.Phong;
import com.example.appcinema.admin.taikhoan.TaiKhoanAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class RapAdminFragment extends Fragment {
    RecyclerView rvRap;
    DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference();
    RapAdapter rapAdapter;
    DatabaseReference rapRef = databaseReference.child("rap");
    DatabaseReference phongRef = databaseReference.child("phong");
    DatabaseReference gheRef = databaseReference.child("ghe");

    FloatingActionButton add_Button;
    ImageView btnLogOut;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_rap_admin,container,false);
        /*FirebaseRecyclerOptions<Rap> options = new FirebaseRecyclerOptions.Builder<Rap>()
                .setQuery(rapRef.orderByChild("soDTRap"), Rap.class)
                .build();*/

        rvRap = view.findViewById(R.id.rvRap);
        add_Button=view.findViewById(R.id.add_Button);
        btnLogOut = view.findViewById(R.id.btnLogOut);

        RapAdminFragment rapAdminFragment = this;

        btnLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getActivity(), LoginActivity.class);
                startActivity(i);
            }
        });

        rapRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<RapAndKey> rapAndKeyList;
                if(snapshot.exists()){
                    rapAndKeyList = new ArrayList<>();
                    for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                        rapAndKeyList.add(new RapAndKey(dataSnapshot.getKey(), dataSnapshot.getValue(Rap.class)));
                    }

                    rapAdapter = new RapAdapter(getContext(),getActivity(), rapAdminFragment, rapAndKeyList);
                    rvRap.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false ));
                    rvRap.setAdapter(rapAdapter);

                    add_Button.setOnClickListener(v -> {
                        addRapDialog(rapAndKeyList);
                    });
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        return view;
    }

    void addRapDialog(List<RapAndKey> rapAndKeyList)
    {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(getActivity());
        alertDialog.setTitle("Thêm mới");
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_rap,null);
        alertDialog.setView(dialogView);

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

        alertDialog.setPositiveButton("Đồng ý", (dialog ,which) ->
                {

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
                        Toast.makeText(getActivity(), "Thêm dữ liệu không hợp lệ", Toast.LENGTH_SHORT).show();
                    }
                    if (sdt.length() != 10) {
                        Toast.makeText(getActivity(), "SDT không hợp lệ", Toast.LENGTH_SHORT).show();
                    }
                    if (gioMoCua.length() > 5 && gioDongCua.length() >5)
                    {
                        Toast.makeText(getActivity(), "Giờ mở cửa hoặc đóng cửa không hợp lệ", Toast.LENGTH_SHORT).show();
                    }
                    if (email.contains("~") || email.contains("`") || email.contains("!") || email.contains("#") || email.contains("%") || email.contains("^") || email.contains("&") || email.contains("*") || email.contains("(") || email.contains(")") || email.contains("-") || email.contains("+") || email.contains("=") || email.contains(":") || email.contains(";") || email.contains("'")||email.contains(",")||email.contains("<") || email.contains(">") || email.contains("/") ||email.contains("?"))
                    {
                        Toast.makeText(getActivity(), "Email không hợp lệ", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        Rap rap = new Rap(doanhThu,email,gioDongCua,gioMoCua,ngayThanhLap,quan,sdt,thanhPhoRap);
                        DatabaseReference rapRefPush = rapRef.push();
                        rapRefPush.setValue(rap).addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {
                                Toast.makeText(getActivity(),"Thêm rạp thành công",Toast.LENGTH_SHORT).show();

                                for(int index = 0; index < soPhong ; index++){
                                    Phong phong = new Phong(rapRefPush.getKey(), soGhe, soHang);
                                    DatabaseReference phongRefPush = phongRef.push();
                                    phongRefPush.setValue(phong).addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(Void unused) {
                                            for (int hang = 1; hang <= soHang; hang++) {
                                                for (int sttGhe = 1; sttGhe <= soGhe/soHang; sttGhe++) {
                                                    String hangInLetter = String.valueOf((char)(hang + 'A' - 1));
                                                    Ghe ghe = new Ghe();
                                                    if(soGhe%soHang>0 && sttGhe==soGhe/soHang && hang==soHang){
                                                        for(int sttGheDu = sttGhe;
                                                            sttGheDu <= (sttGhe + (soGhe%soHang)); sttGheDu++) {
                                                            ghe = new Ghe(phongRefPush.getKey(), rapRefPush.getKey(),
                                                                    String.valueOf(sttGheDu), String.valueOf(hangInLetter));
                                                            gheRef.push().setValue(ghe);
                                                        }
                                                    }
                                                    else {
                                                        ghe = new Ghe(phongRefPush.getKey(), rapRefPush.getKey(),
                                                                String.valueOf(sttGhe), String.valueOf(hangInLetter));
                                                        gheRef.push().setValue(ghe);

                                                    }
                                                }
                                            }
                                        }
                                    });
                                }
                                rapAndKeyList.add(new RapAndKey(rapRefPush.getKey(), rap));
                                rapAdapter.notifyDataSetChanged();

                                dialog.dismiss();
                            }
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
}