package com.example.appcinema.admin.bap;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.appcinema.R;
import com.example.appcinema.admin.nuoc.Nuoc;
import com.example.appcinema.admin.nuoc.NuocAdapter;
import com.example.appcinema.admin.nuoc.nuoc_admin_Fragment;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.FirebaseDatabase;
import com.orhanobut.dialogplus.DialogPlus;
import com.orhanobut.dialogplus.ViewHolder;

import java.util.HashMap;
import java.util.Map;


public class BapAndNuocFragment extends Fragment {

    TextView tvThucan, tvDouong;
    boolean dangLaThucAn = true;
    SearchView searchView;
    Button btnAdd;
    BapAdapter bapAdapter;
    NuocAdapter nuocAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bap_and_nuoc, container, false);

        searchView = view.findViewById(R.id.searchView);
        tvThucan = view.findViewById(R.id.tvThucan);
        tvDouong = view.findViewById(R.id.tvDouong);
        btnAdd = view.findViewById(R.id.btnAdd);


        dangLaThucAn = true;

        LoadFragment(new bap_admin_Fragment());

        tvThucan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dangLaThucAn = true;
                LoadFragment(new bap_admin_Fragment());
            }
        });
        tvDouong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dangLaThucAn = false;
                LoadFragment(new nuoc_admin_Fragment());
            }
        });



        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }
            @Override
            public boolean onQueryTextChange(String query) {
                if(dangLaThucAn){
                    Bundle b = new Bundle();
                    b.putString("tuKhoaDeSearch", query);
                    bap_admin_Fragment bap_admin_fragment = new bap_admin_Fragment();
                    bap_admin_fragment.setArguments(b);
                    LoadFragment(bap_admin_fragment);
                }else {
                    Bundle b = new Bundle();
                    b.putString("tuKhoaDeSearch", query);
                    nuoc_admin_Fragment nuoc_admin_fragment = new nuoc_admin_Fragment();
                    nuoc_admin_fragment.setArguments(b);
                    LoadFragment(nuoc_admin_fragment);
                }
                return false;
            }
        });
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dangLaThucAn){final DialogPlus dialogPlus =DialogPlus.newDialog(requireActivity())
                        .setContentHolder(new ViewHolder(R.layout.updatebap))
                        .setExpanded(true, 1200)
                        .create();

                    View view = dialogPlus.getHolderView();

                    EditText viBap = view.findViewById(R.id.edtViBap);
                    EditText giaTien = view.findViewById(R.id.edtGiaTien);
                    EditText anhBap = view.findViewById(R.id.edtAnhBap);
                    Button btnUpdate = view.findViewById(R.id.btnUpdate);

                    dialogPlus.show();

                    btnUpdate.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Map<String, Object> map = new HashMap<>();
                            map.put("viBap",viBap.getText().toString());
                            map.put("giaTien",giaTien.getText().toString());
                            map.put("anhBap",anhBap.getText().toString());

                            Bap bap = new Bap(Double.parseDouble(giaTien.getText().toString()),
                                    viBap.getText().toString(),
                                    anhBap.getText().toString());

                            FirebaseDatabase.getInstance().getReference().child("bap")
                                    .push()
                                    .setValue(bap)
                                    .addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(Void unused) {
                                            Toast.makeText(requireActivity(), "Thêm thành công",Toast.LENGTH_SHORT).show();
                                            dialogPlus.dismiss();
                                        }
                                    })
                                    .addOnFailureListener(new OnFailureListener() {
                                        @Override
                                        public void onFailure(@NonNull Exception e) {
                                            Toast.makeText(requireActivity(), "Thêm fail",Toast.LENGTH_SHORT).show();
                                            dialogPlus.dismiss();
                                        }
                                    });

                        }
                    });}
                else {
                    final DialogPlus dialogPlus =DialogPlus.newDialog(requireActivity())
                            .setContentHolder(new ViewHolder(R.layout.updatenuoc))
                            .setExpanded(true, 1200)
                            .create();

                    View view = dialogPlus.getHolderView();

                    EditText tenNuoc = view.findViewById(R.id.edtTenNuoc);
                    EditText giaTien = view.findViewById(R.id.edtGiaTien);
                    EditText anhNuoc = view.findViewById(R.id.edtAnhNuoc);
                    Button btnUpdate = view.findViewById(R.id.btnUpdate);

                    dialogPlus.show();

                    btnUpdate.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            Map<String, Object> map = new HashMap<>();
                            map.put("tenNuoc",tenNuoc.getText().toString());
                            map.put("giaTien",Double.parseDouble(giaTien.getText().toString()));
                            map.put("anhNuoc",anhNuoc.getText().toString());


                            Nuoc nuoc = new Nuoc(Double.parseDouble(giaTien.getText().toString()),
                                    tenNuoc.getText().toString(),
                                    anhNuoc.getText().toString());

                            FirebaseDatabase.getInstance().getReference().child("nuoc")
                                    .push()
                                    .setValue(nuoc)
                                    .addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(Void unused) {
                                            Toast.makeText(requireActivity(), "Thêm thành công",Toast.LENGTH_SHORT).show();
                                            dialogPlus.dismiss();
                                        }
                                    })
                                    .addOnFailureListener(new OnFailureListener() {
                                        @Override
                                        public void onFailure(@NonNull Exception e) {
                                            Toast.makeText(requireActivity(), "Thêm fail",Toast.LENGTH_SHORT).show();
                                            dialogPlus.dismiss();
                                        }
                                    });
                        }
                    });
                }
            }
        });
        return view;

    }
    void LoadFragment(Fragment fragment) {
        getParentFragmentManager().beginTransaction().replace(R.id.frame_food_drink_activity, fragment).addToBackStack(null).commit();
    }

}