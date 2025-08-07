package com.example.appcinema.ui.fooddrink;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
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
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.appcinema.R;
import com.example.appcinema.admin.bap.Bap;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.hoadon_bap.HoaDon_Bap;
import com.example.appcinema.admin.rap_bap.Rap_Bap;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;
import java.util.Map;

public class Rap_BapAdapter extends FirebaseRecyclerAdapter<Rap_Bap, Rap_BapAdapter.Rap_BapViewHolder> {

    Context mContext;
    Button btnBuyBap;
    String keyHoaDon;

    public Rap_BapAdapter(@NonNull FirebaseRecyclerOptions<Rap_Bap> options, Context mContext, String keyHoaDon, Button btnBuyBap) {
        super(options);
        this.mContext = mContext;
        this.keyHoaDon = keyHoaDon;
        this.btnBuyBap = btnBuyBap;
    }

    @Override
    protected void onBindViewHolder(@NonNull Rap_BapViewHolder holder, int position, @NonNull Rap_Bap model) {
        /*holder.classification.setText(model.getViBap());

        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference posi = getRef(position);
        Rap_Bap rap_bap = model;

        DatabaseReference hoaDonBapRef = mDatabase.child("hoadon_bap");
        hoaDonBapRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for(DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        HoaDon_Bap hoaDon_bap = dataSnapshot.getValue(HoaDon_Bap.class);

                        if(hoaDon_bap.getViBap().equals(rap_bap.getViBap())){
                            holder.edtSoLuong.setText(hoaDon_bap.getSoLuong()+"");
                            holder.Price.setText(hoaDon_bap.getTongGiaTien()+"");
                        }
                    }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        DatabaseReference bapRef = mDatabase.child("bap");
        Query bapQuery = bapRef.orderByChild("viBap").equalTo(model.getViBap());
        bapQuery.addListenerForSingleValueEvent(new ValueEventListener() {
            Bap bap;
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    for(DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        bap = dataSnapshot.getValue(Bap.class);
                        Glide.with(mContext).load(bap.getAnhBap()).into(holder.imgBap);

                        //Set do dai chuoi so luong duoc nhap
                        int maxValue = model.getSoLuongTon();
                        holder.edtSoLuong.setInputType(InputType.TYPE_CLASS_NUMBER);
                        InputFilter[] filters = new InputFilter[] { new InputFilter.LengthFilter(String.valueOf(maxValue).length()) };
                        holder.edtSoLuong.setFilters(filters);

                        holder.btnGiam.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                double price = bap.getGiaTien();
                                int soLuongHienTai = Integer.parseInt(holder.edtSoLuong.getText().toString());
                                if(soLuongHienTai <= 0)
                                {
                                    holder.edtSoLuong.setText(0+""); holder.Price.setText(0+"");
                                }
                                else{
                                    soLuongHienTai = soLuongHienTai - 1;
                                    holder.edtSoLuong.setText(soLuongHienTai+"");
                                    holder.Price.setText((soLuongHienTai*price)+"");
                                }
                            }
                        });

                        holder.btnTang.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                double price = bap.getGiaTien();
                                int soLuongMax = model.getSoLuongTon();
                                int soLuongHienTai = Integer.parseInt(holder.edtSoLuong.getText().toString());
                                if(soLuongHienTai >= soLuongMax)
                                {holder.edtSoLuong.setText(soLuongMax+""); holder.Price.setText((soLuongMax*price)+"");}
                                else{
                                    soLuongHienTai = soLuongHienTai + 1;
                                    holder.edtSoLuong.setText(soLuongHienTai+"");
                                    holder.Price.setText((soLuongHienTai*price)+"");
                                }
                            }
                        });

                        holder.edtSoLuong.addTextChangedListener(new TextWatcher() {
                            @Override
                            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                            }

                            @Override
                            public void onTextChanged(CharSequence s, int start, int before, int count) {
                                double price = bap.getGiaTien();
                                int soLuongMax = model.getSoLuongTon();
                                if (!holder.edtSoLuong.getText().toString().trim().isEmpty()) {
                                    int soLuongHienTai = Integer.parseInt(holder.edtSoLuong.getText().toString());
                                    int maxValue = model.getSoLuongTon();
                                    holder.edtSoLuong.setInputType(InputType.TYPE_CLASS_NUMBER);
                                    if ( (soLuongMax - soLuongHienTai*10)<=0 ) {
                                        //Khoa neu so tiep theo nhap vao chuoi khien chuoi lon hon max
                                        InputFilter[] filters = new InputFilter[] { new InputFilter.LengthFilter(String.valueOf(maxValue/10).length()) };
                                        holder.edtSoLuong.setFilters(filters);
                                    }
                                    else{
                                        //Mo khoa
                                        InputFilter[] filters = new InputFilter[] { new InputFilter.LengthFilter(String.valueOf(maxValue).length()) };
                                        holder.edtSoLuong.setFilters(filters);
                                    }
                                    holder.Price.setText((soLuongHienTai * price) + "");
                                }
                            }

                            @Override
                            public void afterTextChanged(Editable s) {}
                        });
                    }
                }

            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });*/

        DatabaseReference posi = getRef(position);
        String keyHoaDonBap = posi.getKey();
        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference bapRef = mDatabase.child("bap");
        DatabaseReference hoaDonBapRef = mDatabase.child("hoadon_bap");
        Rap_Bap rapBap = model;

        int soLuongTon = rapBap.getSoLuongTon();

        //Check neu da co dat thi set lai gia tri da dat
        hoaDonBapRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        HoaDon_Bap hoaDon_bap = dataSnapshot.getValue(HoaDon_Bap.class);
                        if(hoaDon_bap.getViBap().equals(rapBap.getViBap())) {
                            holder.edtSoLuong.setText(hoaDon_bap.getSoLuong() + "");
                            holder.Price.setText(hoaDon_bap.getTongGiaTien() + "");
                            break;
                        }
                    }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        //Set du lieu cho item
        holder.classification.setText(rapBap.getViBap()+"");

        bapRef.orderByChild("viBap").equalTo(rapBap.getViBap()).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                        Bap bap = dataSnapshot.getValue(Bap.class);
                        Glide.with(mContext).load(bap.getAnhBap()).centerCrop().into(holder.anhBap);

                        double giaTienLoai = bap.getGiaTien();

                        //Tang
                        holder.btnTang.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                int soLuong; double price;
                                try{
                                    soLuong = Integer.parseInt(holder.edtSoLuong.getText().toString());
                                    price = Double.parseDouble(holder.Price.getText().toString());
                                } catch (Exception e){
                                    soLuong = 0;
                                    price = 0;
                                }

                                if(soLuong >= soLuongTon){
                                    soLuong = soLuongTon;
                                    price = soLuongTon * giaTienLoai;
                                }
                                else{
                                    soLuong = soLuong + 1;
                                    price = soLuong * giaTienLoai;
                                }

                                holder.edtSoLuong.setText(soLuong + "");
                                holder.Price.setText(price + "");
                            }
                        });

                        //Giam
                        holder.btnGiam.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                int soLuong; double price;
                                try{
                                    soLuong = Integer.parseInt(holder.edtSoLuong.getText().toString());
                                    price = Double.parseDouble(holder.Price.getText().toString());
                                } catch (Exception e){
                                    soLuong = 0;
                                    price = 0;
                                }

                                if(soLuong <= 0){
                                    soLuong = 0;
                                    price = 0;
                                }
                                else{
                                    soLuong = soLuong - 1;
                                    price = soLuong * giaTienLoai;
                                }

                                holder.edtSoLuong.setText(soLuong + "");
                                holder.Price.setText(price + "");
                            }
                        });

                        //Edit Check khi nhap + set ve 0 sau khi nhap rong
                        holder.edtSoLuong.addTextChangedListener(new TextWatcher() {
                            @Override
                            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                            @Override
                            public void onTextChanged(CharSequence s, int start, int before, int count) {
                                int soLuong; double price;
                                try{
                                    soLuong = Integer.parseInt(s.toString());

                                    if( soLuong > soLuongTon) {
                                        soLuong = soLuongTon;
                                        holder.edtSoLuong.setError("Hiện có "+soLuongTon);
                                    }

                                    price = soLuong * giaTienLoai;

                                    holder.Price.setText(price+"");
                                }
                                catch (Exception e){ price = 0; holder.Price.setText("0");}

                                if(holder.edtSoLuong.getError() != null)
                                    btnBuyBap.setEnabled(false);
                                else
                                    btnBuyBap.setEnabled(true);
                            }
                            @Override
                            public void afterTextChanged(Editable s) {}
                        });
                        holder.edtSoLuong.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                            @Override
                            public void onFocusChange(View v, boolean hasFocus) {
                                if (!hasFocus) {
                                    String text = holder.edtSoLuong.getText().toString().trim();
                                    if (text.isEmpty())
                                        text = "0";
                                    else if(!(text.length()<=1))
                                        text = text.replaceAll("^0+","");
                                    holder.edtSoLuong.setText(text);
                                }
                            }
                        });

                        break;
                    }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    @NonNull
    @Override
    public Rap_BapViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rv_bap_book, parent, false);
        return new Rap_BapViewHolder(view);
    }

    /*@Override
    public long getItemId(int position) {
        return position;
    }*/

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    public class Rap_BapViewHolder extends RecyclerView.ViewHolder{

        ImageView anhBap, btnTang, btnGiam;
        EditText edtSoLuong;
        TextView Price, classification;
        public Rap_BapViewHolder(@NonNull View itemView) {
            super(itemView);

            anhBap = itemView.findViewById(R.id.anhBap);
            btnTang = itemView.findViewById(R.id.btnTang);
            btnGiam = itemView.findViewById(R.id.btnGiam);
            edtSoLuong = itemView.findViewById(R.id.edtSoLuong);
            Price = itemView.findViewById(R.id.Price);
            classification = itemView.findViewById(R.id.classification);
        }
    }
}
