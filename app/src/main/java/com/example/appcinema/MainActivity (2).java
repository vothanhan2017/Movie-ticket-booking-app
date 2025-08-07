package com.example.appcinema;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;

import com.example.appcinema.admin.KhachHang_Gmail;
import com.example.appcinema.admin.khachhang.KhachHang;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.ui.booking.BookingFragment;
import com.example.appcinema.ui.cart.CartFragment;
import com.example.appcinema.ui.detail.DetailFragment;
import com.example.appcinema.ui.home.HomeFragment;
import com.example.appcinema.ui.notifications.NotificationsFragment;
import com.example.appcinema.ui.profile.ProfileFragment;
import com.example.appcinema.ui.ticket.TicketFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.FrameMetricsAggregator;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.appcinema.databinding.ActivityMainBinding;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {
    TaiKhoan taiKhoan;
    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();

    DatabaseReference taikhoanRef = mDatabase.child("taikhoan");
    DatabaseReference khachhangRef = mDatabase.child("khachhang");
    DatabaseReference khachhang_gmailRef = mDatabase.child("khachhang_gmail");

    HomeFragment homeFragment;
    CartFragment cartFragment;
    NotificationsFragment notificationsFragment;
    ProfileFragment profileFragment;

    String gmail;

    Bundle b = new Bundle();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        try{
            Intent i = getIntent();
            taiKhoan = (TaiKhoan) i.getExtras().get("taikhoan");
            gmail = i.getExtras().getString("gmail");

            homeFragment = new HomeFragment();
            cartFragment = new CartFragment();
            notificationsFragment = new NotificationsFragment();
            profileFragment = new ProfileFragment();



            if(taiKhoan != null) {


                TaoFragmentVaNav();
            }
            else if(gmail != null){
                Log.e("gmail",gmail+"");

                khachhang_gmailRef.orderByChild("gmail").equalTo(gmail).addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if(!snapshot.exists()){
                            DatabaseReference khgPush = khachhang_gmailRef.push();
                            String key = khgPush.getKey();
                            KhachHang_Gmail khachHangGmail = new KhachHang_Gmail(key,gmail);
                            khgPush.setValue(khachHangGmail);

                            taiKhoan = new TaiKhoan(key,key,false);

                            taikhoanRef.child(key).setValue(taiKhoan);
                            KhachHang khachHang = new KhachHang("",key,false,"","",0,"","");
                            khachhangRef.child(key).setValue(khachHang);

                            TaoFragmentVaNav();
                        }
                        else{
                            for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                                taikhoanRef.child(dataSnapshot.getKey()).addListenerForSingleValueEvent(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        if(snapshot.exists()){
                                            taiKhoan = snapshot.getValue(TaiKhoan.class);

                                            TaoFragmentVaNav();
                                        }
                                    }
                                    @Override
                                    public void onCancelled(@NonNull DatabaseError error) {}
                                });

                                break;
                            }
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {}
                });
            }

        }
        catch (Exception e){}





    }

    void TaoFragmentVaNav(){

        b.putSerializable("taikhoan", taiKhoan);

        homeFragment.setArguments(b);
        cartFragment.setArguments(b);
        notificationsFragment.setArguments(b);
        profileFragment.setArguments(b);

        LoadFragment(homeFragment);
        BottomNavigationView navView = findViewById(R.id.nav_view);


        navView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.navigation_home:
                        LoadFragment(homeFragment);
                        break;
                    case R.id.navigation_dashboard:
                        LoadFragment(cartFragment);
                        break;
                    case R.id.navigation_notifications:
                        LoadFragment(notificationsFragment);
                        break;
                    case R.id.navigation_profile:
                        LoadFragment(profileFragment);
                        break;
                    default:
                        throw new IllegalStateException("Unexpected value: " + item.getItemId());
                }
                return true;
            }
        });
    }

    public void LoadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.frameLayout_main, fragment).addToBackStack(null).commit();
    }
}
