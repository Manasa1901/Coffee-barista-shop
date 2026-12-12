package com.demo.coffee;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/coffee")
public class CoffeeController {

    private final CoffeeRecommendationService recommendationService;

    public CoffeeController(CoffeeRecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @GetMapping
    public CoffeeRecommendation recommend(
            @RequestParam(defaultValue = "sleepy") String mood,
            @RequestParam(defaultValue = "any") String temperature) {
        return recommendationService.recommend(mood, temperature);
    }
}
