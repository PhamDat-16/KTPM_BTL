package com.bookstore.repository;

import com.bookstore.entity.Category;
import com.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Kế thừa sẵn save(), findAll(), findById(), deleteById()
}

