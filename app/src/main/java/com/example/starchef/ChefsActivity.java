package com.example.starchef;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.starchef.data.DataRepository;

public class ChefsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chefs);

        RecyclerView rv = findViewById(R.id.rvChefsList);
        rv.setLayoutManager(new GridLayoutManager(this, 3));
        rv.setAdapter(new ChefAdapter(this, DataRepository.getTopChefs()));
    }
}
