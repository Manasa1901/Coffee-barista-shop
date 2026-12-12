package com.demo.coffee;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/coffees")
public class CoffeeItemController {

    private final CoffeeItemRepository coffeeItemRepository;

    public CoffeeItemController(CoffeeItemRepository coffeeItemRepository) {
        this.coffeeItemRepository = coffeeItemRepository;
    }

    @GetMapping
    public List<CoffeeItem> getAll() {
        return coffeeItemRepository.findAll(Sort.by("id"));
    }

    @GetMapping("/{id}")
    public CoffeeItem getById(@PathVariable Long id) {
        return findCoffeeItem(id);
    }

    @PostMapping
    public ResponseEntity<CoffeeItem> create(@Valid @RequestBody CoffeeItemRequest request) {
        CoffeeItem savedCoffeeItem = coffeeItemRepository.save(request.toEntity());
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedCoffeeItem.getId())
                .toUri();
        return ResponseEntity.created(location).body(savedCoffeeItem);
    }

    @PutMapping("/{id}")
    public CoffeeItem update(
            @PathVariable Long id,
            @Valid @RequestBody CoffeeItemRequest request) {
        CoffeeItem coffeeItem = findCoffeeItem(id);
        request.update(coffeeItem);
        return coffeeItemRepository.save(coffeeItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        coffeeItemRepository.delete(findCoffeeItem(id));
        return ResponseEntity.noContent().build();
    }

    private CoffeeItem findCoffeeItem(Long id) {
        return coffeeItemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
