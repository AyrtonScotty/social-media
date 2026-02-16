package com.ayrton.socialmedia.model.video;

import com.ayrton.socialmedia.model.abstracts.VideoPublication;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TikTokVideo extends VideoPublication {

    // 🔹 Attribut spécifique
    private boolean hasEffects;

    public TikTokVideo(String id, String author, String content, LocalDateTime createdAt, int duration, boolean hasEffects) {
        super(id, author, content, createdAt, duration);
        this.hasEffects = hasEffects;
    }

    public boolean isHasEffects() { return hasEffects; }
    public void setHasEffects(boolean hasEffects) { this.hasEffects = hasEffects; }

    // 🔹 Validation complète
    @Override
    public boolean isValid() {
        return getValidationErrors().isEmpty();
    }

    @Override
    public List<String> getValidationErrors() {
        List<String> errors = new ArrayList<>();

        // ✅ Vérification des attributs communs
        errors.addAll(super.getValidationErrors());

        // ✅ Validation spécifique VideoPublication
        if (getDuration() <= 0 || getDuration() > 180) {
            errors.add("La durée doit être entre 1 et 180 secondes pour TikTok.");
        }

        // 🔹 Validation spécifique TikTokVideo
        if (!hasEffects) {
            errors.add("TikTokVideo doit avoir des effets activés.");
        }

        return errors;
    }

    @Override
    public String toInfo() {
        return super.toInfo() + "\nHas Effects: " + hasEffects;
    }
}
