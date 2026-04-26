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

import com.example.starchef.model.ChefItem;

import java.util.List;

public class ChefAdapter extends RecyclerView.Adapter<ChefAdapter.VH> {

    private final Context context;
    private final List<ChefItem> list;

    public ChefAdapter(Context context, List<ChefItem> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_chef, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        ChefItem item = list.get(position);

        h.tvChefName.setText(item.name);
        h.imgChef.setImageResource(item.photoResId); // ✅ no photoUrl now

        h.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, ChefDetailsActivity.class);
            i.putExtra(ChefDetailsActivity.EXTRA_CHEF_NAME, item.name);
             // ✅ fixed
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    static class VH extends RecyclerView.ViewHolder { // ✅ static fixes warning too
        ImageView imgChef;
        TextView tvChefName;

        VH(@NonNull View itemView) {
            super(itemView);
            imgChef = itemView.findViewById(R.id.imgChef);
            tvChefName = itemView.findViewById(R.id.tvChefName);
        }
    }
}
