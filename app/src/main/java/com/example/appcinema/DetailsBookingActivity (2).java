package com.example.appcinema;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.appcinema.ui.booking.BookingFragment;
import com.example.appcinema.ui.detail.DetailFragment;

public class DetailsBookingActivity extends AppCompatActivity {

    TextView txtChiTiet,txtDatVe;
    ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_booking);

        txtChiTiet = findViewById(R.id.txtChiTiet);
        txtDatVe = findViewById(R.id.txtDatVe);
        btnBack = findViewById(R.id.btnBack);

        DetailFragment detailFragment = new DetailFragment();
        BookingFragment bookingFragment = new BookingFragment();
        try {
            Bundle b = getIntent().getExtras();
            detailFragment.setArguments(b);
            bookingFragment.setArguments(b);
        } catch (Exception e) {}

        LoadFragment(detailFragment);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        txtChiTiet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoadFragment(detailFragment);
            }
        });

        txtDatVe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoadFragment(bookingFragment);
            }
        });
    }

    public void LoadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.frame_detailsbooking, fragment).addToBackStack(null).commit();
    }
}