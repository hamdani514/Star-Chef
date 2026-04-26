package com.example.starchef;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.starchef.data.DataRepository;

public class CollectionsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collections);

        RecyclerView rv = findViewById(R.id.rvCollections);
        rv.setLayoutManager(new GridLayoutManager(this, 2));
        rv.setAdapter(new CollectionsAdapter(this, DataRepository.getCollections()));
    }
}
