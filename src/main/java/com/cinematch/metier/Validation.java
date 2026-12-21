package com.cinematch.metier;

/**
 * Simple validation methods shared by the services.
 */
public class Validation {

    private Validation() {
        // Utility class: no object is needed.
    }

    public static void verifierTexteObligatoire(String valeur, String nomChamp) {
        if (valeur == null || valeur.trim().isEmpty()) {
            throw new IllegalArgumentException(nomChamp + " est obligatoire.");
        }
    }

    public static void verifierEmail(String email) {
        verifierTexteObligatoire(email, "L'email");
        if (!email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Format d'email invalide.");
        }
    }

    public static void verifierNote(double note) {
        if (note < 0 || note > 5) {
            throw new IllegalArgumentException("La note doit être comprise entre 0 et 5.");
        }
    }

    public static void verifierIdentifiant(Long id, String nomObjet) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Identifiant " + nomObjet + " invalide.");
        }
    }
}
