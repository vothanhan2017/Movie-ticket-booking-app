package com.example.appcinema;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;

import java.io.IOException;
import java.util.Arrays;

public class SubmitThanhToanActivity extends AppCompatActivity {

    ImageView ivAnh;
    TextView txtRead;
    Button btnUpAnh, btnChonAnh;
    String imageURL;
    Uri uri;
    TextRecognizer textRecognizer;
    String keyHoaDon="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_submit_thanh_toan);

        btnUpAnh = findViewById(R.id.btnUpAnh);
        btnUpAnh.setEnabled(false);
        ivAnh = findViewById(R.id.ivAnh);
        btnChonAnh = findViewById(R.id.btnChonAnh);
        txtRead = findViewById(R.id.txtRead);

        textRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);

        try {
            keyHoaDon = getIntent().getExtras().getString("keyHoaDon");
        }catch (Exception e){}

        ActivityResultLauncher<Intent> activityResultLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult o) {
                if(o.getResultCode() == Activity.RESULT_OK){
                    Intent data = o.getData();
                    uri = data.getData();
                    ivAnh.setImageURI(uri);
                    recognizeText();
                }
                else{
                    Toast.makeText(SubmitThanhToanActivity.this, "No Image Selected", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnChonAnh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent  intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                activityResultLauncher.launch(intent);
            }
        });

        btnUpAnh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                StorageReference storageReference = FirebaseStorage.getInstance().getReference().child("thanhtoanimg").child(keyHoaDon);

                storageReference.putFile(uri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                        Task<Uri> uriTask = taskSnapshot.getStorage().getDownloadUrl();
                        while (!uriTask.isComplete());
                        Uri urlImage = uriTask.getResult();
                        imageURL = urlImage.toString();

                        DatabaseReference hoadonXMRef = FirebaseDatabase.getInstance().getReference().child("hoadon_xacminh");
                        hoadonXMRef.child(keyHoaDon).setValue(imageURL).addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void unused) {

                                Intent i = new Intent(SubmitThanhToanActivity.this,ChiTietHoaDonKHActivity.class);
                                Bundle b = new Bundle();
                                b.putString("keyHoaDon", keyHoaDon);
                                i.putExtras(b);

                                btnUpAnh.setEnabled(false);

                                startActivity(i);
                            }
                        });
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(SubmitThanhToanActivity.this, "Failed", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

    }

    private void recognizeText() {
        if(uri != null){
            try{
                InputImage inputImage = InputImage.fromFilePath(SubmitThanhToanActivity.this, uri);

                Task<Text> result = textRecognizer.process(inputImage).addOnSuccessListener(new OnSuccessListener<Text>() {
                    @Override
                    public void onSuccess(Text text) {
                        String recognizeText = text.getText();

                        String temp = recognizeText.replace("\n"," ");

                        String[] split = temp.split(" ");

                        String record = "";

                        for(int i = 1; i < split.length; i++){
                            if(split[i-1].equals("công") && split[i].contains("d")){
                                record = split[i];
                                record = record.replace("d","");
                                record = record.replace(".","");
                                break;
                            }
                        }

                        double giaXacMinh = Double.parseDouble(record);

                        DatabaseReference hoadonRef = FirebaseDatabase.getInstance().getReference().child("hoadon");
                        hoadonRef.child(keyHoaDon).child("tongGiaTien").addListenerForSingleValueEvent(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                if(snapshot.exists()){
                                    Double giaTienCanTT = snapshot.getValue(Double.class);

                                    if(giaTienCanTT >= giaXacMinh){
                                        btnUpAnh.setEnabled(true);
                                        btnChonAnh.setEnabled(false);
                                        hoadonRef.child(keyHoaDon).child("trangThai").setValue("Da thanh toan");
                                    }
                                    else{
                                        Toast.makeText(SubmitThanhToanActivity.this, "So tien chua du", Toast.LENGTH_SHORT).show();
                                        btnUpAnh.setEnabled(false);
                                        btnChonAnh.setEnabled(true);
                                    }
                                }
                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });

                        txtRead.setText(recognizeText);
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(SubmitThanhToanActivity.this, "Can't read", Toast.LENGTH_SHORT).show();
                    }
                });
            }
            catch (Exception e){}
        }
    }

}