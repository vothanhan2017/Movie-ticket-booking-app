package com.example.appcinema.ui.booking;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.appcinema.R;
import com.example.appcinema.admin.suatchieu.SuatChieu;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.phim.PhimAndKey;
import com.example.appcinema.admin.suatchieu.SuatChieuAndKey;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class BookingFragment extends Fragment {

    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference rapRef = mDatabase.child("rap");
    DatabaseReference scRef = mDatabase.child("suatchieu");

    TextView txtTenPhim, txtTomTat;
    RecyclerView rv_rap_booking;

    PhimAndKey phimAndKey = new PhimAndKey();

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_booking, container, false);

        txtTenPhim = view.findViewById(R.id.txtTenPhim);
        txtTomTat = view.findViewById(R.id.txtTomTat);
        rv_rap_booking = view.findViewById(R.id.rv_rap_booking);




        try {
            TaiKhoan taiKhoan = (TaiKhoan) getArguments().get("taikhoan");

            phimAndKey = (PhimAndKey) getArguments().get("phimAndKey");
            Phim phim = phimAndKey.getPhim();
            String key = phimAndKey.getKey();

            txtTenPhim.setText(phim.getTenPhim());
            txtTomTat.setText(phim.getTomTat());

            scRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    List<SuatChieuAndKey> suatChieuList = new ArrayList<>();
                    if(snapshot.exists()) {
                        for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                            SuatChieu suatChieu = dataSnapshot.getValue(SuatChieu.class);
                            String suatChieuKey = dataSnapshot.getKey();

                            if(suatChieu.getMaPhim().equals(key))
                                suatChieuList.add(new SuatChieuAndKey(suatChieuKey, suatChieu));
                        }
                        SuatChieuBookingAdapter adapter = new SuatChieuBookingAdapter(getContext(), suatChieuList, phimAndKey, taiKhoan);
                        rv_rap_booking.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL,false));
                        rv_rap_booking.setAdapter(adapter);
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });

        }
        catch (Exception e){}


        return view;
    }
        /*
        BookingViewModel dashboardViewModel =
                new ViewModelProvider(this).get(BookingViewModel.class);


        // Lấy reference đến LinearLayout bạn muốn thêm sự kiện click
        Button button = root.findViewById(R.id.btnBooking);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavController navController = Navigation.findNavController(requireActivity(), R.id.nav_host_fragment_activity_main);
                navController.navigate(R.id.seatFragment);
            }
        });
        ImageView backButton = root.findViewById(R.id.btnBack);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NavController navController = Navigation.findNavController(requireActivity(), R.id.nav_host_fragment_activity_main);
                navController.navigate(R.id.navigation_home);
            }
        });

        //final TextView textView = binding.textDashboard;
        //dashboardViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
*/
}