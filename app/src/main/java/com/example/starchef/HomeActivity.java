package com.example.starchef;

import android.content.Intent;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.starchef.data.DataRepository;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        RecyclerView rvChefs = findViewById(R.id.rvChefs);
        RecyclerView rvTrending = findViewById(R.id.rvTrending);

        rvChefs.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        rvChefs.setAdapter(new ChefAdapter(this, DataRepository.getTopChefs()));

        rvTrending.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        rvTrending.setAdapter(new TrendingAdapter(this, DataRepository.getTrendingVideos()));

        findViewById(R.id.tabRecipes)
                .setOnClickListener(v -> startActivity(
                        new Intent(this, RecipesActivity.class)));

        findViewById(R.id.tabChefs)
                .setOnClickListener(v -> startActivity(
                        new Intent(this, ChefsActivity.class)));

        findViewById(R.id.tabCollections)
                .setOnClickListener(v -> startActivity(
                        new Intent(this, CollectionsActivity.class)));

        EditText etSearch = findViewById(R.id.etSearch);
        etSearch.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH
                    || actionId == EditorInfo.IME_ACTION_DONE) {

                Intent i = new Intent(this, SearchResultsActivity.class);
                i.putExtra("q", v.getText().toString().trim());
                startActivity(i);
                return true;
            }
            return false;
        });
    }
}
