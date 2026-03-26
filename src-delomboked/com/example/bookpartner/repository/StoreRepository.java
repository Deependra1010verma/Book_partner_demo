package com.example.bookpartner.repository;

import com.example.bookpartner.model.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreRepository extends JpaRepository<Store, String> {
    // Additional query methods can be defined here
}
