package com.ayrton.socialmedia.model.abstracts;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Publication {

    private String id;
    private String author;
    private String content;
    private LocalDateTime createdAt;

    public Publication(String id, String author, String content, LocalDateTime createdAt) {
        this.id = id;
        this.author = author;
        this.content = content;
        this.createdAt = createdAt;
    }

    // Getters
    public String getId() { return id; }
    public String getAuthor() { return author; }
    public String getContent() { return content; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Chaque classe concrète doit redéfinir cette méthode pour les validations spécifiques
    public abstract boolean isValid();

    // Validation de tous les attributs obligatoires communs
    public List<String> getValidationErrors() {
        List<String> errors = new ArrayList<>();

        if (id == null || id.isEmpty()) {
            errors.add("L'ID est vide.");
        }
        if (author == null || author.isEmpty()) {
            errors.add("L'auteur est vide.");
        }
        if (content == null || content.isEmpty()) {
            errors.add("Le texte est vide.");
        }
        if (createdAt == null) {
            errors.add("La date de création est manquante.");
        }

        return errors;
    }

    // Représentation textuelle commune
    public String toInfo() {
        return "ID: " + id +
               "\nAuthor: " + author +
               "\nContent: " + content +
               "\nCreatedAt: " + createdAt;
    }
}
