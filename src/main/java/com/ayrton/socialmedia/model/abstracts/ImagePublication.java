package com.ayrton.socialmedia.model.abstracts;

import java.time.LocalDateTime;

public abstract class ImagePublication extends Publication {

    private String imageUrl;

    public ImagePublication(String id, String author, String content, String imageUrl) {
        super(id, author, content, LocalDateTime.now());
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    @Override
    public boolean isValid() {
        return getImageUrl() != null && !getImageUrl().isEmpty();
    }

    @Override
    public String toInfo() {
        return super.toInfo() + "\nImageUrl: " + imageUrl;
    }
}
