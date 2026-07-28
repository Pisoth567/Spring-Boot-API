package co.pisoth.web.mvc.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.pisoth.web.mvc.app.dto.StudentResponse;
import co.pisoth.web.mvc.app.service.StudentService;
import lombok.extern.slf4j.Slf4j;


@RestController
@Slf4j
@RequestMapping("/api/v1/students")
public class StudentController {
    
    final private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentResponse> getStudents(){
        return studentService.getStudents();
    }

    @GetMapping("{id}")
    public StudentResponse getStudentById(@PathVariable("id") Integer id) {

        return studentService.getStudentById(id);
    }
    
}