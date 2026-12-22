package com.cinematch.repository;

import com.cinematch.entity.Evaluation;
import java.util.List;

public interface EvaluationRepository {
    Evaluation findById(Long id);

    Evaluation findByUtilisateurAndFilm(Long utilisateurId, Long filmId);
    Evaluation findByUserAndFilm(Long userId, Long filmId);

    // List<Evaluation> findByUtilisateur(Long utilisateurId);
    List<Evaluation> findByUser(Long userId);

    List<Evaluation> findByFilm(Long filmId);

    List<Evaluation> findAll();

    void save(Evaluation evaluation);
    // void update(Evaluation evaluation);

    void delete(Long id);
}