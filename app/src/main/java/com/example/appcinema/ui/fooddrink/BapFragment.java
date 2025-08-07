package com.example.appcinema.ui.fooddrink;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.appcinema.R;
import com.example.appcinema.RegisterActivity;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.hoadon_bap.HoaDon_Bap;
import com.example.appcinema.admin.hoadon_nuoc.HoaDon_Nuoc;
import com.example.appcinema.admin.rap_bap.Rap_Bap;
import com.example.appcinema.admin.suatchieu.SuatChieu;
import com.example.appcinema.admin.suatchieu.SuatChieuAndKey;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;


public class BapFragment extends Fragment {

    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference rapBapRef = mDatabase.child("rap_bap");
    DatabaseReference hoaDonBapRef = mDatabase.child("hoadon_bap");
    DatabaseReference hoaDonNuocRef = mDatabase.child("hoadon_nuoc");
    DatabaseReference hoaDonRef = mDatabase.child("hoadon");

    RecyclerView rvBapBook;
    Rap_BapAdapter adapter;
    Query rbQuery;
    FirebaseRecyclerOptions<Rap_Bap> options;
    Button btnBuyBap;
    String keyHoaDon = "";
    SuatChieuAndKey suatChieuAndKey;
    SuatChieu suatChieu;
    double tongGiaTien = 0;
    String searchKeyWord = "";
    int tongSoBapCacLoai = 0;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bap, container, false);

        rvBapBook = view.findViewById(R.id.rvBapBook);
        btnBuyBap = view.findViewById(R.id.btnBuyBap);

        suatChieuAndKey = new SuatChieuAndKey();
        suatChieu = new SuatChieu();
        try {
            suatChieuAndKey = (SuatChieuAndKey) getArguments().get("suatChieuAndKey");
            suatChieu = suatChieuAndKey.getSuatChieu();
            keyHoaDon = getArguments().getString("keyHoaDon");
            tongGiaTien = getArguments().getDouble("tongGiaTien");
            searchKeyWord = getArguments().getString("searchKeyWord");

        } catch (Exception e) {}

        rbQuery = rapBapRef.orderByChild("maRap").equalTo(suatChieu.getMaRap());

        if(searchKeyWord!=null && !searchKeyWord.isEmpty() && searchKeyWord.trim().length() > 0){
            rbQuery.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    List<String> keys = new ArrayList<>();
                    if(snapshot.exists()){
                        for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                            if(dataSnapshot.getValue(Rap_Bap.class).getViBap().contains(searchKeyWord))
                                keys.add(dataSnapshot.getKey());
                        }
                    }
                    if(keys.size()>0 && !keys.isEmpty()){
                        rbQuery = ConvertListKeyToQuery(keys);

                        options = new FirebaseRecyclerOptions.Builder<Rap_Bap>()
                                .setQuery(rbQuery, Rap_Bap.class)
                                .setLifecycleOwner(getActivity())
                                .build();

                        adapter = new Rap_BapAdapter(options, getContext(), keyHoaDon
                                ,btnBuyBap);
                        rvBapBook.setLayoutManager(new LinearLayoutManager(getContext()));
                        rvBapBook.setAdapter(adapter);

                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {}
            });
        }
        else {
            options = new FirebaseRecyclerOptions.Builder<Rap_Bap>()
                    .setQuery(rbQuery, Rap_Bap.class)
                    .setLifecycleOwner(getActivity())
                    .build();

            adapter = new Rap_BapAdapter(options, getContext(), keyHoaDon
                    ,btnBuyBap);
            rvBapBook.setLayoutManager(new LinearLayoutManager(getContext()));
            rvBapBook.setAdapter(adapter);
        }

        /*rvBapBook.setAdapter(adapter);*/

        btnBuyBap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TaoHoaDonBapTuRecycleView();
            }
        });

        return view;
    }

    public Query ConvertListKeyToQuery(List<String> keys) {
        return rapBapRef.orderByKey().startAt(keys.get(0)).endAt(keys.get(keys.size() - 1));
    }

    void TaoHoaDonBapTuRecycleView() {
        RecyclerView.Adapter adapter = rvBapBook.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {

                RecyclerView.ViewHolder viewHolder = rvBapBook.findViewHolderForAdapterPosition(i);
                if (viewHolder != null) {
                    View itemView = viewHolder.itemView;
                    TextView textViewViBap = itemView.findViewById(R.id.classification);
                    EditText editTextSoLuong = itemView.findViewById(R.id.edtSoLuong);
                    TextView textViewPrice = itemView.findViewById(R.id.Price);

                    if (textViewViBap != null
                            && editTextSoLuong != null
                            && textViewPrice != null) {
                        try {
                            String viBap = textViewViBap.getText().toString();
                            int soLuong;
                            try {
                                soLuong = Integer.parseInt(editTextSoLuong.getText().toString());
                            } catch (Exception e){soLuong = 0;}

                            double giaTien = Double.parseDouble(textViewPrice.getText().toString());

                            HoaDon_Bap hoaDon_bap = new HoaDon_Bap(keyHoaDon, soLuong, giaTien, viBap);

                            hoaDonBapRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot snapshot) {
                                    boolean tonTai = false;
                                    if (snapshot.exists())
                                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                            HoaDon_Bap hoaDon_bap1 = dataSnapshot.getValue(HoaDon_Bap.class);
                                            if(hoaDon_bap1.getViBap().equals(hoaDon_bap.getViBap())){
                                                if(hoaDon_bap.getSoLuong() == 0)
                                                    hoaDonBapRef.child(dataSnapshot.getKey()).removeValue();
                                                else if(hoaDon_bap1.getSoLuong() != hoaDon_bap.getSoLuong() )
                                                    hoaDonBapRef.child(dataSnapshot.getKey()).setValue(hoaDon_bap);

                                                tonTai = true;
                                            }
                                        }
                                    if(!tonTai)
                                        if (hoaDon_bap.getSoLuong()!=0)
                                            hoaDonBapRef.push().setValue(hoaDon_bap);
                                }

                                @Override
                                public void onCancelled(@NonNull DatabaseError error) {
                                }
                            });

                        } catch (Exception e){}
                    }
                }
            }
        }
    }


}