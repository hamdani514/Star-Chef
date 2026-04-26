package com.example.starchef;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.starchef.model.VideoItem;

import java.util.ArrayList;
import java.util.List;

public class TrendingAdapter extends RecyclerView.Adapter<TrendingAdapter.VH> {

    private final Context context;
    private final List<VideoItem> list = new ArrayList<>();

    public TrendingAdapter(Context context, List<VideoItem> data) {
        this.context = context;
        if (data != null) list.addAll(data);
    }

    public void updateList(List<VideoItem> newData) {
        list.clear();
        if (newData != null) list.addAll(newData);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context)
                .inflate(R.layout.item_trending, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        VideoItem item = list.get(position);

        h.tvTitle.setText(item.title);
        h.tvChef.setText(item.chef);

        Glide.with(context)
                .load(item.thumbnailResId)
                .into(h.imgThumb);

        // ✅ Updated: Open in VideoStepsActivity (WebView) instead of external YouTube app
        h.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, VideoStepsActivity.class);
            intent.putExtra(VideoStepsActivity.EXTRA_VIDEO_URL, item.youtubeUrl);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class VH extends RecyclerView.ViewHolder {
        ImageView imgThumb;
        TextView tvTitle, tvChef;

        public VH(@NonNull View itemView) {
            super(itemView);
            imgThumb = itemView.findViewById(R.id.imgThumb);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvChef = itemView.findViewById(R.id.tvChef);
        }
    }
}
