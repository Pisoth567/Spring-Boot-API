package co.pisoth.web.mvc.app.controller;

import java.math.BigDecimal;
import java.util.List;

import co.pisoth.web.mvc.app.dto.CreateBookRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/search")
    public List<BookResponse> searchBooks(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) BigDecimal price){
        return bookService.searchBook(name, price);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public BookResponse createBook(@RequestBody CreateBookRequest createBookRequest){
        return bookService.createBook(createBookRequest);
    }

}
