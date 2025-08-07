package com.example.appcinema.ui.fooddrink;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.appcinema.R;
import com.example.appcinema.admin.hoadon_bap.HoaDon_Bap;
import com.example.appcinema.admin.hoadon_nuoc.HoaDon_Nuoc;
import com.example.appcinema.admin.nuoc.Nuoc;
import com.example.appcinema.admin.rap_nuoc.Rap_Nuoc;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class Rap_NuocAdapter extends FirebaseRecyclerAdapter<Rap_Nuoc, Rap_NuocAdapter.Rap_NuocViewHolder> {

    Context mContext;
    String keyHoaDon;
    Button btnBuyNuoc;

    public Rap_NuocAdapter(@NonNull FirebaseRecyclerOptions<Rap_Nuoc> options, Context mContext, String keyHoaDon, Button btnBuyNuoc) {
        super(options);
        this.mContext = mContext;
        this.keyHoaDon = keyHoaDon;
        this.btnBuyNuoc = btnBuyNuoc;
    }

    @Override
    protected void onBindViewHolder(@NonNull Rap_NuocViewHolder holder, int position, @NonNull Rap_Nuoc model) {
        /*holder.classification.setText(model.getTenNuoc());

        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();

        DatabaseReference posi = getRef(position);
        Rap_Nuoc rap_nuoc = model;

        DatabaseReference hoaDonNuocRef = mDatabase.child("hoadon_nuoc");
        hoaDonNuocRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for(DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        HoaDon_Nuoc hoaDon_nuoc = dataSnapshot.getValue(HoaDon_Nuoc.class);

                        if(hoaDon_nuoc.getTenNuoc().equals(rap_nuoc.getTenNuoc())){
                            holder.edtSoLuong.setText(hoaDon_nuoc.getSoLuong()+"");
                            holder.Price.setText(hoaDon_nuoc.getTongGiaTien()+"");
                        }
                    }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        DatabaseReference nuocRef = mDatabase.child("nuoc");
        Query nuocQuery = nuocRef.orderByChild("tenNuoc").equalTo(model.getTenNuoc());
        nuocQuery.addListenerForSingleValueEvent(new ValueEventListener() {
            Nuoc nuoc;
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    for(DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        nuoc = dataSnapshot.getValue(Nuoc.class);
                        Glide.with(mContext).load(nuoc.getAnhNuoc()).into(holder.imgNuoc);

                        //Set do dai chuoi so luong duoc nhap
                        int maxValue = model.getSoLuongTon();
                        holder.edtSoLuong.setInputType(InputType.TYPE_CLASS_NUMBER);
                        InputFilter[] filters = new InputFilter[] { new InputFilter.LengthFilter(String.valueOf(maxValue).length()) };
                        holder.edtSoLuong.setFilters(filters);

                        holder.btnGiam.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                double price = nuoc.getGiaTien();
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
                                double price = nuoc.getGiaTien();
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
                                double price = nuoc.getGiaTien();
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
        String keyHoaDonNuoc = posi.getKey();
        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference nuocRef = mDatabase.child("nuoc");
        DatabaseReference hoaDonNuocRef = mDatabase.child("hoadon_nuoc");
        Rap_Nuoc rapNuoc = model;

        int soLuongTon = rapNuoc.getSoLuongTon();

        //Check neu da co dat thi set lai gia tri da dat
        hoaDonNuocRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        HoaDon_Nuoc hoaDon_nuoc = dataSnapshot.getValue(HoaDon_Nuoc.class);
                        if(hoaDon_nuoc.getTenNuoc().equals(rapNuoc.getTenNuoc())) {
                            holder.edtSoLuong.setText(hoaDon_nuoc.getSoLuong() + "");
                            holder.Price.setText(hoaDon_nuoc.getTongGiaTien() + "");
                            break;
                        }
                    }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        //Set du lieu cho item
        holder.classification.setText(rapNuoc.getTenNuoc()+"");
        nuocRef.orderByChild("tenNuoc").equalTo(rapNuoc.getTenNuoc()).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists())
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                        Nuoc nuoc = dataSnapshot.getValue(Nuoc.class);
                        Glide.with(mContext).load(nuoc.getAnhNuoc()).centerCrop().into(holder.imgNuoc);

                        double giaTienLoai = nuoc.getGiaTien();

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
                                    btnBuyNuoc.setEnabled(false);
                                else
                                    btnBuyNuoc.setEnabled(true);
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
    public Rap_NuocViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rv_nuoc_book, parent, false);
        return new Rap_NuocViewHolder(view);
    }

    public class Rap_NuocViewHolder extends RecyclerView.ViewHolder{

        ImageView imgNuoc, btnTang, btnGiam;
        EditText edtSoLuong;
        TextView Price, classification;
        public Rap_NuocViewHolder(@NonNull View itemView) {
            super(itemView);

            imgNuoc = itemView.findViewById(R.id.anhNuoc);
            btnTang = itemView.findViewById(R.id.btnTang);
            btnGiam = itemView.findViewById(R.id.btnGiam);
            edtSoLuong = itemView.findViewById(R.id.edtSoLuong);
            Price = itemView.findViewById(R.id.Price);
            classification = itemView.findViewById(R.id.classification);
        }
    }
}
