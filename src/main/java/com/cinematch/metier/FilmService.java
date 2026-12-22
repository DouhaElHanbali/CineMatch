package com.cinematch.metier;

import com.cinematch.entity.Film;
import com.cinematch.entity.Genre;
import com.cinematch.entity.Role;
import com.cinematch.entity.Utilisateur;
import com.cinematch.exception.ErreurMetier;
import com.cinematch.repository.FilmRepository;
import com.cinematch.repository.GenreRepository;

import java.util.List;

public class FilmService {
    private final FilmRepository filmRepository;
    private final GenreRepository genreRepository;

    public FilmService(FilmRepository filmRepository, GenreRepository genreRepository) {
        this.filmRepository = filmRepository;
        this.genreRepository = genreRepository;
    }

    public List<Film> consulterCatalogue() {
        return filmRepository.findAll();
    }

    public List<Film> rechercherFilm(String motCle) {
        Validation.verifierTexteObligatoire(motCle, "Le mot-clé");
        return filmRepository.search(motCle.trim());
    }

    public Film consulterDetails(Long filmId) {
        Validation.verifierIdentifiant(filmId, "du film");
        Film film = filmRepository.findById(filmId);
        if (film == null) {
            throw new ErreurMetier("Film introuvable.");
        }
        return film;
    }

    public void ajouterFilm(Utilisateur acteur, Film film) {
        verifierAdmin(acteur);
        verifierFilm(film);
        filmRepository.save(film);
    }

    public void modifierFilm(Utilisateur acteur, Film film) {
        verifierAdmin(acteur);
        verifierFilm(film);
        if (film.getId() == null || filmRepository.findById(film.getId()) == null) {
            throw new ErreurMetier("Film introuvable.");
        }
        // filmRepository.update(film);
        filmRepository.save(film);
    }

    public void supprimerFilm(Utilisateur acteur, Long filmId) {
        verifierAdmin(acteur);
        consulterDetails(filmId);
        filmRepository.delete(filmId);
    }

    public List<Genre> consulterGenres() {
        return genreRepository.findAll();
    }

    public void ajouterGenre(Utilisateur acteur, Genre genre) {
        verifierAdmin(acteur);
        if (genre == null || genre.getNom() == null || genre.getNom().trim().isEmpty()) {
            throw new ErreurMetier("Le nom du genre est obligatoire.");
        }
        genreRepository.save(genre);
    }

    private void verifierFilm(Film film) {
        if (film == null || film.getTitre() == null || film.getTitre().trim().isEmpty()) {
            throw new ErreurMetier("Le titre du film est obligatoire.");
        }
        if (film.getAnneeSortie() <= 0 || film.getDuree() <= 0) {
            throw new ErreurMetier("L'année et la durée du film doivent être valides.");
        }
    }

    private void verifierAdmin(Utilisateur acteur) {
        if (acteur == null || acteur.getRole() != Role.ADMIN) {
            throw new ErreurMetier("Action réservée à l'administrateur.");
        }
    }
}
