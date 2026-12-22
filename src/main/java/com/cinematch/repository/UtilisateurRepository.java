package com.cinematch.repository;

import com.cinematch.entity.Utilisateur;
import java.util.List;

public interface UtilisateurRepository {
    Utilisateur findById(Long id);
    Utilisateur findByEmail(String email);
    List<Utilisateur> findAll();
    void save(Utilisateur utilisateur);
    // void update(Utilisateur utilisateur);
    void delete(Long id);
}