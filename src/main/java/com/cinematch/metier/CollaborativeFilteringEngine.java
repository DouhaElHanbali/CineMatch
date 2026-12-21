package com.cinematch.metier;

import com.cinematch.entity.Evaluation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Basic user-based collaborative filtering.
 * Similarity is computed with cosine similarity over films rated by both users.
 */
public class CollaborativeFilteringEngine {

    public double calculerSimilarite(List<Evaluation> notesA, List<Evaluation> notesB) {
        Map<Long, Double> a = convertirEnCarte(notesA);
        Map<Long, Double> b = convertirEnCarte(notesB);

        double produit = 0;
        double normeA = 0;
        double normeB = 0;

        for (Long filmId : a.keySet()) {
            if (b.containsKey(filmId)) {
                produit += a.get(filmId) * b.get(filmId);
            }
            normeA += a.get(filmId) * a.get(filmId);
        }
        for (Double note : b.values()) {
            normeB += note * note;
        }

        if (normeA == 0 || normeB == 0 || produit == 0) {
            return 0;
        }
        return produit / (Math.sqrt(normeA) * Math.sqrt(normeB));
    }

    /**
     * Predicts a score for a target user and a film using similar users.
     * Each evaluation must expose utilisateur.id, film.id and note.
     */
    public double predireNote(Long utilisateurId, Long filmId,
                              List<Evaluation> toutesLesEvaluations) {
        List<Evaluation> notesUtilisateur = new ArrayList<Evaluation>();
        for (Evaluation evaluation : toutesLesEvaluations) {
            if (evaluation.getUtilisateur().getId().equals(utilisateurId)) {
                notesUtilisateur.add(evaluation);
            }
        }

        double sommePonderee = 0;
        double sommeSimilarites = 0;

        Map<Long, List<Evaluation>> parUtilisateur = new HashMap<Long, List<Evaluation>>();
        for (Evaluation evaluation : toutesLesEvaluations) {
            Long autreId = evaluation.getUtilisateur().getId();
            if (!autreId.equals(utilisateurId)) {
                if (!parUtilisateur.containsKey(autreId)) {
                    parUtilisateur.put(autreId, new ArrayList<Evaluation>());
                }
                parUtilisateur.get(autreId).add(evaluation);
            }
        }

        for (Long autreId : parUtilisateur.keySet()) {
            List<Evaluation> notesAutre = parUtilisateur.get(autreId);
            double noteFilm = -1;
            for (Evaluation evaluation : notesAutre) {
                if (evaluation.getFilm().getId().equals(filmId)) {
                    noteFilm = evaluation.getNote();
                    break;
                }
            }
            if (noteFilm >= 0) {
                double similarite = calculerSimilarite(notesUtilisateur, notesAutre);
                if (similarite > 0) {
                    sommePonderee += similarite * noteFilm;
                    sommeSimilarites += similarite;
                }
            }
        }

        if (sommeSimilarites == 0) {
            return 0;
        }
        double prediction = sommePonderee / sommeSimilarites;
        if (prediction < 0) return 0;
        if (prediction > 5) return 5;
        return prediction;
    }

    public List<Long> classerFilms(List<Long> filmIds, Long utilisateurId,
                                   List<Evaluation> evaluations) {
        List<Long> resultat = new ArrayList<Long>(filmIds);
        // Simple descending selection sort using predicted scores.
        for (int i = 0; i < resultat.size(); i++) {
            int meilleur = i;
            for (int j = i + 1; j < resultat.size(); j++) {
                double scoreJ = predireNote(utilisateurId, resultat.get(j), evaluations);
                double scoreMeilleur = predireNote(utilisateurId, resultat.get(meilleur), evaluations);
                if (scoreJ > scoreMeilleur) {
                    meilleur = j;
                }
            }
            Long temp = resultat.get(i);
            resultat.set(i, resultat.get(meilleur));
            resultat.set(meilleur, temp);
        }
        return resultat;
    }

    private Map<Long, Double> convertirEnCarte(List<Evaluation> evaluations) {
        Map<Long, Double> notes = new HashMap<Long, Double>();
        for (Evaluation evaluation : evaluations) {
            notes.put(evaluation.getFilm().getId(), evaluation.getNote());
        }
        return notes;
    }
}
