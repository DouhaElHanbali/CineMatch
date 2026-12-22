package com.cinematch.dao;

import com.cinematch.entity.Evaluation;
import com.cinematch.repository.EvaluationRepository;
import jakarta.persistence.EntityManager;
import java.util.List;

public class EvaluationDAOImpl implements EvaluationRepository {

    private final EntityManager em;

    public EvaluationDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Evaluation findById(Long id) {

        return em.find(Evaluation.class, id);
    }

    @Override
    public List<Evaluation> findByUser(Long userId) {

        return em.createQuery(
                        "SELECT e FROM Evaluation e " +
                                "WHERE e.utilisateur.id = :userId",
                        Evaluation.class
                )
                .setParameter("userId", userId)
                .getResultList();
    }

    @Override
    public List<Evaluation> findByFilm(Long filmId) {

        return em.createQuery(
                        "SELECT e FROM Evaluation e " +
                                "WHERE e.film.id = :filmId",
                        Evaluation.class
                )
                .setParameter("filmId", filmId)
                .getResultList();
    }

    @Override
    public List<Evaluation> findAll() {
        return em.createQuery(
                "SELECT e FROM Evaluation e",
                Evaluation.class
        ).getResultList();
    }

    @Override
    public Evaluation findByUserAndFilm(Long userId, Long filmId) {
        List<Evaluation> evaluations = em.createQuery(
                        "SELECT e FROM Evaluation e " +
                                "WHERE e.utilisateur.id = :userId " +
                                "AND e.film.id = :filmId",
                        Evaluation.class
                )
                .setParameter("userId", userId)
                .setParameter("filmId", filmId)
                .getResultList();

        return evaluations.isEmpty() ? null : evaluations.get(0);
    }

    @Override
    public Evaluation findByUtilisateurAndFilm(Long userId, Long filmId) {
        List<Evaluation> result = em.createQuery(
                        "SELECT e FROM Evaluation e " +
                                "WHERE e.utilisateur.id = :userId " +
                                "AND e.film.id = :filmId",
                        Evaluation.class
                )
                .setParameter("userId", userId)
                .setParameter("filmId", filmId)
                .getResultList();

        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public void save(Evaluation evaluation) {

        if (evaluation.getId() == null) {
            em.persist(evaluation);
        } else {
            em.merge(evaluation);
        }
    }

    @Override
    public void delete(Long id) {

        Evaluation evaluation =
                em.find(Evaluation.class, id);

        if (evaluation != null) {
            em.remove(evaluation);
        }
    }
}