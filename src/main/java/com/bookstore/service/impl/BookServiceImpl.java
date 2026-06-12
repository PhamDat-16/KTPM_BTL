package com.bookstore.service.impl;

import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import com.bookstore.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    @Override
    public List<Book> getAllBooks() { return bookRepository.findAll(); }

    @Override
    public Book getBookById(Long id) { return bookRepository.findById(id).orElseThrow(); }

    @Override
    public Book saveBook(Book book) { return bookRepository.save(book); }

    @Override
    public void deleteBook(Long id) { bookRepository.deleteById(id); }

    @Override
    public Page<Book> searchAndFilterBooks(String keyword, Double minPrice, Double maxPrice, Long categoryId, int pageNo, int pageSize) {
        if (keyword == null) keyword = "";
        if (minPrice == null) minPrice = 0.0;
        if (maxPrice == null) maxPrice = Double.MAX_VALUE;
        Pageable pageable = PageRequest.of(pageNo - 1, pageSize);
        return bookRepository.searchAndFilterBooks(keyword, minPrice, maxPrice, categoryId, pageable);
    }
}