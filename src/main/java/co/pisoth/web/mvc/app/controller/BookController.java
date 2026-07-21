package co.pisoth.web.mvc.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.pisoth.web.mvc.app.dto.BookResponse;
import co.pisoth.web.mvc.app.service.BookService;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookResponse> getBooks(){
        return bookService.getBooks();
    }

}
