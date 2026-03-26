package com.example.bookpartner.dao;

import com.example.bookpartner.dto.DiscountDto;
import java.util.Optional;

public interface DiscountDao {
    DiscountDto save(DiscountDto dto);
    // Add findById, delete, etc.
}
