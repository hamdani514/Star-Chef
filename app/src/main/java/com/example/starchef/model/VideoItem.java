package com.example.starchef.model;

public class VideoItem {
    public final String title;
    public final String chef;
    public final String youtubeUrl;
    public final int thumbnailResId;

    public VideoItem(String title, String chef, String youtubeUrl, int thumbnailResId) {
        this.title = title;
        this.chef = chef;
        this.youtubeUrl = youtubeUrl;
        this.thumbnailResId = thumbnailResId;
    }
}
