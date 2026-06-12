package com.bookstore.repository;

import com.bookstore.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    @Query("SELECT b FROM Book b WHERE " +
           "(:categoryId IS NULL OR b.category.id = :categoryId) AND " +
           "(LOWER(b.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(b.author) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND b.price >= :minPrice AND b.price <= :maxPrice")
    Page<Book> searchAndFilterBooks(@Param("keyword") String keyword, 
                                    @Param("minPrice") Double minPrice, 
                                    @Param("maxPrice") Double maxPrice,
                                    @Param("categoryId") Long categoryId,
                                    Pageable pageable);
}