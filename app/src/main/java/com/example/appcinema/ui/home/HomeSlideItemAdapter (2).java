package com.example.appcinema.ui.home;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.appcinema.DetailsBookingActivity;
import com.example.appcinema.R;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.phim.PhimAndKey;
import com.example.appcinema.admin.taikhoan.TaiKhoan;

import java.util.List;

public class HomeSlideItemAdapter extends RecyclerView.Adapter<HomeSlideItemAdapter.HomeSlideItemViewHolder>{
    List<PhimAndKey> phimList;
    Context mContext;
    TaiKhoan taiKhoan;
    public HomeSlideItemAdapter( List<PhimAndKey> phimList, Context mContext, TaiKhoan taiKhoan) {
        this.phimList = phimList;
        this.mContext = mContext;
        this.taiKhoan = taiKhoan;
    }

    @NonNull
    @Override
    public HomeSlideItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.homeslide_item, parent, false);
        return new HomeSlideItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HomeSlideItemViewHolder holder, int position) {
        PhimAndKey phimAndKey = phimList.get(position);
        Phim phim = phimAndKey.getPhim();

        Glide.with(mContext).load(phim.getAnhPhim()).into(holder.image);
        holder.name.setText(phim.getTenPhim());
        holder.image.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(mContext, DetailsBookingActivity.class);
                Bundle b = new Bundle();
                b.putSerializable("phimAndKey", phimAndKey);
                b.putSerializable("taikhoan", taiKhoan);
                i.putExtras(b);
                mContext.startActivity(i);

                /*DetailFragment detailFragment = new DetailFragment();
                Bundle b = new Bundle();
                b.putSerializable("phim", phim);
                detailFragment.setArguments(b);

                FragmentManager fragmentManager = ((AppCompatActivity) mContext).getSupportFragmentManager();
                fragmentManager.beginTransaction()
                        .replace(R.id.frameLayout_main, detailFragment).addToBackStack(null).commit();*/
            }
        });
    }

    @Override
    public int getItemCount() {
        return phimList.size();
    }

    public class HomeSlideItemViewHolder extends RecyclerView.ViewHolder{
        ImageButton image;
        Button name;
        public HomeSlideItemViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.image);
            name = itemView.findViewById(R.id.name);
        }
    }
}
