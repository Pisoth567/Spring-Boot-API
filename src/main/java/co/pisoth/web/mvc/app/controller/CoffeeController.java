package co.pisoth.web.mvc.app.controller;

import java.math.BigDecimal;
import java.util.List;

import co.pisoth.web.mvc.app.dto.UpdateCoffeeRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import co.pisoth.web.mvc.app.dto.CoffeeResponse;
import co.pisoth.web.mvc.app.dto.CreateCoffeeRequest;
import co.pisoth.web.mvc.app.service.CoffeeService;

@RestController
public class CoffeeController {
    
    private final CoffeeService coffeeService;

    public CoffeeController(CoffeeService coffeeService){
        this.coffeeService = coffeeService;
    }

    @PutMapping("/api/v1/coffee/{id}")
    public CoffeeResponse updateCoffeeById(
            @Valid @PathVariable Integer id,
            @RequestBody UpdateCoffeeRequest updateCoffeeRequest){
        return coffeeService.updateCoffeeById(id, updateCoffeeRequest);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/api/v1/coffees")
    public CoffeeResponse createCoffee(@Valid @RequestBody CreateCoffeeRequest createCoffeeRequest){
        return coffeeService.createCoffee(createCoffeeRequest);
    }

    @GetMapping("/api/v1/coffees/search")
    public List<CoffeeResponse> searchCoffee(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) BigDecimal price) {

        return coffeeService.searchCoffee(name, price);
    }


    @GetMapping("/api/v1/coffees/{id}")
    public CoffeeResponse getCoffeeById(@PathVariable("id") Integer id){
        return coffeeService.getCoffeeById(id);
    }

    
    @GetMapping("/api/v1/coffees")
    public List<CoffeeResponse> getCoffees(){
        return coffeeService.getCoffees();
    }
}