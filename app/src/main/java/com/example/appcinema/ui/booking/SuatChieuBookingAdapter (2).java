package com.example.appcinema.ui.booking;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.R;
import com.example.appcinema.admin.suatchieu.SuatChieu;
import com.example.appcinema.admin.phim.PhimAndKey;
import com.example.appcinema.admin.suatchieu.SuatChieuAndKey;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.ui.seat.SeatFragment;

import java.util.List;

public class SuatChieuBookingAdapter extends RecyclerView.Adapter<SuatChieuBookingAdapter.SuatChieuBookingViewHolder> {

    Context mContext;
    List<SuatChieuAndKey> suatChieuList;
    PhimAndKey phimAndKey;
    TaiKhoan taiKhoan;

    public SuatChieuBookingAdapter(Context mContext, List<SuatChieuAndKey> suatChieuList, PhimAndKey phimAndKey, TaiKhoan taiKhoan) {
        this.mContext = mContext;
        this.suatChieuList = suatChieuList;
        this.phimAndKey = phimAndKey;
        this.taiKhoan = taiKhoan;
    }

    @NonNull
    @Override
    public SuatChieuBookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.rv_suatchieu_booking,parent,false);
        return new SuatChieuBookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SuatChieuBookingViewHolder holder, int position) {
        SuatChieuAndKey suatChieuAndKey = suatChieuList.get(position);
        SuatChieu suatChieu = suatChieuAndKey.getSuatChieu();

        holder.btnRap.setText(suatChieu.getNgayChieu()
                + "\n" + suatChieu.getGioBatDau()
                + "\n" + suatChieu.getMaPhim()
                + "\n" + suatChieu.getMaRap()
                + "\n" + suatChieu.getMaPhong()
        );

        holder.btnRap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SeatFragment seatFragment = new SeatFragment();
                Bundle b = new Bundle();
                b.putSerializable("suatChieuAndKey", suatChieuAndKey);
                b.putSerializable("phimAndKey", phimAndKey);
                b.putSerializable("taikhoan", taiKhoan);
                seatFragment.setArguments(b);

                FragmentManager fragmentManager = ((AppCompatActivity) mContext).getSupportFragmentManager();
                fragmentManager.beginTransaction()
                        .replace(R.id.frame_detailsbooking, seatFragment).addToBackStack(null).commit();
            }
        });
    }

    @Override
    public int getItemCount() {
        return suatChieuList.size();
    }

    public class SuatChieuBookingViewHolder extends RecyclerView.ViewHolder{
        Button btnRap;
        public SuatChieuBookingViewHolder(@NonNull View itemView) {
            super(itemView);
            btnRap = itemView.findViewById(R.id.btnRap);
        }
    }
}
