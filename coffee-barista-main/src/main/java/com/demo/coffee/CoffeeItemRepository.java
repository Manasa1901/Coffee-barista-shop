package com.demo.coffee;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CoffeeItemRepository extends JpaRepository<CoffeeItem, Long> {

    @Query("""
            select coffee from CoffeeItem coffee
            where lower(coalesce(coffee.mood, 'any')) in :moods
              and lower(coffee.type) in :types
            order by coffee.id
            """)
    List<CoffeeItem> findMatching(
            @Param("moods") List<String> moods,
            @Param("types") List<String> types);
}
