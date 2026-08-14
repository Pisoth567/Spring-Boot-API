package co.pisoth.web.mvc.app.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

import co.pisoth.web.mvc.app.dto.CreateBookRequest;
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
    public List<BookResponse> searchBook(String name, BigDecimal price) {
        return bookRepository
                .beanBook()
                .stream()
                .filter(book -> book.getName()
                        .toLowerCase()
                        .contains(name.toLowerCase()) || book.getPrice()
                        .equals(price))
                .map(book -> new BookResponse(
                        book.getName(),
                        book.getPrice(),
                        book.getDescription()))
                .toList();
    }

    @Override
    public List<BookResponse> getBooks(){

        List<Book> books = bookRepository.beanBook();

         return books.stream()
                .map(book -> new BookResponse(
                        book.getName(),
                        book.getPrice(),
                        book.getDescription()
                ))
                .toList();
    }

    @Override
    public BookResponse createBook(CreateBookRequest createBookRequest) {
        Book book = new Book();

        book.setId(new Random().nextInt(999));
        book.setName(createBookRequest.name());
        book.setPrice(createBookRequest.price());
        book.setDescription(createBookRequest.description());

        bookRepository.beanBook().add(book);

        return new BookResponse(book.getName(), book.getPrice(), book.getDescription());
    }
}
