package co.pisoth.web.mvc.app.dto;

public record  StudentResponse(
    String name,
    String phone,
    String address,
    String grade
) {}