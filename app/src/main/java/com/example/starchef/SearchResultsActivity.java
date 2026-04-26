package com.example.starchef;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.starchef.data.DataRepository;
import com.example.starchef.model.VideoItem;

import java.util.ArrayList;
import java.util.List;

public class SearchResultsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_results);

        String q = getIntent().getStringExtra("q");
        if (q == null) q = "";
        q = q.toLowerCase();

        List<VideoItem> all = DataRepository.getTrendingVideos();
        List<VideoItem> filtered = new ArrayList<>();

        for (VideoItem v : all) {
            if (v.title.toLowerCase().contains(q) || v.chef.toLowerCase().contains(q)) {
                filtered.add(v);
            }
        }

        RecyclerView rv = findViewById(R.id.rvSearch);
        rv.setLayoutManager(new GridLayoutManager(this, 2));
        rv.setAdapter(new TrendingAdapter(this, filtered));
    }
}
