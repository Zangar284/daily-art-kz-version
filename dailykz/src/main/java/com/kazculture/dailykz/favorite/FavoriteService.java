package com.kazculture.dailykz.favorite;

import com.kazculture.dailykz.card.Card;
import com.kazculture.dailykz.card.CardRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class FavoriteService {
    private final FavoriteRepository favoriteRepository;
    private final CardRepository cardRepository;

    public FavoriteService(FavoriteRepository favoriteRepository, CardRepository cardRepository) {
        this.favoriteRepository = favoriteRepository;
        this.cardRepository = cardRepository;
    }

    public boolean isFavorite(String username, Long cardId) {
        return favoriteRepository.existsByUsernameAndCardId(username, cardId);
    }

    public void toggle(String username, Long cardId) {
        if (favoriteRepository.existsByUsernameAndCardId(username, cardId)) {
            favoriteRepository.deleteByUsernameAndCardId(username, cardId);
        } else {
            Favorite fav = Favorite.builder().username(username).cardId(cardId).build();
            favoriteRepository.save(fav);
        }
    }

    public List<Card> listCards(String username) {
        List<Favorite> favs = favoriteRepository.findByUsername(username);
        Set<Long> ids = favs.stream().map(Favorite::getCardId).collect(Collectors.toSet());
        if (ids.isEmpty()) return List.of();
        return cardRepository.findAllById(ids);
    }
}
