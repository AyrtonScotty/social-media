package com.ayrton.socialmedia.app;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.ayrton.socialmedia.model.abstracts.Publication;
import com.ayrton.socialmedia.model.text.*;
import com.ayrton.socialmedia.model.image.*;
import com.ayrton.socialmedia.model.video.*;
import com.ayrton.socialmedia.model.longvideo.*;

public class App {

    public static void main(String[] args) {

        List<Publication> publications = new ArrayList<>();

        // ─── TEXTES ───────────────────────────────
        publications.add(new FacebookText("T1", "Alice", "Facebook text post #hello", true));   // VALIDE
        publications.add(new FacebookText("T2", "Alice", "", true));                            // INVALIDE

        publications.add(new ThreadsText("T3", "Bob", "Threads text post", false));             // VALIDE
        publications.add(new ThreadsText("T4", "", "Threads text post", false));               // INVALIDE

        // ─── IMAGES ──────────────────────────────
        publications.add(new FacebookImage("I1", "Alice", "Facebook image post", "http://fb.jpg", true));  // VALIDE
        publications.add(new FacebookImage("I2", "Alice", "Facebook image post", "", false));              // INVALIDE

        publications.add(new InstagramImage("I3", "Bob", "Instagram image post", "http://insta.png", true)); // VALIDE
        publications.add(new InstagramImage("I4", "", "Instagram image post", "", true));                   // INVALIDE

        publications.add(new TikTokImage("I5", "Chris", "TikTok image post", "http://tt.jpg", true));       // VALIDE
        publications.add(new TikTokImage("I6", "Chris", "", "http://tt.jpg", true));                        // INVALIDE

        publications.add(new ThreadsImage("I7", "Dana", "Threads image post", "http://th.png", true));      // VALIDE
        publications.add(new ThreadsImage("I8", "", "Threads image post", "", false));                     // INVALIDE

        // ─── VIDÉOS ──────────────────────────────
        publications.add(new FacebookVideo("V1", "Alice", "Facebook video post", LocalDateTime.now(), 120, true));   // VALIDE
        publications.add(new FacebookVideo("V2", "Alice", "Facebook video post", LocalDateTime.now(), 1200, false));// INVALIDE

        publications.add(new InstagramVideo("V3", "Bob", "Instagram video post", LocalDateTime.now(), 60, true));   // VALIDE
        publications.add(new InstagramVideo("V4", "", "Instagram video post", LocalDateTime.now(), 0, true));      // INVALIDE

        publications.add(new TikTokVideo("V5", "Dana", "TikTok video post", LocalDateTime.now(), 30, true));        // VALIDE
        publications.add(new TikTokVideo("V6", "Dana", "", LocalDateTime.now(), 0, true));                         // INVALIDE

        publications.add(new ThreadsVideo("V7", "Eve", "Threads video post", LocalDateTime.now(), 45, true));       // VALIDE
        publications.add(new ThreadsVideo("V8", "Eve", "Threads video post", LocalDateTime.now(), 0, true));        // INVALIDE

        // ─── LONG VIDEOS ─────────────────────────
        publications.add(new YouTubeLongVideo("LV1", "ProYT", "YouTube long video post", LocalDateTime.now(), 1800, 600, true)); // VALIDE
        publications.add(new YouTubeLongVideo("LV2", "ProYT", "YouTube long video post", LocalDateTime.now(), 300, 600, true));  // INVALIDE

        // =====================================================
        // ===== AFFICHAGE ALTERNE + RAISONS ====================
        // =====================================================

        System.out.println("===== VALIDATION DES PUBLICATIONS =====\n");

        for (Publication pub : publications) {

            System.out.println(pub.toInfo());
            System.out.println("--------------------------------");

            if (pub.isValid()) {
                System.out.println("✅ Statut : VALIDE");
                System.out.println("Raison : Toutes les règles de validation sont respectées.");
            } else {
                System.out.println("❌ Statut : INVALIDE");
                System.out.println("Raisons :");
                for (String err : pub.getValidationErrors()) {
                    System.out.println(" - " + err);
                }
            }

            System.out.println("--------------------------------\n");
        }
    }
}
