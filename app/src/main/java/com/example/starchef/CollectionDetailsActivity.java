package com.example.starchef;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.starchef.data.DataRepository;
import com.example.starchef.model.CollectionItem;

public class CollectionDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_COLLECTION_ID = "collection_id";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collection_details);

        String id = getIntent().getStringExtra(EXTRA_COLLECTION_ID);
        CollectionItem item = DataRepository.getCollectionById(id);

        if (item == null) {
            finish();
            return;
        }

        ImageView img = findViewById(R.id.imgDetail);
        TextView tvTitle = findViewById(R.id.tvDetailTitle);
        TextView tvSubtitle = findViewById(R.id.tvDetailSubtitle);
        TextView tvSteps = findViewById(R.id.tvSteps);
        TextView btnVideo = findViewById(R.id.btnOpenVideo);

        img.setImageResource(item.imageResId);
        tvTitle.setText(item.title);
        tvSubtitle.setText(item.subtitle);

        // Steps show
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < item.steps.size(); i++) {
            sb.append(i + 1).append(") ").append(item.steps.get(i)).append("\n\n");
        }
        tvSteps.setText(sb.toString().trim());

        // Open in WebView inside the app
        btnVideo.setOnClickListener(v -> {
            Intent intent = new Intent(CollectionDetailsActivity.this, VideoStepsActivity.class);
            intent.putExtra(VideoStepsActivity.EXTRA_VIDEO_URL, item.youtubeUrl);
            startActivity(intent);
        });
    }
}
