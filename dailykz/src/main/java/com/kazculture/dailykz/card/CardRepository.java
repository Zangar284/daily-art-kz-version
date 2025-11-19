package com.kazculture.dailykz.card;

import com.kazculture.dailykz.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {
    Page<Card> findByCategory(Category category, Pageable pageable);
    Optional<Card> findByPublishDate(LocalDate publishDate);
}
