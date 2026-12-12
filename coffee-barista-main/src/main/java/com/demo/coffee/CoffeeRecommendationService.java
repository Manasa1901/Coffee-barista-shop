package com.demo.coffee;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CoffeeRecommendationService {

    private static final Set<String> MOODS =
            Set.of("sleepy", "happy", "stressed", "bored", "energetic", "focused");
    private static final Set<String> TEMPERATURES = Set.of("hot", "cold", "any");

    private final CoffeeItemRepository coffeeItemRepository;

    public CoffeeRecommendationService(CoffeeItemRepository coffeeItemRepository) {
        this.coffeeItemRepository = coffeeItemRepository;
    }

    public CoffeeRecommendation recommend(String moodInput, String temperatureInput) {
        String mood = normalize(moodInput, "mood", MOODS);
        String temperature = normalize(temperatureInput, "temperature", TEMPERATURES);

        List<String> moods = List.of(mood, "any");
        List<String> types = temperature.equals("any")
                ? List.of("hot", "cold", "any")
                : List.of(temperature, "any");
        List<CoffeeItem> matches = coffeeItemRepository.findMatching(moods, types);

        if (matches.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No menu coffee matches that mood and temperature. Add a matching coffee item first.");
        }

        CoffeeItem coffee = matches.getFirst();
        return new CoffeeRecommendation(
                coffee.getId(),
                coffee.getName(),
                coffee.getDescription(),
                coffee.getPrice(),
                coffee.getType(),
                coffee.getMood() == null ? "any" : coffee.getMood(),
                reasonFor(mood));
    }

    private String normalize(String value, String field, Set<String> acceptedValues) {
        String normalized = value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
        if (!acceptedValues.contains(normalized)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid " + field + ". Allowed values: " + String.join(", ", acceptedValues) + ".");
        }
        return normalized;
    }

    private String reasonFor(String mood) {
        return switch (mood) {
            case "sleepy" -> "A warming boost to help you wake up. Bengaluru traffic can wait.";
            case "happy" -> "A cheerful cup to keep the good mood brewing.";
            case "stressed" -> "A smooth, comforting choice for a little pause.";
            case "bored" -> "A fun new flavour to make the next sip less predictable.";
            case "energetic" -> "A bold pick to match your get-up-and-go.";
            case "focused" -> "A balanced cup to help you settle into the task.";
            default -> throw new IllegalStateException("Mood was validated before selecting a reason.");
        };
    }
}
