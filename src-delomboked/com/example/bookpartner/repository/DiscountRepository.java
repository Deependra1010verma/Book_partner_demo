package com.example.bookpartner.repository;

import com.example.bookpartner.model.Discount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiscountRepository extends JpaRepository<Discount, String> {
    // Additional query methods can be defined here
}
