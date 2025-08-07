package com.example.appcinema.admin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;

import com.example.appcinema.R;
import com.example.appcinema.admin.bap.BapAndNuocFragment;
import com.example.appcinema.admin.hoadon.HoaDonAdminFragment;
import com.example.appcinema.admin.phim.PhimAdminFragment;
import com.example.appcinema.admin.rap.RapAdminFragment;
import com.example.appcinema.admin.suatchieu.SuatChieuAdminFragment;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.admin.taikhoan.TaiKhoanAdminFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainAdminActivity extends AppCompatActivity {
    TaiKhoan taiKhoan;
    BottomNavigationView navView;

    int currentBottomNav = 1;
    Button btnMore;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_admin);

        TaiKhoanAdminFragment taiKhoanAdminFragment = new TaiKhoanAdminFragment();
        PhimAdminFragment phimAdminFragment = new PhimAdminFragment();
        RapAdminFragment rapAdminFragment = new RapAdminFragment();
        HoaDonAdminFragment hoaDonAdminFragment = new HoaDonAdminFragment();

        BapAndNuocFragment bapAndNuocFragment = new BapAndNuocFragment();

        SuatChieuAdminFragment suatChieuAdminFragment = new SuatChieuAdminFragment();

        try{
            Intent i = getIntent();
            taiKhoan = (TaiKhoan) i.getExtras().get("taikhoan");
            Bundle b = new Bundle();
            b.putSerializable("taikhoan", taiKhoan);

            taiKhoanAdminFragment.setArguments(b);
            phimAdminFragment.setArguments(b);
            rapAdminFragment.setArguments(b);
            hoaDonAdminFragment.setArguments(b);
        }

        catch (Exception e){}
        LoadFragment(taiKhoanAdminFragment);
        navView = findViewById(R.id.admin_nav_view);
        btnMore = findViewById(R.id.btnMore);


        navView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()){
                    case R.id.navigation_account:
                        LoadFragment(taiKhoanAdminFragment);
                        break;
                    case R.id.navigation_film:
                        LoadFragment(phimAdminFragment);
                        break;
                    case R.id.navigation_cinema:
                        LoadFragment(rapAdminFragment);
                        break;
                    case R.id.navigation_bill:
                        LoadFragment(hoaDonAdminFragment);
                        break;
                    case R.id.navigation_bapnuoc:
                        LoadFragment(bapAndNuocFragment);
                        break;
                    default:
                        throw new IllegalStateException("Unexpected value: " + item.getItemId());
                }
                return true;
            }
        });


        btnMore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(currentBottomNav == 1) {
                    navView.getMenu().clear();
                    navView.inflateMenu(R.menu.bottom_nav_suatchieu);
                    currentBottomNav = 2;
                }
                else if(currentBottomNav == 2){
                    navView.getMenu().clear();
                    navView.inflateMenu(R.menu.bottom_nav_admenu);
                    currentBottomNav = 1;
                }
            }
        });
    }

    void LoadFragment(Fragment fragment){
        getSupportFragmentManager().beginTransaction().replace(R.id.adminMain_frame, fragment).addToBackStack(null).commit();    }
}