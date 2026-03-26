package com.example.bookpartner.dao;

import com.example.bookpartner.dto.StoreDto;
import java.util.Optional;

public interface StoreDao {
    StoreDto save(StoreDto dto);
    // Add findById, delete, etc.
}
