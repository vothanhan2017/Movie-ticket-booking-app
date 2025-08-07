package com.example.appcinema;



import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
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

import com.bumptech.glide.Glide;
import com.example.appcinema.admin.KhachHang_Gmail;
import com.example.appcinema.admin.MainAdminActivity;
import com.example.appcinema.admin.taikhoan.Admin;
import com.example.appcinema.admin.taikhoan.TaiKhoan;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.SignInButton;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.GoogleAuthProvider;

import java.util.Objects;

import org.w3c.dom.Text;

public class LoginActivity extends AppCompatActivity {
    FirebaseAuth auth;
    GoogleSignInClient googleSignInClient;

    private final ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
        @Override
        public void onActivityResult(ActivityResult result) {
            if (result.getResultCode() == RESULT_OK) {
                Task<GoogleSignInAccount> accountTask = GoogleSignIn.getSignedInAccountFromIntent(result.getData());
                try {
                    GoogleSignInAccount signInAccount = accountTask.getResult(ApiException.class);
                    AuthCredential authCredential = GoogleAuthProvider.getCredential(signInAccount.getIdToken(), null);
                    auth.signInWithCredential(authCredential).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()) {
                                auth = FirebaseAuth.getInstance();

                                Toast.makeText(LoginActivity.this, "Signed in successfully!", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(LoginActivity.this, "Failed to sign in: " + task.getException(), Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                } catch (ApiException e) {
                    e.printStackTrace();
                }
            }
        }
    });

    EditText editTextTextPhone, editTextTextPassword;
    Button btnLogin;
    TextView txtRegister, textNotifyPass, textNotifyPhone;
    TextView loginByGmail;
    DatabaseReference mDatabase = FirebaseDatabase.getInstance().getReference();

    DatabaseReference taikhoanRef = mDatabase.child("taikhoan");
    DatabaseReference khachhangRef = mDatabase.child("khachhang");
    DatabaseReference khachhang_gmailRef = mDatabase.child("khachhang_gmail");
    DatabaseReference adminRef = mDatabase.child("admin");


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        FirebaseApp.initializeApp(this);

        GoogleSignInOptions options = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.client_id))
                .requestEmail()
                .build();
        googleSignInClient = GoogleSignIn.getClient(LoginActivity.this, options);

        auth = FirebaseAuth.getInstance();

        SignInButton signInButton = findViewById(R.id.signIn);
        signInButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                /*Intent intent = googleSignInClient.getSignInIntent();
                activityResultLauncher.launch(intent);*/


                boolean ok = true;
                while (ok){
                    ok =  false;
                    try {
                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                        Bundle b = new Bundle();
                        b.putString("gmail", auth.getCurrentUser().getEmail()+"");
                        intent.putExtras(b);
                        startActivity(intent);
                    } catch (Exception e){
                        Intent intent = googleSignInClient.getSignInIntent();
                        activityResultLauncher.launch(intent);
                        ok = true;
                    }
                }
            }
        });





        editTextTextPhone = findViewById(R.id.editTextTextPhone);
        editTextTextPassword = findViewById(R.id.editTextTextPassword);
        btnLogin = findViewById(R.id.btnLogin);
        txtRegister = findViewById(R.id.txtRegister);
        textNotifyPass = findViewById(R.id.textNotifyPass);
        textNotifyPhone = findViewById(R.id.textNotifyPhone);


        Intent i = getIntent();
        if (i != null && i.getExtras() != null && i.getExtras().get("taikhoan") != null) {
            TaiKhoan taiKhoan = (TaiKhoan) i.getExtras().get("taikhoan");
            editTextTextPhone.setText(taiKhoan.getSoDT());
            editTextTextPassword.setText(taiKhoan.getMatKhau());
        }


        KiemTraDinhDanhEditText();

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkTaiKhoanExist();
            }
        });


        txtRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(i);
            }
        });

    }

    void checkTaiKhoanExist() {
        String soDT = editTextTextPhone.getText().toString();
        String mk = editTextTextPassword.getText().toString();

        adminRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    Admin admin = snapshot.getValue(Admin.class);
                    if (admin.getSoDT().equals(soDT) && admin.getMatKhau().equals(mk)) {
                        try {
                            Intent i = new Intent(LoginActivity.this, MainAdminActivity.class);
                            startActivity(i);
                        } catch (Exception e) {
                            btnLogin.setText("Thử lại");
                        }
                    } else if (admin.getSoDT().equals(soDT) && !admin.getMatKhau().equals(mk)) {
                        textNotifyPass.setText("Sai mật khẩu");
                        textNotifyPass.setTextColor(Color.RED);
                        btnLogin.setEnabled(false);
                    }
                    else {
                        taikhoanRef.addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if (snapshot.exists()) {
                                    for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                                        TaiKhoan taiKhoan = dataSnapshot.getValue(TaiKhoan.class);
                                        if (taiKhoan.getSoDT().equals(soDT) && taiKhoan.getMatKhau().equals(mk)) {
                                            if (taiKhoan.isTrangThaiKhoa()) {
                                                textNotifyPhone.setText("Số điện thoại đã bị khóa");
                                                textNotifyPhone.setTextColor(Color.RED);
                                                btnLogin.setEnabled(false);
                                            } else {
                                                try {
                                                    Intent i = new Intent(LoginActivity.this, MainActivity.class);
                                                    Bundle b = new Bundle();
                                                    b.putSerializable("taikhoan", taiKhoan);
                                                    i.putExtras(b);
                                                    startActivity(i);
                                                } catch (Exception e) {
                                                    btnLogin.setText("Thử lại");
                                                }
                                                break;
                                            }
                                        } else if (taiKhoan.getSoDT().equals(soDT) && !taiKhoan.getMatKhau().equals(mk)) {
                                            textNotifyPass.setText("Sai mật khẩu");
                                            textNotifyPass.setTextColor(Color.RED);
                                            btnLogin.setEnabled(false);
                                        } else {
                                            textNotifyPhone.setText("Số điện thoại chưa đăng ký");
                                            textNotifyPhone.setTextColor(Color.RED);
                                            btnLogin.setEnabled(false);
                                        }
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

    void KiemTraDinhDanhEditText() {

        editTextTextPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String phone = s.toString();
                if (phone.trim().length() != 10) {
                    textNotifyPhone.setText("Độ dài số điện thoại là 10 số");
                    textNotifyPhone.setTextColor(Color.RED);
                }
                unLockLoginBtn();
            }

            @Override
            public void afterTextChanged(Editable s) {
                String phone = s.toString();
                if (phone.trim().length() == 10) {
                    textNotifyPhone.setText("Số điện thoại");
                    textNotifyPhone.setTextColor(Color.WHITE);
                }
                unLockLoginBtn();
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
                    textNotifyPass.setText("Độ dài mật khẩu tối thiểu là 8");
                    textNotifyPass.setTextColor(Color.RED);
                }

                unLockLoginBtn();
            }

            @Override
            public void afterTextChanged(Editable s) {
                String mk = s.toString();
                if (mk.trim().length() >= 8) {
                    textNotifyPass.setText("Mật khẩu");
                    textNotifyPass.setTextColor(Color.WHITE);
                }
                unLockLoginBtn();
            }
        });
    }


    void unLockLoginBtn() {
        if (editTextTextPhone.getText().toString().trim().length() > 0
                && editTextTextPassword.getText().toString().trim().length() > 0
                && textNotifyPhone.getCurrentTextColor() != Color.RED
                && textNotifyPass.getCurrentTextColor() != Color.RED)
            btnLogin.setEnabled(true);
        else
            btnLogin.setEnabled(false);
    }
}