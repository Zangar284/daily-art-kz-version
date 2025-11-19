package com.kazculture.dailykz.card;

import com.kazculture.dailykz.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CardService {
    private final CardRepository repository;

    public CardService(CardRepository repository) {
        this.repository = repository;
    }

    public Card create(Card card) {
        return repository.save(card);
    }

    public Card update(Long id, Card update) {
        Card existing = repository.findById(id).orElseThrow(() -> new NoSuchElementException("Card not found"));
        existing.setTitle(update.getTitle());
        existing.setSubtitle(update.getSubtitle());
        existing.setContent(update.getContent());
        existing.setImageUrl(update.getImageUrl());
        existing.setAuthor(update.getAuthor());
        existing.setCity(update.getCity());
        existing.setPeriod(update.getPeriod());
        existing.setSourceUrl(update.getSourceUrl());
        existing.setCategory(update.getCategory());
        existing.setPublishDate(update.getPublishDate());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Card get(Long id) {
        return repository.findById(id).orElseThrow(() -> new NoSuchElementException("Card not found"));
    }

    public List<Card> listAll() {
        return repository.findAll();
    }

    public Page<Card> archive(Category category, int page, int size) {
        Sort sort = Sort.by(Sort.Direction.DESC, "publishDate");
        if (category == null) {
            return repository.findAll(PageRequest.of(page, size, sort));
        }
        return repository.findByCategory(category, PageRequest.of(page, size, sort));
    }

    public Card daily(LocalDate date) {
        LocalDate target = date != null ? date : LocalDate.now();
        return repository.findByPublishDate(target)
                .orElseGet(() -> repository.findAll(PageRequest.of(0, 1, Sort.by(Sort.Direction.DESC, "publishDate")))
                        .getContent().stream().findFirst()
                        .orElseThrow(() -> new NoSuchElementException("No cards")));
    }
}


