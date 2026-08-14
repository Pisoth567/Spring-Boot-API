package co.pisoth.web.mvc.app.repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;

import co.pisoth.web.mvc.app.domain.Book;

@Repository
public class BookRepository {

    private final List<Book> books;

    public BookRepository(){
        this.books = new ArrayList<>();

        Book book1 = new Book(1, "Spider Man", new BigDecimal("10000"), "the best movie in 2026.");
        Book book2 = new Book(2, "Super Man", new BigDecimal("11000"), "the best movie in 2023.");
        Book book3 = new Book(3, "The Flash", new BigDecimal("12000"),"the best movie in 2022.");

        books.add(book1);
        books.add(book2);
        books.add(book3);
    }

    @Bean
    public List<Book> beanBook(){
        return books;
    }
}
