package com.cinematch.dao;

import com.cinematch.entity.Recommandation;
import com.cinematch.repository.RecommandationRepository;
import jakarta.persistence.EntityManager;
import java.util.List;

public class RecommandationDAOImpl implements RecommandationRepository {

    private final EntityManager em;

    public RecommandationDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public List<Recommandation> findByUser(Long userId) {

        return em.createQuery(
                        "SELECT r FROM Recommandation r " +
                                "WHERE r.utilisateur.id = :userId " +
                                "ORDER BY r.dateGeneration DESC, " +
                                "r.position ASC, r.id ASC",
                        Recommandation.class
                )
                .setParameter("userId", userId)
                .getResultList();
    }

    @Override
    public void saveAll(List<Recommandation> items) {

        for (Recommandation recommandation : items) {

            if (recommandation.getId() == null) {
                em.persist(recommandation);
            } else {
                em.merge(recommandation);
            }
        }
    }

    @Override
    public void deleteByUser(Long userId) {
        em.createQuery(
                        "DELETE FROM Recommandation r " +
                                "WHERE r.utilisateur.id = :userId"
                )
                .setParameter("userId", userId)
                .executeUpdate();
    }
}