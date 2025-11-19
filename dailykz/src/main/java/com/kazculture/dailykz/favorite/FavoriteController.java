package com.kazculture.dailykz.favorite;

import com.kazculture.dailykz.card.Card;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.List;

@Controller
public class FavoriteController {
    private final FavoriteService favoriteService;

    public FavoriteController(FavoriteService favoriteService) {
        this.favoriteService = favoriteService;
    }

    @PostMapping("/favorites/toggle")
    public String toggle(@RequestParam Long cardId, Principal principal, @RequestParam(required = false) String redirect) {
        if (principal != null) {
            favoriteService.toggle(principal.getName(), cardId);
        }
        if (redirect != null && !redirect.isBlank()) {
            return "redirect:" + redirect;
        }
        return "redirect:/";
    }

    @GetMapping("/favorites")
    public String favorites(Principal principal, Model model) {
        if (principal == null) {
            return "redirect:/login";
        }
        List<Card> cards = favoriteService.listCards(principal.getName());
        model.addAttribute("cards", cards);
        return "favorites";
    }
}
