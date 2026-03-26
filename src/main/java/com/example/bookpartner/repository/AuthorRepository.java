package com.example.bookpartner.repository;

import com.example.bookpartner.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, String> {
    // Additional query methods can be defined here
}
