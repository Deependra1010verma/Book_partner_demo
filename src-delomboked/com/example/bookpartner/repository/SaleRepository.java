package com.example.bookpartner.repository;

import com.example.bookpartner.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    // Additional query methods can be defined here
}
