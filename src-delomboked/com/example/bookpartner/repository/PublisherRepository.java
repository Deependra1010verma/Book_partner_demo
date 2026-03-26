package com.example.bookpartner.repository;

import com.example.bookpartner.model.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PublisherRepository extends JpaRepository<Publisher, String> {
    // Additional query methods can be defined here
}
