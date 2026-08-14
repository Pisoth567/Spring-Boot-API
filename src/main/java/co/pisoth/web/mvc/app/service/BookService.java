package co.pisoth.web.mvc.app.service;

import java.math.BigDecimal;
import java.util.List;

import co.pisoth.web.mvc.app.dto.BookResponse;
import co.pisoth.web.mvc.app.dto.CreateBookRequest;

public interface BookService {
    List<BookResponse> getBooks();

    List<BookResponse> searchBook(String name, BigDecimal price);

    BookResponse createBook(CreateBookRequest createBookRequest);
}
