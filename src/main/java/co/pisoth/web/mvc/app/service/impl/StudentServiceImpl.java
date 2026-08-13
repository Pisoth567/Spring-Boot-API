package co.pisoth.web.mvc.app.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Random;

import co.pisoth.web.mvc.app.dto.CreateStudentRequest;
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

    @Override
    public List<StudentResponse> searchStudent(String name, Integer id) {

        return studentRepository
                .studentBean()
                .stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()) || s.getId().equals(id))
                .map(s -> new StudentResponse(s.getName(), s.getPhone(), s.getAddress(), s.getGrade()))
                .toList();
    }

    @Override
    public StudentResponse createStudent(CreateStudentRequest createStudentRequest) {
        Student student = new Student();

        student.setId(new Random().nextInt(9999));
        student.setName(createStudentRequest.name());
        student.setAddress(createStudentRequest.address());
        student.setPhone(createStudentRequest.phoneNumber());

        boolean isExist = studentRepository.studentBean().stream().anyMatch(s -> student.getId().equals(s.getId()));

        if (isExist) throw new RuntimeException("The ID Already Exist!");

        studentRepository.studentBean().add(student);

        return new StudentResponse(student.getName(), student.getPhone(), student.getAddress() ,student.getGrade());
    }
}