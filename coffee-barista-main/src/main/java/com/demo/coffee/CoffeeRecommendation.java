package com.demo.coffee;

import java.math.BigDecimal;

public record CoffeeRecommendation(
        Long id,
        String name,
        String description,
        BigDecimal price,
        String type,
        String mood,
        String reason) {
}
