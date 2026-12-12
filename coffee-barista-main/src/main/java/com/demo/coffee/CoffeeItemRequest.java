package com.demo.coffee;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.Locale;

public record CoffeeItemRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 500) String description,
        @NotNull @Positive @Digits(integer = 6, fraction = 2) BigDecimal price,
        @NotBlank @Pattern(regexp = "(hot|cold|any)") @Size(max = 50) String type,
        @NotBlank @Pattern(regexp = "(sleepy|happy|stressed|bored|energetic|focused|any)")
        @Size(max = 30) String mood) {

    public CoffeeItemRequest {
        type = normalize(type);
        mood = mood == null ? "any" : normalize(mood);
    }

    public CoffeeItem toEntity() {
        return new CoffeeItem(name, description, price, type, mood);
    }

    public void update(CoffeeItem coffeeItem) {
        coffeeItem.setName(name);
        coffeeItem.setDescription(description);
        coffeeItem.setPrice(price);
        coffeeItem.setType(type);
        coffeeItem.setMood(mood);
    }

    private static String normalize(String value) {
        return value == null ? null : value.trim().toLowerCase(Locale.ROOT);
    }
}
