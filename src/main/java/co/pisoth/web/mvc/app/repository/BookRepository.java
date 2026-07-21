package co.pisoth.web.mvc.app.repository;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import co.pisoth.web.mvc.app.domain.Book;

@Repository
public class BookRepository {
    
    @Bean
    public List<Book> beanBook(){
        Book book1 = new Book(1, "Spider Man", "the best movie in 2026.");
        Book book2 = new Book(2, "Super Man", "the best movie in 2023.");
        Book book3 = new Book(3, "The Flash", "the best movie in 2022.");

        return List.of(book1, book2, book3);
    }
}
