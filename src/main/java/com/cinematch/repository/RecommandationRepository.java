package com.cinematch.repository;

import com.cinematch.entity.Recommandation;
import java.util.List;

public interface RecommandationRepository {

    List<Recommandation> findByUser(Long userId);

    void saveAll(List<Recommandation> items);
}