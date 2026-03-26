package com.example.bookpartner.repository;

import com.example.bookpartner.model.TitleAuthor;
import com.example.bookpartner.model.TitleAuthorId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TitleAuthorRepository extends JpaRepository<TitleAuthor, TitleAuthorId> {
    // Additional query methods can be defined here
}
