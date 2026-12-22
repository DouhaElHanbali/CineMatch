package com.cinematch.metier;

import com.cinematch.entity.Evaluation;
import com.cinematch.entity.Role;
import com.cinematch.entity.Utilisateur;
import com.cinematch.exception.ErreurMetier;
import com.cinematch.repository.EvaluationRepository;
import com.cinematch.repository.FilmRepository;
import com.cinematch.repository.GenreRepository;
import com.cinematch.repository.UtilisateurRepository;

import java.util.List;

public class AdminService {
    private final UtilisateurRepository utilisateurRepository;
    private final FilmRepository filmRepository;
    private final GenreRepository genreRepository;
    private final EvaluationRepository evaluationRepository;

    public AdminService(UtilisateurRepository utilisateurRepository,
                        FilmRepository filmRepository,
                        GenreRepository genreRepository,
                        EvaluationRepository evaluationRepository) {
        this.utilisateurRepository = utilisateurRepository;
        this.filmRepository = filmRepository;
        this.genreRepository = genreRepository;
        this.evaluationRepository = evaluationRepository;
    }

    public List<Utilisateur> gererUtilisateurs(Utilisateur admin) {
        verifierAdmin(admin);
        return utilisateurRepository.findAll();
    }

    public void activerOuDesactiverUtilisateur(Utilisateur admin, Long userId,
                                               boolean actif) {
        verifierAdmin(admin);
        Utilisateur user = utilisateurRepository.findById(userId);
        if (user == null) {
            throw new ErreurMetier("Utilisateur introuvable.");
        }
        if (user.getRole() == Role.ADMIN) {
            throw new ErreurMetier("Cette opération ne peut pas modifier un compte Admin.");
        }
        user.setActif(actif);
        // utilisateurRepository.update(user);
        utilisateurRepository.save(user);
    }

    public List<Evaluation> consulterToutesEvaluations(Utilisateur admin) {
        verifierAdmin(admin);
        return evaluationRepository.findAll();
    }

    public void supprimerEvaluation(Utilisateur admin, Long evaluationId) {
        verifierAdmin(admin);
        if (evaluationRepository.findById(evaluationId) == null) {
            throw new ErreurMetier("Évaluation introuvable.");
        }
        evaluationRepository.delete(evaluationId);
    }

    public int nombreUtilisateurs(Utilisateur admin) {
        verifierAdmin(admin);
        return utilisateurRepository.findAll().size();
    }

    public int nombreFilms(Utilisateur admin) {
        verifierAdmin(admin);
        return filmRepository.findAll().size();
    }

    public int nombreGenres(Utilisateur admin) {
        verifierAdmin(admin);
        return genreRepository.findAll().size();
    }

    public int nombreEvaluations(Utilisateur admin) {
        verifierAdmin(admin);
        return evaluationRepository.findAll().size();
    }

    private void verifierAdmin(Utilisateur admin) {
        if (admin == null || admin.getRole() != Role.ADMIN || !admin.isActif()) {
            throw new ErreurMetier("Action réservée à un administrateur actif.");
        }
    }
}
