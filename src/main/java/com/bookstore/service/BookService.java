package com.bookstore.service;

import com.bookstore.entity.Book;
import org.springframework.data.domain.Page;
import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book saveBook(Book book);
    void deleteBook(Long id);
    Page<Book> searchAndFilterBooks(String keyword, Double minPrice, Double maxPrice, Long categoryId, int pageNo, int pageSize);
}