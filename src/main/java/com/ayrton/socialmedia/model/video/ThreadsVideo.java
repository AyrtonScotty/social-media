package com.ayrton.socialmedia.model.video;

import com.ayrton.socialmedia.model.abstracts.VideoPublication;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ThreadsVideo extends VideoPublication {

    // 🔹 Attribut spécifique
    private boolean hasThreadLink;

    public ThreadsVideo(String id, String author, String content, LocalDateTime createdAt, int duration, boolean hasThreadLink) {
        super(id, author, content, createdAt, duration);
        this.hasThreadLink = hasThreadLink;
    }

    public boolean isHasThreadLink() { return hasThreadLink; }
    public void setHasThreadLink(boolean hasThreadLink) { this.hasThreadLink = hasThreadLink; }

    // 🔹 Validation complète
    @Override
    public boolean isValid() {
        return getValidationErrors().isEmpty();
    }

    @Override
    public List<String> getValidationErrors() {
        List<String> errors = new ArrayList<>();

        // ✅ Validation des attributs communs via Publication
        errors.addAll(super.getValidationErrors());

        // ✅ Validation spécifique VideoPublication
        if (getDuration() <= 0 || getDuration() > 300) {
            errors.add("La durée doit être entre 1 et 300 secondes pour Threads.");
        }

        // 🔹 Validation spécifique ThreadsVideo
        if (!hasThreadLink) {
            errors.add("ThreadsVideo doit contenir un lien vers le thread.");
        }

        return errors;
    }

    @Override
    public String toInfo() {
        return super.toInfo() + "\nHas Thread Link: " + hasThreadLink;
    }
}
