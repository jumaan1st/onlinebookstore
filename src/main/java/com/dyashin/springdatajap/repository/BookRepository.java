package com.dyashin.springdatajap.repository;

import com.dyashin.springdatajap.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;


public interface BookRepository extends JpaRepository<Book, Long> {
}
