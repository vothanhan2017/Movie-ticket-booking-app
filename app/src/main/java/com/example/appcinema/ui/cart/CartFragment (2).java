package com.example.appcinema.ui.cart;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.R;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.hoadon.HoaDonAndKey;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.rap_bap.Rap_Bap;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class CartFragment extends Fragment {

    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference hoadonRef = mDatabase.child("hoadon");

    RecyclerView rvCart;
    TextView txtPaid, txtRecent;
    CartAdapter cartAdapter1;
    CartAdapter cartAdapter2;
    TaiKhoan taiKhoan;

    FirebaseRecyclerOptions<HoaDon> options;
    Query hdQuery;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);

        rvCart = view.findViewById(R.id.rvCart);
        txtPaid = view.findViewById(R.id.txtPaid);
        txtRecent = view.findViewById(R.id.txtRecent);

        try{
            taiKhoan = (TaiKhoan) getArguments().get("taikhoan");
            /*hoadonRef.orderByChild("soDT").equalTo(taiKhoan.getSoDT())
                    .addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            hoaDonAndKeyList = new ArrayList<>();
                            if (snapshot.exists()){
                                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                                    HoaDon hoaDon = dataSnapshot.getValue(HoaDon.class);
                                    String hoaDonKey = dataSnapshot.getKey();

                                    hoaDonAndKeyList.add(new HoaDonAndKey(hoaDonKey, hoaDon));
                                }
                            }
                            cartAdapter = new CartAdapter(hoaDonAndKeyList, getContext());
                            rvCart.setLayoutManager(new LinearLayoutManager(getContext()));
                            rvCart.setAdapter(cartAdapter);
                        }
                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {}
                    });*/

            SetAdapter1();

            txtRecent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SetAdapter1();
                }
            });

            txtPaid.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SetAdapter2();
                }
            });


        } catch (Exception e){}

        return view;
    }

    void SetAdapter1(){
        hdQuery = hoadonRef.orderByChild("soDT").equalTo(taiKhoan.getSoDT());

        options = new FirebaseRecyclerOptions.Builder<HoaDon>()
                .setQuery(hdQuery, HoaDon.class)
                .setLifecycleOwner(getViewLifecycleOwner())
                .build();
        cartAdapter1 = new CartAdapter(options, getContext());
        rvCart.setLayoutManager(new LinearLayoutManager(getContext()));
        rvCart.setAdapter(cartAdapter1);
    }

    void SetAdapter2(){
        hdQuery = hoadonRef.orderByChild("soDT").equalTo(taiKhoan.getSoDT());
        hdQuery.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<String> keys = new ArrayList<>();
                if (snapshot.exists()) {
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        HoaDon hoaDon = dataSnapshot.getValue(HoaDon.class);
                        if (hoaDon.getTrangThai().equals("Da thanh toan"))
                            keys.add(dataSnapshot.getKey());
                    }
                }
                if (keys.size() > 0 && !keys.isEmpty()) {

                    hdQuery = ConvertListKeyToQuery(keys);

                    options = new FirebaseRecyclerOptions.Builder<HoaDon>()
                            .setQuery(hdQuery, HoaDon.class)
                            .setLifecycleOwner(getViewLifecycleOwner())
                            .build();
                    cartAdapter2 = new CartAdapter(options, getContext());
                    rvCart.setLayoutManager(new LinearLayoutManager(getContext()));
                    rvCart.setAdapter(cartAdapter2);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    public Query ConvertListKeyToQuery(List<String> keys) {
        return hoadonRef.orderByKey().startAt(keys.get(0)).endAt(keys.get(keys.size() - 1));
    }

}