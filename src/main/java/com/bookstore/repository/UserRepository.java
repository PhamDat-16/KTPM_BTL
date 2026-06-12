package com.bookstore.repository;

import com.bookstore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Tìm người dùng theo tên đăng nhập (dùng cho Spring Security)
    Optional<User> findByUsername(String username);
    
    // Tìm người dùng theo email (để kiểm tra email đã tồn tại khi đăng ký chưa)
    Optional<User> findByEmail(String email);
}