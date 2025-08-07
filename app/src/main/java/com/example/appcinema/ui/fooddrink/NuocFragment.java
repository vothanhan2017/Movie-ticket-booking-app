package com.example.appcinema.ui.fooddrink;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.appcinema.R;
import com.example.appcinema.admin.hoadon_nuoc.HoaDon_Nuoc;
import com.example.appcinema.admin.rap_bap.Rap_Bap;
import com.example.appcinema.admin.rap_nuoc.Rap_Nuoc;
import com.example.appcinema.admin.suatchieu.SuatChieu;
import com.example.appcinema.admin.suatchieu.SuatChieuAndKey;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;


public class NuocFragment extends Fragment {
    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference rapNuocRef = mDatabase.child("rap_nuoc");
    DatabaseReference hoaDonNuocRef = mDatabase.child("hoadon_nuoc");
    DatabaseReference hoaDonBapRef = mDatabase.child("hoadon_bap");
    DatabaseReference hoaDonRef = mDatabase.child("hoadon");

    RecyclerView rvNuocBook;
    Rap_NuocAdapter adapter;
    Query rnQuery;
    FirebaseRecyclerOptions<Rap_Nuoc> options;
    String searchKeyWord = "";
    Button btnBuyNuoc;
    String keyHoaDon = "";
    SuatChieuAndKey suatChieuAndKey;
    SuatChieu suatChieu;
    double tongGiaTien = 0;
    int tongSoNuocCacLoai = 0;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_nuoc, container, false);

        rvNuocBook = view.findViewById(R.id.rvNuocBook);
        btnBuyNuoc = view.findViewById(R.id.btnBuyNuoc);

        suatChieuAndKey = new SuatChieuAndKey();
        suatChieu = new SuatChieu();
        try {
            suatChieuAndKey = (SuatChieuAndKey) getArguments().get("suatChieuAndKey");
            suatChieu = suatChieuAndKey.getSuatChieu();
            keyHoaDon = getArguments().getString("keyHoaDon");
            tongGiaTien = getArguments().getDouble("tongGiaTien");
            searchKeyWord = getArguments().getString("searchKeyWord");

        } catch (Exception e) {}


        rnQuery = rapNuocRef.orderByChild("maRap").equalTo(suatChieu.getMaRap());

        if(searchKeyWord!=null && !searchKeyWord.isEmpty() && searchKeyWord.trim().length() > 0){
            rnQuery.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    List<String> keys = new ArrayList<>();
                    if(snapshot.exists()){
                        for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                            if(dataSnapshot.getValue(Rap_Nuoc.class).getTenNuoc().contains(searchKeyWord))
                                keys.add(dataSnapshot.getKey());
                        }
                    }
                    if(keys.size()>0 && !keys.isEmpty()){
                        rnQuery = ConvertListKeyToQuery(keys);

                        options = new FirebaseRecyclerOptions.Builder<Rap_Nuoc>()
                                .setQuery(rnQuery, Rap_Nuoc.class)
                                .setLifecycleOwner(getActivity())
                                .build();

                        adapter = new Rap_NuocAdapter(options, getContext(), keyHoaDon
                                ,btnBuyNuoc);
                        rvNuocBook.setLayoutManager(new LinearLayoutManager(getContext()));
                        rvNuocBook.setAdapter(adapter);

                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {}
            });
        }
        else {
            options = new FirebaseRecyclerOptions.Builder<Rap_Nuoc>()
                    .setQuery(rnQuery, Rap_Nuoc.class)
                    .setLifecycleOwner(getActivity())
                    .build();

            adapter = new Rap_NuocAdapter(options, getContext(), keyHoaDon
                    ,btnBuyNuoc);
            rvNuocBook.setLayoutManager(new LinearLayoutManager(getContext()));
            rvNuocBook.setAdapter(adapter);
        }

        rvNuocBook.setAdapter(adapter);

        btnBuyNuoc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TaoHoaDonNuocTuRecycleView();
            }
        });


        return view;
    }

    public Query ConvertListKeyToQuery(List<String> keys) {
        return rapNuocRef.orderByKey().startAt(keys.get(0)).endAt(keys.get(keys.size() - 1));
    }

    void TaoHoaDonNuocTuRecycleView() {
        RecyclerView.Adapter adapter = rvNuocBook.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {

                RecyclerView.ViewHolder viewHolder = rvNuocBook.findViewHolderForAdapterPosition(i);
                if (viewHolder != null) {
                    View itemView = viewHolder.itemView;
                    TextView textViewTenNuoc = itemView.findViewById(R.id.classification);
                    EditText editTextSoLuong = itemView.findViewById(R.id.edtSoLuong);
                    TextView textViewPrice = itemView.findViewById(R.id.Price);

                    if (textViewTenNuoc != null
                            && editTextSoLuong != null
                            && textViewPrice != null) {
                        try {
                            String tenNuoc = textViewTenNuoc.getText().toString();
                            int soLuong;
                            try {
                                soLuong = Integer.parseInt(editTextSoLuong.getText().toString());
                            } catch (Exception e){soLuong = 0;}

                            double giaTien = Double.parseDouble(textViewPrice.getText().toString());

                            HoaDon_Nuoc hoaDon_nuoc = new HoaDon_Nuoc(keyHoaDon, soLuong, giaTien, tenNuoc);

                            hoaDonNuocRef.orderByChild("maHD").equalTo(keyHoaDon).addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot snapshot) {
                                    boolean tonTai = false;
                                    if (snapshot.exists())
                                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                            HoaDon_Nuoc hoaDon_nuoc1 = dataSnapshot.getValue(HoaDon_Nuoc.class);
                                            if(hoaDon_nuoc1.getTenNuoc().equals(hoaDon_nuoc.getTenNuoc())){
                                                if(hoaDon_nuoc.getSoLuong() == 0)
                                                    hoaDonNuocRef.child(dataSnapshot.getKey()).removeValue();
                                                else if(hoaDon_nuoc1.getSoLuong() != hoaDon_nuoc.getSoLuong() )
                                                    hoaDonNuocRef.child(dataSnapshot.getKey()).setValue(hoaDon_nuoc);

                                                tonTai = true;
                                            }
                                        }
                                    if(!tonTai)
                                        if (hoaDon_nuoc.getSoLuong()!=0)
                                            hoaDonNuocRef.push().setValue(hoaDon_nuoc);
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