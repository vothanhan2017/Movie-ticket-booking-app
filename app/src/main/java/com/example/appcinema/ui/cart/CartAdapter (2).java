package com.example.appcinema.ui.cart;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.appcinema.ChiTietHoaDonKHActivity;
import com.example.appcinema.R;
import com.example.appcinema.admin.hoadon.HoaDon;
import com.example.appcinema.admin.hoadon.HoaDonAndKey;
import com.example.appcinema.admin.phim.Phim;
import com.example.appcinema.admin.phim.PhimAdapter;
import com.example.appcinema.admin.suatchieu.SuatChieu;
import com.example.appcinema.admin.ve.Ve;
import com.example.appcinema.ui.seat.GheBookingAdapter;
import com.firebase.ui.database.FirebaseArray;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import org.w3c.dom.Text;

import java.nio.file.Files;
import java.util.List;

public class CartAdapter extends FirebaseRecyclerAdapter<HoaDon, CartAdapter.CartViewHolder> {

    Context context;

    public CartAdapter(@NonNull FirebaseRecyclerOptions<HoaDon> options, Context context) {
        super(options);
        this.context = context;
    }

    @Override
    protected void onBindViewHolder(@NonNull CartViewHolder holder, int position, @NonNull HoaDon model) {
        DatabaseReference posi = getRef(position);
        String hoadonKey = posi.getKey();

        DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
        DatabaseReference veRef = mDatabase.child("ve");
        DatabaseReference suatchieuRef = mDatabase.child("suatchieu");
        DatabaseReference phimRef = mDatabase.child("phim");

        holder.txtDateCart.setText(model.getNgayDat());
        holder.txtPriceCart.setText(String.valueOf(model.getTongGiaTien()));
        holder.txtPaidState.setText(model.getTrangThai());
        if(model.getTrangThai().equals("Da thanh toan")) holder.txtPaidState.setTextColor(Color.GREEN);
        else if(model.getTrangThai().equals("Da huy")) holder.txtPaidState.setTextColor(Color.RED);
        else holder.txtPaidState.setTextColor(Color.YELLOW);

        veRef.orderByChild("maHD").equalTo(hoadonKey).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if(snapshot.exists()){
                    String gheString = "";
                    for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                        Ve ve = dataSnapshot.getValue(Ve.class);

                        gheString = gheString + " - " + (ve.getSttHang() + ve.getSttGhe());

                        suatchieuRef.child(ve.getMaSuat()).addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if(snapshot.exists()){
                                    SuatChieu suatChieu = snapshot.getValue(SuatChieu.class);

                                    phimRef.child(suatChieu.getMaPhim()).addListenerForSingleValueEvent(new ValueEventListener() {
                                        @Override
                                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                                            if(snapshot.exists()){
                                                Phim phim = snapshot.getValue(Phim.class);

                                                Glide.with(context).load(phim.getAnhPhim())
                                                        .placeholder(R.drawable.ic_launcher_foreground)
                                                        .optionalCenterCrop()
                                                        .into(holder.imgPhimCart);
                                            }
                                        }

                                        @Override
                                        public void onCancelled(@NonNull DatabaseError error) {

                                        }
                                    });
                                }
                            }
                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {}
                        });

                        break;
                    }
                    holder.txtSeatListCart.setText(gheString);
                }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        holder.btnCartDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(context, ChiTietHoaDonKHActivity.class);
                Bundle b = new Bundle();
                b.putString("keyHoaDon", hoadonKey);
                i.putExtras(b);
                context.startActivity(i);
            }
        });
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.rv_cart_fragment,parent,false);
        return new CartViewHolder(view);
    }


    public class CartViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPhimCart;
        TextView txtPriceCart, txtPaidState, txtSeatListCart, txtDateCart;
        Button btnCartDetail;
        public CartViewHolder(@NonNull View itemView) {
            super(itemView);

            imgPhimCart = itemView.findViewById(R.id.imgPhimCart);
            txtPriceCart = itemView.findViewById(R.id.txtPriceCart);
            txtPaidState = itemView.findViewById(R.id.txtPaidState);
            txtSeatListCart = itemView.findViewById(R.id.txtSeatListCart);
            txtDateCart = itemView.findViewById(R.id.txtDateCart);
            btnCartDetail = itemView.findViewById(R.id.btnCartDetail);
        }
    }
}
