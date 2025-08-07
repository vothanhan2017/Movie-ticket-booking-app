package com.example.appcinema.admin.nuoc;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appcinema.R;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class nuoc_admin_Fragment extends Fragment {
    RecyclerView rcv_nuoc;
    DatabaseReference databaseReference;
    NuocAdapter nuocAdapter;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        /*return inflater.inflate(R.layout.fragment_nuoc_admin_, container, false);*/
        databaseReference = FirebaseDatabase.getInstance().getReference();
        View view = inflater.inflate(R.layout.fragment_nuoc_admin_, container,false);

        DatabaseReference nuocRef = databaseReference.child("nuoc");
        FirebaseRecyclerOptions<Nuoc> options = new FirebaseRecyclerOptions.Builder<Nuoc>()
                .setQuery(nuocRef, Nuoc.class)
                .build();;

        try{
            String tuKhoaDeSearch = getArguments().getString("tuKhoaDeSearch");
            nuocRef = databaseReference.child("nuoc");
            options = new FirebaseRecyclerOptions.Builder<Nuoc>()
                    .setQuery(nuocRef.orderByChild("tenNuoc").startAt(tuKhoaDeSearch)
                            .endAt(tuKhoaDeSearch+"~"), Nuoc.class)
                    .build();
        }
        catch (Exception e) {
        }

        nuocAdapter = new NuocAdapter(options, getContext());
        rcv_nuoc = view.findViewById(R.id.rcv_nuoc);
        rcv_nuoc.setLayoutManager(new LinearLayoutManager(getContext()));
        rcv_nuoc.setAdapter(nuocAdapter);
        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        nuocAdapter.startListening();
    }

    @Override
    public void onStop() {
        super.onStop();
        nuocAdapter.stopListening();
    }
}