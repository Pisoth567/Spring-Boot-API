package co.pisoth.web.mvc.app.dto;

import java.math.BigDecimal;

public record CreateCoffeeRequest(
    String name,
    String description,
    BigDecimal price
) {}