package co.pisoth.web.mvc.app.controller;

import java.util.List;

import co.pisoth.web.mvc.app.dto.CreateStudentRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/{id}")
    public StudentResponse getStudentById(@PathVariable("id") Integer id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/search")
    public List<StudentResponse> searchStudent(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer id){
        return studentService.searchStudent(name, id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public StudentResponse createStudent(@RequestBody CreateStudentRequest createStudentRequest){
        return studentService.createStudent(createStudentRequest);
    }

}