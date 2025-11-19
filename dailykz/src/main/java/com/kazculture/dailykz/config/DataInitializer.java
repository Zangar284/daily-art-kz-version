package com.kazculture.dailykz.config;

import com.kazculture.dailykz.card.Card;
import com.kazculture.dailykz.card.CardRepository;
import com.kazculture.dailykz.model.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedCards(CardRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(Card.builder()
                        .title("Қазақтың қонақжай дәстүрі")
                        .subtitle("Төрге шығару және құрмет")
                        .content("Қонақты төрге шығару дәстүрі қазақ мәдениетінің өзегі болып саналады.")
                        .imageUrl("https://example.com/tradition.jpg")
                        .author(null)
                        .city(null)
                        .period("Дәстүрлі қоғам")
                        .sourceUrl("https://source.example")
                        .category(Category.TRADITION)
                        .publishDate(LocalDate.now())
                        .build());

                repository.save(Card.builder()
                        .title("Алтын адам")
                        .subtitle("Есік қорғаны, б.з.д. V ғ.")
                        .content("Қазақстан тарихындағы ең танымал археологиялық олжа.")
                        .imageUrl("https://example.com/golden-man.jpg")
                        .author(null)
                        .city("Есік")
                        .period("Сақ дәуірі")
                        .sourceUrl("https://source.example")
                        .category(Category.HISTORY)
                        .publishDate(LocalDate.now().minusDays(1))
                        .build());
            }
        };
    }
}
