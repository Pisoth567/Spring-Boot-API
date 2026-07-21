package co.pisoth.web.mvc.app.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import co.pisoth.web.mvc.app.domain.Book;
import co.pisoth.web.mvc.app.dto.BookResponse;
import co.pisoth.web.mvc.app.repository.BookRepository;
import co.pisoth.web.mvc.app.service.BookService;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl( BookRepository bookRepository ){
        this.bookRepository = bookRepository;
    }


    @Override
    public List<BookResponse> getBooks(){

        List<Book> books = bookRepository.beanBook();

         return books.stream()
                .map(book -> new BookResponse(
                        book.getName(),
                        book.getDescription()
                ))
                .toList();
    }

}
