package com.cinematch.dao;

import com.cinematch.entity.Genre;
import com.cinematch.repository.GenreRepository;
import jakarta.persistence.EntityManager;
import java.util.List;

public class GenreDAOImpl implements GenreRepository {

    private final EntityManager em;

    public GenreDAOImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public Genre findById(Long id) {
        return em.find(Genre.class, id);
    }

    @Override
    public List<Genre> findAll() {

        return em.createQuery(
                "SELECT g FROM Genre g",
                Genre.class
        ).getResultList();
    }

    @Override
    public void save(Genre genre) {

        if (genre.getId() == null) {
            em.persist(genre);
        } else {
            em.merge(genre);
        }
    }

    @Override
    public void delete(Long id) {

        Genre genre = em.find(Genre.class, id);

        if (genre != null) {
            em.remove(genre);
        }
    }
}