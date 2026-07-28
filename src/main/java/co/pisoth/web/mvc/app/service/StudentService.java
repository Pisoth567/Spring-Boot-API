package co.pisoth.web.mvc.app.service;

import java.util.List;

import co.pisoth.web.mvc.app.dto.StudentResponse;

public interface StudentService {
    List<StudentResponse> getStudents();

    StudentResponse getStudentById(Integer id);

    
}
