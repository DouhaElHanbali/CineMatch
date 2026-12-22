package com.cinematch.metier;

import com.cinematch.entity.Evaluation;
import com.cinematch.entity.Film;
import com.cinematch.entity.Role;
import com.cinematch.entity.Utilisateur;
import com.cinematch.exception.ErreurMetier;
import com.cinematch.repository.EvaluationRepository;
import com.cinematch.repository.FilmRepository;

import java.time.LocalDateTime;
import java.util.List;

public class EvaluationService {
    private final EvaluationRepository evaluationRepository;
    private final FilmRepository filmRepository;

    public EvaluationService(EvaluationRepository evaluationRepository,
                             FilmRepository filmRepository) {
        this.evaluationRepository = evaluationRepository;
        this.filmRepository = filmRepository;
    }

    public Evaluation ajouterEvaluation(Utilisateur user, Long filmId,
                                        double note, String commentaire) {
        verifierUser(user);
        Validation.verifierNote(note);
        Film film = filmRepository.findById(filmId);
        if (film == null) {
            throw new ErreurMetier("Film introuvable.");
        }
//        if (evaluationRepository.findByUtilisateurAndFilm(user.getId(), filmId) != null) {
//            throw new ErreurMetier("Vous avez déjà évalué ce film.");
//        }
        if (evaluationRepository.findByUserAndFilm(user.getId(), filmId) != null) {
            throw new ErreurMetier("Vous avez déjà évalué ce film.");
        }

        Evaluation evaluation = new Evaluation();
        evaluation.setUtilisateur(user);
        evaluation.setFilm(film);
        evaluation.setNote(note);
        evaluation.setCommentaire(commentaire);
        evaluation.setDateEvaluation(LocalDateTime.now());
        evaluationRepository.save(evaluation);
        return evaluation;
    }

    public void modifierEvaluation(Utilisateur user, Long evaluationId,
                                   double nouvelleNote, String commentaire) {
        verifierUser(user);
        Validation.verifierNote(nouvelleNote);
        Evaluation evaluation = trouverEvaluation(evaluationId);
        verifierProprietaire(user, evaluation);
        evaluation.setNote(nouvelleNote);
        evaluation.setCommentaire(commentaire);
        evaluation.setDateEvaluation(LocalDateTime.now());
        // evaluationRepository.update(evaluation);
        evaluationRepository.save(evaluation);
    }

    public void supprimerEvaluation(Utilisateur user, Long evaluationId) {
        verifierUser(user);
        Evaluation evaluation = trouverEvaluation(evaluationId);
        verifierProprietaire(user, evaluation);
        evaluationRepository.delete(evaluationId);
    }

    public List<Evaluation> consulterMesEvaluations(Utilisateur user) {
        verifierUser(user);
        // return evaluationRepository.findByUtilisateur(user.getId());
        return evaluationRepository.findByUser(user.getId());
    }

    private Evaluation trouverEvaluation(Long id) {
        Validation.verifierIdentifiant(id, "de l'évaluation");
        Evaluation evaluation = evaluationRepository.findById(id);
        if (evaluation == null) {
            throw new ErreurMetier("Évaluation introuvable.");
        }
        return evaluation;
    }

    private void verifierUser(Utilisateur user) {
        if (user == null || user.getRole() != Role.USER || !user.isActif()) {
            throw new ErreurMetier("Cette action est réservée à un utilisateur actif.");
        }
    }

    private void verifierProprietaire(Utilisateur user, Evaluation evaluation) {
        if (evaluation.getUtilisateur() == null
                || !evaluation.getUtilisateur().getId().equals(user.getId())) {
            throw new ErreurMetier("Vous ne pouvez modifier que votre propre évaluation.");
        }
    }
}
