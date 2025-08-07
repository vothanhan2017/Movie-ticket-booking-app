package com.example.appcinema.ui.home;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.LoginActivity;
import com.example.appcinema.R;
import com.example.appcinema.admin.khachhang.KhachHang;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.phim.PhimAndKey;
import com.example.appcinema.admin.rap.Rap;
import com.example.appcinema.admin.suatchieu.SuatChieu;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import org.w3c.dom.Text;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class HomeFragment extends Fragment {

    RecyclerView recyclerView;
    HomeItemAdapter adapter;

    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference phimRef = mDatabase.child("phim");
    TaiKhoan taiKhoan = new TaiKhoan();

    SearchView searchViewHome;
    TextView txtComingSoon, txtNearBy, txtOnAir;

    int currentSearchCondition = 1;
    boolean txtNearByClicked = false;

    private Map<String, List<PhimAndKey>> phimTheoNgay;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        txtComingSoon = view.findViewById(R.id.txtComingSoon);
        txtNearBy = view.findViewById(R.id.txtNearBy);
        txtOnAir = view.findViewById(R.id.txtOnAir);
        searchViewHome = view.findViewById(R.id.searchViewHome);

        try{
            taiKhoan = (TaiKhoan) getArguments().get("taikhoan");
        }catch (Exception e){
            /*Intent i = new Intent(getActivity(), LoginActivity.class);
            startActivity(i);*/
        }

        FilterOnAir(null);
        /*SetAdapterFilterAlongWithSearch(null);*/

        txtNearBy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if( !txtNearByClicked ) {

                    txtNearByClicked = true;
                    currentSearchCondition = 1;
                    FilterNearBy(null);
                }
            }
        });

        txtOnAir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentSearchCondition = 2;
                FilterOnAir(null);
            }
        });

        txtComingSoon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentSearchCondition = 3;
                FilterInComing(null);
            }
        });

        searchViewHome.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                if(currentSearchCondition == 1)
                {
                    if( !txtNearByClicked )
                    {
                        txtNearByClicked = true;
                        FilterNearBy(newText);
                    }
                }
                else if (currentSearchCondition == 2) FilterOnAir(newText);
                else if (currentSearchCondition == 3) FilterInComing(newText);
                return false;
            }
        });


        return view;
    }


    void FilterOnAir(@Nullable String newText){
        phimRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                phimTheoNgay = new HashMap<>();
                if (snapshot.exists()) {

                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        String ngayChieu = dataSnapshot.child("ngayChieu").getValue(String.class);
                        Phim phim = dataSnapshot.getValue(Phim.class);
                        String key = dataSnapshot.getKey();
                        if(CheckIfDateBehind(phim.getNgayChieu())) {
                            if (!phimTheoNgay.containsKey(ngayChieu))
                                phimTheoNgay.put(ngayChieu, new ArrayList<>());

                            phimTheoNgay.get(ngayChieu).add(new PhimAndKey(key, phim));
                        }
                    }
                }
                SetAdapterFilterAlongWithSearch(newText);
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    void FilterInComing(@Nullable String newText){
        phimRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                phimTheoNgay = new HashMap<>();
                if (snapshot.exists()) {
                    Log.e("aloHF", snapshot.getChildrenCount()+"");
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        String ngayChieu = dataSnapshot.child("ngayChieu").getValue(String.class);
                        Phim phim = dataSnapshot.getValue(Phim.class);
                        String key = dataSnapshot.getKey();

                        if(CheckIfDateAhead(phim.getNgayChieu())) {
                            if (!phimTheoNgay.containsKey(ngayChieu))
                                phimTheoNgay.put(ngayChieu, new ArrayList<>());

                            phimTheoNgay.get(ngayChieu).add(new PhimAndKey(key, phim));
                        }

                    }
                }
                SetAdapterFilterAlongWithSearch(newText);
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }
    void FilterNearBy(@Nullable String newText){
        Query khachhangQuery = mDatabase.child("khachhang").orderByChild("soDT").equalTo(taiKhoan.getSoDT());
        phimTheoNgay = new HashMap<>();
        khachhangQuery.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    for (DataSnapshot dataSnapshot: snapshot.getChildren()) {
                        KhachHang khachHang = dataSnapshot.getValue(KhachHang.class);

                        mDatabase.child("rap").orderByChild("quanRap").equalTo(khachHang.getQuan())
                                .addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot1) {

                                        if(snapshot.exists()){
                                            for(DataSnapshot dataSnapshot1 : snapshot1.getChildren()){
                                                String rapKey = dataSnapshot1.getKey();

                                                mDatabase.child("suatchieu").orderByChild("maRap").equalTo(rapKey)
                                                        .addListenerForSingleValueEvent(new ValueEventListener() {
                                                            @Override
                                                            public void onDataChange(@NonNull DataSnapshot snapshot2) {
                                                                if(snapshot2.exists()){
                                                                    for (DataSnapshot dataSnapshot2 : snapshot2.getChildren()){
                                                                        SuatChieu suatChieu = dataSnapshot2.getValue(SuatChieu.class);
                                                                        //==========
                                                                        phimRef.addListenerForSingleValueEvent(new ValueEventListener() {
                                                                            @Override
                                                                            public void onDataChange(@NonNull DataSnapshot snapshot3) {
                                                                                if (snapshot3.exists()) {

                                                                                    for (DataSnapshot dataSnapshot3 : snapshot3.getChildren()) {
                                                                                        String ngayChieu = dataSnapshot3.child("ngayChieu").getValue(String.class);
                                                                                        Phim phim = dataSnapshot3.getValue(Phim.class);
                                                                                        String key = dataSnapshot3.getKey();
                                                                                        if(key.equals(suatChieu.getMaPhim())) {
                                                                                            if (!phimTheoNgay.containsKey(ngayChieu))
                                                                                                phimTheoNgay.put(ngayChieu, new ArrayList<>());

                                                                                            if (!phimTheoNgay.get(ngayChieu).contains(new PhimAndKey(key, phim))) {
                                                                                                phimTheoNgay.get(ngayChieu).add(new PhimAndKey(key, phim));
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    SetAdapterFilterAlongWithSearch(newText);
                                                                                }

                                                                            }
                                                                            @Override
                                                                            public void onCancelled(@NonNull DatabaseError error) {}
                                                                        });
                                                                    }
                                                                }
                                                            }

                                                            @Override
                                                            public void onCancelled(@NonNull DatabaseError error) {

                                                            }
                                                        });
                                            }
                                        }

                                    }

                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {

                                    }
                                });
                    }

                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    void SetAdapterFilterAlongWithSearch(@Nullable String newText){
        List<HomeItem> homeItemList = new ArrayList<>();
        for (Map.Entry<String, List<PhimAndKey>> entry : phimTheoNgay.entrySet()) {
            String ngayChieu = entry.getKey();
            List<PhimAndKey> phimList = entry.getValue();

            /*Set<PhimAndKey> phimSet = new HashSet<>();
            List<PhimAndKey> phimDuyNhat = new ArrayList<>();
            for (PhimAndKey phim : phimList) {
                if (phimSet.add(phim)) {
                    phimDuyNhat.add(phim);
                }
            }
            // Ghi đè danh sách ban đầu với danh sách phim duy nhất
            phimList.clear();
            phimList.addAll(phimDuyNhat);*/

            if(!(newText==null)) {
                //Xóa ngược tránh trường hợp bị nhảy i lên thay vị trí bị xóa
                for (int i = phimList.size() - 1; i >= 0; i--) {
                    String tenPhim = phimList.get(i).getPhim().getTenPhim();
                    if (false == tenPhim.replace(" ", "").toLowerCase()
                            .contains(newText.replace(" ", "").toLowerCase())) {
                        phimList.remove(i);
                    }
                }

            }


            if(phimList.size()>0 && !phimList.isEmpty())
            {
                homeItemList.add(new HomeItem(ngayChieu, phimList));
            }
        }
        adapter = new HomeItemAdapter(homeItemList, getContext(), taiKhoan);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        txtNearByClicked = false;
    }

    /*void FilterOnAir2(@Nullable String newText){
        phimRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                phimTheoNgay = new HashMap<>();
                if (snapshot.exists()) {
                    Log.e("aloHF", snapshot.getChildrenCount()+"");
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        String ngayChieu = dataSnapshot.child("ngayChieu").getValue(String.class);
                        Phim phim = dataSnapshot.getValue(Phim.class);
                        String key = dataSnapshot.getKey();

                        if(newText.length()>0 && !newText.isEmpty() && phim.getTenPhim().replace(" ","").toLowerCase().contains(newText.replace(" ","").toLowerCase())
                                || newText.length()==0 && newText.isEmpty()) {
                            if (!phimTheoNgay.containsKey(ngayChieu))
                                phimTheoNgay.put(ngayChieu, new ArrayList<>());

                            phimTheoNgay.get(ngayChieu).add(new PhimAndKey(key, phim));
                        }

                    }
                    List<HomeItem> homeItemList = new ArrayList<>();
                    for (Map.Entry<String, List<PhimAndKey>> entry : phimTheoNgay.entrySet()) {
                        String ngayChieu = entry.getKey();
                        List<PhimAndKey> phimList = entry.getValue();
                        homeItemList.add(new HomeItem(ngayChieu, phimList));
                    }
                    adapter = new HomeItemAdapter(homeItemList, getContext(), taiKhoan);
                    recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
                    recyclerView.setAdapter(adapter);

                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }*/



    boolean CheckIfDateAhead(String phimDateString){
        // Lấy ngày hiện tại
        Calendar calendar = Calendar.getInstance();
        Date currentDate = calendar.getTime();

        //Đổi string thành date
        String pattern = "dd/MM/yyyy";
        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
        Date phimDate;
        try {
            phimDate = dateFormat.parse(phimDateString);

            //Tìm khoảng cách giữa ngày hiện tại và ngày chiếu
            long diffInMilliseconds = phimDate.getTime() - currentDate.getTime();
            long diffInDays = TimeUnit.MILLISECONDS.toDays(diffInMilliseconds);
            /*long diffInHours = TimeUnit.MILLISECONDS.toHours(diffInMilliseconds);
            long diffInMinutes = TimeUnit.MILLISECONDS.toMinutes(diffInMilliseconds);
            long diffInSeconds = TimeUnit.MILLISECONDS.toSeconds(diffInMilliseconds);*/
            if(diffInDays<=60 && diffInDays>0)
                return true;
        }
        catch (Exception e){Log.e("aloHFDateConvertCheck","fail");}

        return false;
    }
    boolean CheckIfDateBehind(String phimDateString){
        // Lấy ngày hiện tại
        Calendar calendar = Calendar.getInstance();
        Date currentDate = calendar.getTime();

        //Đổi string thành date
        String pattern = "dd/MM/yyyy";
        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
        Date phimDate;
        try {
            phimDate = dateFormat.parse(phimDateString);

            //Tìm khoảng cách giữa ngày hiện tại và ngày chiếu
            long diffInMilliseconds = currentDate.getTime() - phimDate.getTime();
            long diffInDays = TimeUnit.MILLISECONDS.toDays(diffInMilliseconds);
            /*long diffInHours = TimeUnit.MILLISECONDS.toHours(diffInMilliseconds);
            long diffInMinutes = TimeUnit.MILLISECONDS.toMinutes(diffInMilliseconds);
            long diffInSeconds = TimeUnit.MILLISECONDS.toSeconds(diffInMilliseconds);*/
            if(diffInDays >= 0 && diffInDays<=30)
                return true;
        }
        catch (Exception e){Log.e("aloHFDateConvertCheck","fail");}

        return false;
    }


}
