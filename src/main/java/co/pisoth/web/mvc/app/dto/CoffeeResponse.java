package co.pisoth.web.mvc.app.dto;

import java.math.BigDecimal;

public record CoffeeResponse(
        Integer id,
        String name,
        String description,
        BigDecimal price
) {}
