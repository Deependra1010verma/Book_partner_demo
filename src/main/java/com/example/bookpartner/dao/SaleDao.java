package com.example.bookpartner.dao;

import com.example.bookpartner.dto.SaleDto;
import java.util.Optional;

public interface SaleDao {
    SaleDto save(SaleDto dto);
    // Add findById, delete, etc.
}
