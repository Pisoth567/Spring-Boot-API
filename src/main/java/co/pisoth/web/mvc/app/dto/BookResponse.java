package co.pisoth.web.mvc.app.dto;

import java.math.BigDecimal;

public record BookResponse(
    String name,
    BigDecimal price,
    String description
) {}