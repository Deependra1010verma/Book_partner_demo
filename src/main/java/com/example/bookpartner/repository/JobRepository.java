package com.example.bookpartner.repository;

import com.example.bookpartner.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job, Integer> {
    // Additional query methods can be defined here
}
