package com.cinematch.dao;

import com.cinematch.entity.Film;
import com.cinematch.repository.FilmRepository;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Locale;

public class FilmDAOImpl implements FilmRepository {

    private final EntityManager em;

    public FilmDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Film findById(Long id) {

        return em.find(Film.class, id);
    }

    @Override
    public List<Film> findAll() {

        return em.createQuery(
                "SELECT f FROM Film f",
                Film.class
        ).getResultList();
    }

    @Override
    public List<Film> search(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return findAll();
        }

        return em.createQuery(
                        "SELECT f FROM Film f " +
                                "WHERE LOWER(f.titre) LIKE :keyword",
                        Film.class
                )
                .setParameter(
                        "keyword",
                        "%" + keyword.trim().toLowerCase(Locale.ROOT) + "%"
                )
                .getResultList();
    }

    @Override
    public void save(Film film) {

        if (film.getId() == null) {
            em.persist(film);
        } else {
            em.merge(film);
        }
    }

    @Override
    public void delete(Long id) {

        Film film = em.find(Film.class, id);

        if (film != null) {
            em.remove(film);
        }
    }
}