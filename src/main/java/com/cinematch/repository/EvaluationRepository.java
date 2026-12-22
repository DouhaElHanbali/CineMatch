package com.cinematch.repository;

import com.cinematch.entity.Evaluation;
import java.util.List;

public interface EvaluationRepository {

    Evaluation findById(Long id);

    List<Evaluation> findByUser(Long userId);

    List<Evaluation> findByFilm(Long filmId);

    void save(Evaluation evaluation);

    void delete(Long id);
}