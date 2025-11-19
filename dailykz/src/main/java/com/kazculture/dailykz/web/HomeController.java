package com.kazculture.dailykz.web;

import com.kazculture.dailykz.card.Card;
import com.kazculture.dailykz.card.CardService;
import com.kazculture.dailykz.model.Category;
import com.kazculture.dailykz.favorite.FavoriteService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    private final CardService service;
    private final FavoriteService favoriteService;

    public HomeController(CardService service, FavoriteService favoriteService) {
        this.service = service;
        this.favoriteService = favoriteService;
    }

    @GetMapping("/")
    public String daily(Model model, java.security.Principal principal) {
        Card card = service.daily(null);
        model.addAttribute("card", card);
        if (principal != null) {
            boolean isFav = favoriteService.isFavorite(principal.getName(), card.getId());
            model.addAttribute("isFavorite", isFav);
        }
        return "daily";
    }

    @GetMapping("/archive")
    public String archive(@RequestParam(required = false) Category category,
                          @RequestParam(defaultValue = "0") int page,
                          @RequestParam(defaultValue = "12") int size,
                          Model model) {
        Page<Card> cards = service.archive(category, page, size);
        model.addAttribute("page", cards);
        model.addAttribute("category", category);
        return "archive";
    }

    @GetMapping("/cards/{id}")
    public String detail(@PathVariable Long id, Model model, java.security.Principal principal) {
        Card card = service.get(id);
        model.addAttribute("card", card);
        if (principal != null) {
            boolean isFav = favoriteService.isFavorite(principal.getName(), card.getId());
            model.addAttribute("isFavorite", isFav);
        }
        return "detail";
    }
}


