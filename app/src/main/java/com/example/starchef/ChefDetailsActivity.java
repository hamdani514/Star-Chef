package com.example.starchef;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class ChefDetailsActivity extends AppCompatActivity {

    public static final String EXTRA_CHEF_NAME = "chef_name";
    public static final String EXTRA_CHEF_PHOTO_RES = "chef_photo_res";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chef_details);

        ImageView imgChef = findViewById(R.id.imgChef);
        TextView txtChefName = findViewById(R.id.txtChefName);
        TextView txtChefBio = findViewById(R.id.txtChefBio);

        String name = getIntent().getStringExtra(EXTRA_CHEF_NAME);
        int photoRes = getIntent().getIntExtra(EXTRA_CHEF_PHOTO_RES, 0);

        txtChefName.setText(name != null ? name : "Chef");

        if (name != null && name.toLowerCase().contains("jamie")) {
            txtChefBio.setText("Jamie Oliver is known for simple, fresh home cooking.");
        } else if (name != null && name.toLowerCase().contains("gordon")) {
            txtChefBio.setText("Gordon Ramsay is famous for bold flavors and restaurant-style cooking.");
        } else if (name != null && name.toLowerCase().contains("nigella")) {
            txtChefBio.setText("Nigella Lawson is known for comforting, elegant home recipes.");
        } else {
            txtChefBio.setText("Top chef of StarChef. Explore recipes and cooking style.");
        }

        Glide.with(this)
                .load(photoRes)
                .circleCrop()
                .into(imgChef);
    }
}
