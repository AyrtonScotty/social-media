package com.ayrton.socialmedia.model.abstracts;

import java.time.LocalDateTime;

public abstract class TextPublication extends Publication {

    // 🔹 Attribut spécifique aux textes
    private int maxLength;

    public TextPublication(String id, String author, String content, int maxLength) {
        super(id, author, content, LocalDateTime.now());
        this.maxLength = maxLength;
    }

    public int getMaxLength() {
        return maxLength;
    }

    public void setMaxLength(int maxLength) {
        this.maxLength = maxLength;
    }

    @Override
    public boolean isValid() {
        return getContent() != null
            && !getContent().isEmpty()
            && getContent().length() <= maxLength;
    }
}
