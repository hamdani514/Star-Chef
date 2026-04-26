package com.example.starchef.model;

public class ChefItem {
    public final String name;
    public final int photoResId; // ✅ drawable resource id

    public ChefItem(String name, int photoResId) {
        this.name = name;
        this.photoResId = photoResId;
    }
}
