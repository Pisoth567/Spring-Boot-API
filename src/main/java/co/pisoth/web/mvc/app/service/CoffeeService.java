package co.pisoth.web.mvc.app.service;

import java.math.BigDecimal;
import java.util.List;

import co.pisoth.web.mvc.app.dto.CoffeeResponse;

public interface CoffeeService {

    List<CoffeeResponse> searchCoffee(String name, BigDecimal price);

    CoffeeResponse getCoffeeById(Integer id);

    List<CoffeeResponse> getCoffees();

}
