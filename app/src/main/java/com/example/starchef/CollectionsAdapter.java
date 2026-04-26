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

import com.example.starchef.model.CollectionItem;

import java.util.List;

public class CollectionsAdapter extends RecyclerView.Adapter<CollectionsAdapter.VH> {

    private final Context context;
    private final List<CollectionItem> list;

    public CollectionsAdapter(Context context, List<CollectionItem> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_collection, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        CollectionItem item = list.get(position);

        h.img.setImageResource(item.imageResId);
        h.tvTitle.setText(item.title);
        h.tvSubtitle.setText(item.subtitle);

        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, CollectionDetailsActivity.class);
            i.putExtra(CollectionDetailsActivity.EXTRA_COLLECTION_ID, item.id);
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    public static class VH extends RecyclerView.ViewHolder {
        ImageView img;
        TextView tvTitle, tvSubtitle;

        public VH(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgCollection);
            tvTitle = itemView.findViewById(R.id.tvCollectionTitle);
            tvSubtitle = itemView.findViewById(R.id.tvCollectionSubtitle);
        }
    }
}
