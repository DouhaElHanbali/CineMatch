package com.cinematch.metier;

import com.cinematch.entity.Role;
import com.cinematch.entity.Utilisateur;
import com.cinematch.exception.ErreurMetier;
import com.cinematch.repository.UtilisateurRepository;

import java.time.LocalDate;

/**
 * Registration and credential verification.
 * HTTP session creation/logout stays in the Servlet/controller layer.
 */
public class AuthService {
    private final UtilisateurRepository utilisateurRepository;

    public AuthService(UtilisateurRepository utilisateurRepository) {
        this.utilisateurRepository = utilisateurRepository;
    }

    public Utilisateur inscrire(String nom, String email, String motDePasse) {
        Validation.verifierTexteObligatoire(nom, "Le nom");
        Validation.verifierEmail(email);
        Validation.verifierTexteObligatoire(motDePasse, "Le mot de passe");

        if (utilisateurRepository.findByEmail(email) != null) {
            throw new ErreurMetier("Cette adresse email est déjà utilisée.");
        }

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(nom.trim());
        utilisateur.setEmail(email.trim().toLowerCase());
        utilisateur.setMotDePasseHash(PasswordUtil.hash(motDePasse));
        utilisateur.setDateInscription(LocalDate.now());
        utilisateur.setRole(Role.USER);
        utilisateur.setActif(true);
        utilisateurRepository.save(utilisateur);
        return utilisateur;
    }

    public Utilisateur authentifier(String email, String motDePasse) {
        Validation.verifierEmail(email);
        Validation.verifierTexteObligatoire(motDePasse, "Le mot de passe");

        Utilisateur utilisateur = utilisateurRepository.findByEmail(email.trim().toLowerCase());
        if (utilisateur == null || !utilisateur.isActif()
                || !PasswordUtil.verify(motDePasse, utilisateur.getMotDePasseHash())) {
            throw new ErreurMetier("Email ou mot de passe incorrect.");
        }
        return utilisateur;
    }
}
