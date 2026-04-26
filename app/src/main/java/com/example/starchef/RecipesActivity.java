package com.example.starchef;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.starchef.data.DataRepository;

public class RecipesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipes);

        RecyclerView rv = findViewById(R.id.rvRecipes);
        rv.setLayoutManager(new GridLayoutManager(this, 2));
        rv.setAdapter(new TrendingAdapter(this, DataRepository.getTrendingVideos()));
    }
}
