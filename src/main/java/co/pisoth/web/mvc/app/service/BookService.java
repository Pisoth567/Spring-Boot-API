package co.pisoth.web.mvc.app.service;

import java.util.List;

import co.pisoth.web.mvc.app.dto.BookResponse;

public interface BookService {
    List<BookResponse> getBooks();    
}
