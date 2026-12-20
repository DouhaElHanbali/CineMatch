package com.cinematch.repository;

import com.cinematch.entity.Genre;
import java.util.List;

public interface GenreRepository {

    List<Genre> findAll();

    void save(Genre genre);

    void delete(Long id);
}