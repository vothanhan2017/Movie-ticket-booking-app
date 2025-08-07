package com.example.appcinema.ui.home;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.R;
import com.example.appcinema.admin.taikhoan.TaiKhoan;

import java.util.List;

public class HomeItemAdapter extends RecyclerView.Adapter<HomeItemAdapter.HomeItemViewHolder>{

    List<HomeItem> homeItemList;
    Context mContext;
    TaiKhoan taiKhoan;
    public HomeItemAdapter(List<HomeItem> homeItemList, Context context, TaiKhoan taiKhoan) {
        this.homeItemList = homeItemList;
        mContext = context;
        this.taiKhoan = taiKhoan;
    }

    @NonNull
    @Override
    public HomeItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.home_item, parent, false);
        return new HomeItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HomeItemViewHolder holder, int position) {
        HomeItem homeItem = homeItemList.get(position);

        holder.date.setText(homeItem.getNgayChieu());

        HomeSlideItemAdapter adapter = new HomeSlideItemAdapter(homeItem.getPhimList(), mContext, taiKhoan);
        holder.recyclerViewChild.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.HORIZONTAL, false));
        holder.recyclerViewChild.setAdapter(adapter);

    }

    @Override
    public int getItemCount() {
        return homeItemList.size();
    }

    public class HomeItemViewHolder extends RecyclerView.ViewHolder{
        TextView date;
        RecyclerView recyclerViewChild;
        public HomeItemViewHolder(@NonNull View itemView) {
            super(itemView);

            date = itemView.findViewById(R.id.date);
            recyclerViewChild = itemView.findViewById(R.id.recyclerViewChild);
        }
    }
}
