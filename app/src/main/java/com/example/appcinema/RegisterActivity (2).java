package com.example.appcinema;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.example.appcinema.admin.taikhoan.TaiKhoanAdapter;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class RegisterActivity extends AppCompatActivity {

    EditText editTextPhone, editTextTextPassword, editTextTextPasswordConfirm;
    Button btnRegister;
    TextView txtLogin, txtNotifyDT, txtNotifyMK, txtNotifyCMK;
    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();
    DatabaseReference taikhoanRef = mDatabase.child("taikhoan");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editTextPhone = findViewById(R.id.editTextPhone);
        editTextTextPassword = findViewById(R.id.editTextTextPassword);
        editTextTextPasswordConfirm = findViewById(R.id.editTextTextPasswordConfirm);
        btnRegister = findViewById(R.id.btnRegister);
        txtLogin = findViewById(R.id.txtLogin);
        txtNotifyDT = findViewById(R.id.txtNotifyDT);
        txtNotifyMK = findViewById(R.id.txtNotifyMK);
        txtNotifyCMK = findViewById(R.id.txtNotifyCMK);

        txtLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        KiemTraDinhDanhEditText();

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    insert();
            }
        });


    }

    boolean arePasswordsMatching() {

        String password = editTextTextPassword.getText().toString();
        String confirmPassword = editTextTextPasswordConfirm.getText().toString();

        return password.equals(confirmPassword);
    }

    void checkPhoneDuplicated() {
        String phone = editTextPhone.getText().toString();

        mDatabase.child("admin").child("soDT").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists())
                    if (phone.equals(snapshot.getValue(String.class))) {
                        txtNotifyDT.setText("Số điện thoại đã tồn tại");
                        txtNotifyDT.setTextColor(Color.RED);
                        btnRegister.setEnabled(false);
                    }
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });

        taikhoanRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                        TaiKhoan taiKhoan = dataSnapshot.getValue(TaiKhoan.class);
                        if (taiKhoan.getSoDT().equals(phone)) {
                            txtNotifyDT.setText("Số điện thoại đã tồn tại");
                            txtNotifyDT.setTextColor(Color.RED);
                            btnRegister.setEnabled(false);

                            break;
                        }
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

    }

    void insert() {
        TaiKhoan taiKhoan = new TaiKhoan(editTextPhone.getText().toString(),
                editTextTextPassword.getText().toString() ,false);

        taikhoanRef.push().setValue(taiKhoan)
                .addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Intent i = new Intent(RegisterActivity.this, LoginActivity.class);
                        Bundle b = new Bundle();
                        b.putSerializable("taikhoan", taiKhoan);
                        i.putExtras(b);
                        startActivity(i);
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(RegisterActivity.this, "Tạo tài khoản không thành công", Toast.LENGTH_LONG).show();
                    }
                });
    }

    void unLockRegisterBtn() {
        if (editTextPhone.getText().toString().trim().length() > 0
                && editTextTextPassword.getText().toString().trim().length() > 0
                && editTextTextPasswordConfirm.getText().toString().trim().length() > 0
                && txtNotifyDT.getCurrentTextColor() != Color.RED
                && txtNotifyMK.getCurrentTextColor() != Color.RED
                && txtNotifyCMK.getCurrentTextColor() != Color.RED)
            btnRegister.setEnabled(true);
        else
            btnRegister.setEnabled(false);
    }

    void KiemTraDinhDanhEditText() {

        editTextPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String phone = s.toString();
                if (phone.trim().length() != 10) {
                    txtNotifyDT.setText("Độ dài số điện thoại là 10 số");
                    txtNotifyDT.setTextColor(Color.RED);
                }
                unLockRegisterBtn();
            }

            @Override
            public void afterTextChanged(Editable s) {
                String phone = s.toString();
                if (phone.trim().length() == 10) {
                    txtNotifyDT.setText("Số điện thoại");
                    txtNotifyDT.setTextColor(Color.WHITE);
                }
                unLockRegisterBtn();
                checkPhoneDuplicated();
            }
        });

        editTextTextPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String mk = s.toString();
                if (mk.trim().length() < 8) {
                    txtNotifyMK.setText("Độ dài mật khẩu tối thiểu là 8");
                    txtNotifyMK.setTextColor(Color.RED);
                }

                if (editTextTextPasswordConfirm.getText().toString().trim().length() > 0
                        && !arePasswordsMatching()) {
                    txtNotifyCMK.setText("Cần nhập giống với mật khẩu đã nhập");
                    txtNotifyCMK.setTextColor(Color.RED);
                }
                unLockRegisterBtn();
            }

            @Override
            public void afterTextChanged(Editable s) {
                String mk = s.toString();
                if (mk.trim().length() >= 8) {
                    txtNotifyMK.setText("Mật khẩu");
                    txtNotifyMK.setTextColor(Color.WHITE);
                }

                if (editTextTextPasswordConfirm.getText().toString().trim().length() > 0
                        && arePasswordsMatching()) {
                    txtNotifyCMK.setText("Nhập lại mật khẩu");
                    txtNotifyCMK.setTextColor(Color.WHITE);
                }
                unLockRegisterBtn();
            }
        });

        editTextTextPasswordConfirm.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (!arePasswordsMatching()) {
                    txtNotifyCMK.setText("Cần nhập giống với mật khẩu đã nhập");
                    txtNotifyCMK.setTextColor(Color.RED);
                }
                unLockRegisterBtn();
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (arePasswordsMatching()) {
                    txtNotifyCMK.setText("Nhập lại mật khẩu");
                    txtNotifyCMK.setTextColor(Color.WHITE);
                }
                unLockRegisterBtn();
            }
        });
    }

}