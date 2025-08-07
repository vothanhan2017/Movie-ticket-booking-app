package com.example.appcinema.admin.bap;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.appcinema.R;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


public class bap_admin_Fragment extends Fragment {

    RecyclerView rcv_bap;
    DatabaseReference databaseReference;
    BapAdapter bapAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        /*return inflater.inflate(R.layout.fragment_bap_admin_, container, false);*/
        databaseReference = FirebaseDatabase.getInstance().getReference();
        View view = inflater.inflate(R.layout.fragment_bap_admin_, container,false);

        DatabaseReference bapRef = databaseReference.child("bap");
        FirebaseRecyclerOptions<Bap> options = new FirebaseRecyclerOptions.Builder<Bap>()
                .setQuery(bapRef, Bap.class)
                .build();;

        try{
            String tuKhoaDeSearch = getArguments().getString("tuKhoaDeSearch");
            bapRef = databaseReference.child("bap");
            options = new FirebaseRecyclerOptions.Builder<Bap>()
                    .setQuery(bapRef.orderByChild("viBap").startAt(tuKhoaDeSearch)
                            .endAt(tuKhoaDeSearch+"~"), Bap.class)
                    .build();
        }
        catch (Exception e) {
        }

        bapAdapter = new BapAdapter(options, getContext());
        rcv_bap = view.findViewById(R.id.rcv_bap);
        rcv_bap.setLayoutManager(new LinearLayoutManager(getContext()));
        rcv_bap.setAdapter(bapAdapter);
        return view;
    }
    @Override
    public void onStart() {
        super.onStart();
        bapAdapter.startListening();
    }

    @Override
    public void onStop() {
        super.onStop();
        bapAdapter.stopListening();
    }
}