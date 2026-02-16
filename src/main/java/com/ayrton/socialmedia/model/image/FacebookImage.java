package com.ayrton.socialmedia.model.image;

import com.ayrton.socialmedia.model.abstracts.ImagePublication;
import java.util.ArrayList;
import java.util.List;

public class FacebookImage extends ImagePublication {

    // 🔹 Attribut spécifique à FacebookImage
    private boolean hasTagPeople;

    public FacebookImage(String id, String author, String content, String imageUrl, boolean hasTagPeople) {
        super(id, author, content, imageUrl);
        this.hasTagPeople = hasTagPeople;
    }

    public boolean isHasTagPeople() {
        return hasTagPeople;
    }

    public void setHasTagPeople(boolean hasTagPeople) {
        this.hasTagPeople = hasTagPeople;
    }

    @Override
    public boolean isValid() {
        return getValidationErrors().isEmpty();
    }

    // 🔹 Validation complète
    public List<String> getValidationErrors() {
        List<String> errors = new ArrayList<>();
        // Vérification des attributs de Publication
        if (getId() == null || getId().isEmpty())
            errors.add("L'ID est vide.");
        if (getAuthor() == null || getAuthor().isEmpty())
            errors.add("L'auteur est vide.");
        if (getContent() == null || getContent().isEmpty())
            errors.add("Le texte associé à l'image est vide.");
        if (getCreatedAt() == null)
            errors.add("La date de création est nulle.");
        // Vérification des attributs spécifiques à ImagePublication
        if (getImageUrl() == null || getImageUrl().isEmpty())
            errors.add("L'URL de l'image est vide.");
        return errors;
    }

    @Override
    public String toInfo() {
        return super.toInfo() + "\nHas Tag People: " + hasTagPeople;
    }
}
