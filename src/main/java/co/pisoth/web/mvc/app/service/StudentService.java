package co.pisoth.web.mvc.app.service;

import java.math.BigDecimal;
import java.util.List;

import co.pisoth.web.mvc.app.dto.CreateStudentRequest;
import co.pisoth.web.mvc.app.dto.StudentResponse;

public interface StudentService {
    List<StudentResponse> getStudents();

    StudentResponse getStudentById(Integer id);

    List<StudentResponse> searchStudent(String name, Integer id);

    StudentResponse createStudent(CreateStudentRequest createStudentRequest);
}
