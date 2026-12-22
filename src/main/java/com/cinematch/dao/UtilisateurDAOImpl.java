package com.cinematch.dao;

import com.cinematch.entity.Utilisateur;
import com.cinematch.repository.UtilisateurRepository;
import jakarta.persistence.EntityManager;
import java.util.List;

public class UtilisateurDAOImpl
        implements UtilisateurRepository {

    private final EntityManager em;

    public UtilisateurDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Utilisateur findById(Long id) {
        return em.find(Utilisateur.class, id);
    }

    @Override
    public Utilisateur findByEmail(String email) {

        List<Utilisateur> utilisateurs = em.createQuery(
                        "SELECT u FROM Utilisateur u " +
                                "WHERE u.email = :email",
                        Utilisateur.class
                )
                .setParameter("email", email)
                .getResultList();

        return utilisateurs.isEmpty()
                ? null
                : utilisateurs.get(0);
    }

    @Override
    public List<Utilisateur> findAll() {

        return em.createQuery(
                "SELECT u FROM Utilisateur u",
                Utilisateur.class
        ).getResultList();
    }

    @Override
    public void save(Utilisateur user) {

        if (user.getId() == null) {
            em.persist(user);
        } else {
            em.merge(user);
        }
    }

    @Override
    public void delete(Long id) {

        Utilisateur user = em.find(Utilisateur.class, id);

        if (user != null) {
            em.remove(user);
        }
    }
}