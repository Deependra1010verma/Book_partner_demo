package com.example.bookpartner.repository;

import com.example.bookpartner.model.Title;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TitleRepository extends JpaRepository<Title, String> {
    // Additional query methods can be defined here
}
