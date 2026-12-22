package com.cinematch.metier;

import com.cinematch.entity.*;
import com.cinematch.exception.ErreurMetier;
import com.cinematch.repository.EvaluationRepository;
import com.cinematch.repository.FilmRepository;
import com.cinematch.repository.RecommandationRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RecommendationService {
    private final EvaluationRepository evaluationRepository;
    private final FilmRepository filmRepository;
    private final RecommandationRepository recommandationRepository;
    private final CollaborativeFilteringEngine engine;

    public RecommendationService(EvaluationRepository evaluationRepository,
                                 FilmRepository filmRepository,
                                 RecommandationRepository recommandationRepository,
                                 CollaborativeFilteringEngine engine) {
        this.evaluationRepository = evaluationRepository;
        this.filmRepository = filmRepository;
        this.recommandationRepository = recommandationRepository;
        this.engine = engine;
    }

    public List<Recommandation> consulterRecommandations(Utilisateur user) {
        verifierUser(user);
        // return recommandationRepository.findByUtilisateur(user.getId());
        return recommandationRepository.findByUser(user.getId());
    }

    public List<Recommandation> genererRecommandations(Utilisateur user) {
        verifierUser(user);
        List<Evaluation> toutesNotes = evaluationRepository.findAll();
        // List<Evaluation> mesNotes = evaluationRepository.findByUtilisateur(user.getId());
        List<Evaluation> mesNotes = evaluationRepository.findByUser(user.getId());
        List<Film> films = filmRepository.findAll();

        List<Recommandation> resultat = new ArrayList<Recommandation>();
        int position = 1;

        for (Film film : films) {
            boolean dejaNote = false;
            for (Evaluation evaluation : mesNotes) {
                if (evaluation.getFilm().getId().equals(film.getId())) {
                    dejaNote = true;
                    break;
                }
            }

            if (!dejaNote) {
                double score = engine.predireNote(user.getId(), film.getId(), toutesNotes);
                if (score > 0) {
                    Recommandation recommandation = new Recommandation();
                    recommandation.setUtilisateur(user);
                    recommandation.setFilm(film);
                    recommandation.setScorePredit(score);
                    recommandation.setDateGeneration(LocalDateTime.now());
                    recommandation.setPosition(position++);
                    resultat.add(recommandation);
                }
            }
        }

        // recommandationRepository.deleteByUtilisateur(user.getId());
        recommandationRepository.deleteByUser(user.getId());
        for (Recommandation recommandation : resultat) {
            // recommandationRepository.save(recommandation);
            recommandationRepository.saveAll(resultat);
        }
        return resultat;
    }

    private void verifierUser(Utilisateur user) {
        if (user == null || user.getRole() != Role.USER || !user.isActif()) {
            throw new ErreurMetier("Les recommandations sont réservées aux utilisateurs actifs.");
        }
    }
}
