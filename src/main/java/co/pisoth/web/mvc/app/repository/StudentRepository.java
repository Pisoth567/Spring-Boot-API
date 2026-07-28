package co.pisoth.web.mvc.app.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import co.pisoth.web.mvc.app.domain.Student;

@Repository
public class StudentRepository {

    @Bean
    public List<Student> studentBean(){
        Student s1 = new Student(UUID.randomUUID().toString(), 1, "Huy", "098765431", "Phnom Penh", "A");
        Student s2 = new Student(UUID.randomUUID().toString(), 2, "Khym", "098765431", "Phnom Penh", "A");
        Student s3 = new Student(UUID.randomUUID().toString(), 3, "Den", "098765431", "Phnom Penh", "A");

        return List.of(s1, s2, s3);
    }
}
