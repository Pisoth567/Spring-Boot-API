package co.pisoth.web.mvc.app.service;

import java.math.BigDecimal;
import java.util.List;

import co.pisoth.web.mvc.app.dto.CoffeeResponse;
import co.pisoth.web.mvc.app.dto.CreateCoffeeRequest;
import co.pisoth.web.mvc.app.dto.UpdateCoffeeRequest;

public interface CoffeeService {

    CoffeeResponse updateCoffeeById(Integer id, UpdateCoffeeRequest updateCoffeeRequest);


    // 1. Expected result ( return type: void, object, collection...)
    // 2. Logic: add single coffee
    // 3. parameter are used for client submission
    CoffeeResponse createCoffee(CreateCoffeeRequest createCoffeeRequest);

    List<CoffeeResponse> searchCoffee(String name, BigDecimal price);

    CoffeeResponse getCoffeeById(Integer id);

    List<CoffeeResponse> getCoffees();

}
