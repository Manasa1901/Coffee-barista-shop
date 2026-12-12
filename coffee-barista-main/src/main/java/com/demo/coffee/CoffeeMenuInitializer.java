package com.demo.coffee;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class CoffeeMenuInitializer implements ApplicationRunner {

    private final CoffeeItemRepository coffeeItemRepository;

    public CoffeeMenuInitializer(CoffeeItemRepository coffeeItemRepository) {
        this.coffeeItemRepository = coffeeItemRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (coffeeItemRepository.count() > 0) {
            return;
        }

        coffeeItemRepository.saveAll(List.of(
                item("Wake-Up Filter", "Strong South Indian filter coffee with a smooth finish.", "120.00", "hot", "sleepy"),
                item("Iced Espresso Lift", "Chilled espresso with a bright, clean finish.", "150.00", "cold", "sleepy"),
                item("Sunshine Mocha", "Hot espresso, chocolate, and steamed milk.", "180.00", "hot", "happy"),
                item("Happy Cloud Cold Brew", "Cold brew with a creamy vanilla note.", "190.00", "cold", "happy"),
                item("Calm Cardamom Latte", "A gentle hot latte with a hint of cardamom.", "170.00", "hot", "stressed"),
                item("Quiet Vanilla Cold Brew", "Smooth cold brew with soft vanilla sweetness.", "190.00", "cold", "stressed"),
                item("Masala Coffee Twist", "Aromatic hot coffee with a playful spice finish.", "160.00", "hot", "bored"),
                item("Playful Orange Cold Brew", "Cold brew with a lively citrus note.", "195.00", "cold", "bored"),
                item("Double Shot Bengaluru", "A bold double espresso, short and powerful.", "140.00", "hot", "energetic"),
                item("Citrus Nitro Kick", "Chilled nitro coffee with a crisp citrus edge.", "210.00", "cold", "energetic"),
                item("Focus Flat White", "Balanced espresso with silky steamed milk.", "170.00", "hot", "focused"),
                item("Steady Cold Brew", "Slow-steeped coffee with a clean, mellow finish.", "185.00", "cold", "focused")));
    }

    private CoffeeItem item(String name, String description, String price, String type, String mood) {
        return new CoffeeItem(name, description, new BigDecimal(price), type, mood);
    }
}
