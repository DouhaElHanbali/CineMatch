package com.cinematch.repository;

import com.cinematch.entity.Recommandation;
import java.util.List;

public interface RecommandationRepository {
    // List<Recommandation> findByUtilisateur(Long utilisateurId);
    List<Recommandation> findByUser(Long userId);
    // void save(Recommandation recommandation);
    void saveAll(List<Recommandation> items);
    // void deleteByUtilisateur(Long utilisateurId);
    void deleteByUser(Long userId);
}