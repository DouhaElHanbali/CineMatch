package com.cinematch.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "film")
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String synopsis;

    @Column(name = "annee_sortie")
    private Integer anneeSortie;

    private Integer duree;

    @Column(name = "affiche_url", length = 500)
    private String afficheUrl;

    // Relation avec Genre
    @ManyToMany
    @JoinTable(
            name = "film_genre",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>();

    // Relation avec Evaluation
    @OneToMany(mappedBy = "film")
    private List<Evaluation> evaluations = new ArrayList<>();

    // Relation avec Recommandation
    @OneToMany(mappedBy = "film")
    private List<Recommandation> recommandations =
            new ArrayList<>();

    public Film() {
    }

    public Film(String titre) {
        this.titre = titre;
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }

    public Integer getAnneeSortie() {
        return anneeSortie;
    }

    public void setAnneeSortie(Integer anneeSortie) {
        this.anneeSortie = anneeSortie;
    }

    public Integer getDuree() {
        return duree;
    }

    public void setDuree(Integer duree) {
        this.duree = duree;
    }

    public String getAfficheUrl() {
        return afficheUrl;
    }

    public void setAfficheUrl(String afficheUrl) {
        this.afficheUrl = afficheUrl;
    }

    public Set<Genre> getGenres() {
        return genres;
    }

    public List<Evaluation> getEvaluations() {
        return evaluations;
    }

    public List<Recommandation> getRecommandations() {
        return recommandations;
    }

    public void ajouterGenre(Genre genre) {
        genres.add(genre);
        genre.getFilms().add(this);
    }

    public void supprimerGenre(Genre genre) {
        genres.remove(genre);
        genre.getFilms().remove(this);
    }
}