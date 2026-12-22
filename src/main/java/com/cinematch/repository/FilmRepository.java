package com.cinematch.repository;

import com.cinematch.entity.Film;
import java.util.List;

public interface FilmRepository {
    Film findById(Long id);
    List<Film> findAll();
    List<Film> search(String motCle);
    void save(Film film);
    // void update(Film film);
    void delete(Long id);
}