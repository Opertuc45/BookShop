package com.example.shopapp.repository;

import com.example.shopapp.entity.Book;
import com.example.shopapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
}
