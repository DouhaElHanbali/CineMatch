package com.cinematch.repository;

import com.cinematch.entity.Genre;
import java.util.List;

public interface GenreRepository {
    Genre findById(Long id);
    List<Genre> findAll();
    void save(Genre genre);
    // void update(Genre genre);
    void delete(Long id);
}
