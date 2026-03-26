package com.example.bookpartner.repository;

import com.example.bookpartner.model.RoySched;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoySchedRepository extends JpaRepository<RoySched, Long> {
    // Additional query methods can be defined here
}
