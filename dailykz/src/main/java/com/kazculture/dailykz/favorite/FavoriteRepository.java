package com.kazculture.dailykz.favorite;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {
    List<Favorite> findByUsername(String username);
    boolean existsByUsernameAndCardId(String username, Long cardId);
    void deleteByUsernameAndCardId(String username, Long cardId);
}
