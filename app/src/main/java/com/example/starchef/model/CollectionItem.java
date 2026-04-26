package com.example.starchef.model;

import java.util.List;

public class CollectionItem {
    public final String id;
    public final String title;
    public final String subtitle;
    public final int imageResId;
    public final String youtubeUrl;
    public final List<String> steps;

    public CollectionItem(String id, String title, String subtitle, int imageResId, String youtubeUrl, List<String> steps) {
        this.id = id;
        this.title = title;
        this.subtitle = subtitle;
        this.imageResId = imageResId;
        this.youtubeUrl = youtubeUrl;
        this.steps = steps;
    }
}
