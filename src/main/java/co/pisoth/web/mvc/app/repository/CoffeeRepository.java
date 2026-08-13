package co.pisoth.web.mvc.app.repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import co.pisoth.web.mvc.app.domain.Coffee;

@Repository
public class CoffeeRepository {

    private final List<Coffee> coffees;

    public CoffeeRepository(){
        this.coffees = new ArrayList<>();

        Coffee coffee = new Coffee(1, "Ice Latte", "Coffee from American", new BigDecimal("6000"));
        Coffee coffee2 = new Coffee(2, "Americano", "Coffee from Mexico", new BigDecimal("5000"));
        Coffee coffee3 = new Coffee(3, "Macha Latte", "Coffee from Cambodia", new BigDecimal("8000"));

        coffees.add(coffee);
        coffees.add(coffee2);
        coffees.add(coffee3);
    }

    public List<Coffee> getCoffees(){
        return coffees;
    }
}