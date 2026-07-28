package co.pisoth.web.mvc.app.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import co.pisoth.web.mvc.app.domain.Student;
import co.pisoth.web.mvc.app.dto.StudentResponse;
import co.pisoth.web.mvc.app.repository.StudentRepository;
import co.pisoth.web.mvc.app.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{

    final private StudentRepository studentRepository;

    

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentResponse getStudentById(Integer id) {

        return studentRepository
                .studentBean()
                .stream()
                .filter(student -> student.getId().equals(id))
                .map(student -> new StudentResponse(
                        student.getName(),
                        student.getAddress(),
                        student.getPhone(),
                        student.getGrade()
                ))
                .findFirst()
                .orElse(null);
}

    @Override
    public List<StudentResponse> getStudents(){
        List<Student> students = studentRepository.studentBean(); 

        return students.stream()
        .map(s-> new StudentResponse(
            s.getName(),
            s.getAddress(),
            s.getPhone(),
            s.getGrade()
        )).toList();

    }
    
    
}
