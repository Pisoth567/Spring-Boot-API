package co.pisoth.web.mvc.app.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

import co.pisoth.web.mvc.app.dto.UpdateCoffeeRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import co.pisoth.web.mvc.app.domain.Coffee;
import co.pisoth.web.mvc.app.dto.CoffeeResponse;
import co.pisoth.web.mvc.app.dto.CreateCoffeeRequest;
import co.pisoth.web.mvc.app.repository.CoffeeRepository;
import co.pisoth.web.mvc.app.service.CoffeeService;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CoffeeServiceImpl implements CoffeeService {

    private final CoffeeRepository coffeeRepository;

    public CoffeeServiceImpl(CoffeeRepository coffeeRepository){
         this.coffeeRepository = coffeeRepository;
    }

    @Override
    public CoffeeResponse updateCoffeeById(Integer id, UpdateCoffeeRequest updateCoffeeRequest) {
        return coffeeRepository
                .getCoffees()
                .stream()
                .filter(coffee -> coffee.getId().equals(id))
                .findFirst()
                .map(coffee -> {
                    coffee.setName(updateCoffeeRequest.name());
                    coffee.setPrice(updateCoffeeRequest.price());
                    coffee.setDescription(updateCoffeeRequest.description());

                    return coffee;
                })
                .map(newCoffee -> new CoffeeResponse(
                        newCoffee.getId(),
                        newCoffee.getName(),
                        newCoffee.getDescription(),
                        newCoffee.getPrice()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, String.format("The Coffee ID %d is not found!", id)));
    }

    @Override
    public CoffeeResponse createCoffee( CreateCoffeeRequest createCoffeeRequest) {
        Coffee coffee = new Coffee();
        
        coffee.setId(new Random().nextInt(999));
        coffee.setName(createCoffeeRequest.name());
        coffee.setDescription(createCoffeeRequest.description());
        coffee.setPrice(createCoffeeRequest.price());

        boolean isExisting = coffeeRepository.getCoffees()
                        .stream()
                        .anyMatch(c -> c.getId().equals(coffee.getId()));

        if (isExisting){
            throw new RuntimeException("Coffee ID already exist");
        }

        coffeeRepository.getCoffees().add(coffee);

        return new CoffeeResponse(coffee.getId(), coffee.getName(), coffee.getDescription(), coffee.getPrice());
    }


    @Override
    public List<CoffeeResponse> searchCoffee(String name, BigDecimal price){

        // Useful
        return coffeeRepository.getCoffees()
        .stream()
        .filter(coffee -> coffee.getName().toLowerCase().contains(name.toLowerCase()) || coffee.getPrice().equals(price))
        .map(coffee -> new CoffeeResponse(coffee.getId(), coffee.getName(), coffee.getDescription(), coffee.getPrice()))
        .toList();

    // List<Coffee> coffees = coffeeRepository.coffeeRepository.getCoffees()();

    // return coffees.stream()
    //         .filter(coffee ->
    //             (name != null && !name.isBlank()
    //                 && coffee.getName().toLowerCase().contains(name.toLowerCase()))
    //             ||
    //             (price != null
    //                 && coffee.getPrice().compareTo(price) == 0)
    //         )
    //         .map(coffee -> new CoffeeResponse(
    //                 coffee.getName(),
    //                 coffee.getDescription(),
    //                 coffee.getPrice()
    //         ))
    //         .toList();
    }


    @Override
    public CoffeeResponse getCoffeeById(Integer id){
        //List<Coffee> coffees = coffeeRepository.coffeeRepository.getCoffees()();

        return coffeeRepository.getCoffees()
        .stream()
        .filter(coffee -> coffee.getId().equals(id))
        .map(coffee -> new CoffeeResponse(
                coffee.getId(),
                coffee.getName(),
                coffee.getDescription(),
                coffee.getPrice())
        )
        .findFirst()
        .orElse(null);
    }

    @Override
    public List<CoffeeResponse> getCoffees(){
        //List<Coffee> coffees = coffeeRepository.coffeeRepository.getCoffees()();

        return coffeeRepository.getCoffees()
        .stream()
        .map(coffee -> new CoffeeResponse(
                coffee.getId(),
                coffee.getName(),
                coffee.getDescription(),
                coffee.getPrice()
        ))
        .toList();
    };
}