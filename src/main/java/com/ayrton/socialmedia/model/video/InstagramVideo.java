package com.ayrton.socialmedia.model.video;

import com.ayrton.socialmedia.model.abstracts.VideoPublication;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class InstagramVideo extends VideoPublication {

    // 🔹 Attribut spécifique
    private boolean isReel;

    public InstagramVideo(String id, String author, String content, LocalDateTime createdAt, int duration, boolean isReel) {
        super(id, author, content, createdAt, duration);
        this.isReel = isReel;
    }

    public boolean isReel() { return isReel; }
    public void setReel(boolean reel) { isReel = reel; }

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
        if (getDuration() <= 0 || getDuration() > 120) {
            errors.add("La durée doit être entre 1 et 120 secondes pour Instagram Reel.");
        }

        // 🔹 Validation spécifique InstagramVideo
        if (!isReel) {
            errors.add("InstagramVideo doit être un Reel.");
        }

        return errors;
    }

    @Override
    public String toInfo() {
        return super.toInfo() + "\nIs Reel: " + isReel;
    }
}
