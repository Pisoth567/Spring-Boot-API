package co.pisoth.web.mvc.app.dto;

public record CreateStudentRequest(
        String name,
        String address,
        String phoneNumber
) {}
