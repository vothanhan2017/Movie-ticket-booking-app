package com.example.appcinema.ui.payment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.appcinema.R;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.khachhang.KhachHang;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.admin.the.The;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


public class PaymentFragment extends Fragment {
    /*EditText cvvCode, dayOfcard, bank, cardNumber;
    TextView totalPrice;
    Button buttonBuy;

    String keyHoaDon = "";
    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference hoaDonRef = mDatabase.child("hoadon");
    DatabaseReference theRef = mDatabase.child("the");
    DatabaseReference khachhangRef = mDatabase.child("khachhang");*/

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_payment, container, false);

        /*cvvCode = view.findViewById(R.id.cvvCode);
        dayOfcard = view.findViewById(R.id.dayOfcard);
        bank = view.findViewById(R.id.bank);
        cardNumber = view.findViewById(R.id.cardNumber);
        totalPrice = view.findViewById(R.id.totalPrice);

        try{
            keyHoaDon = getArguments().getString("keyHoaDon");


        } catch (Exception e){}*/

        return view;
    }
}