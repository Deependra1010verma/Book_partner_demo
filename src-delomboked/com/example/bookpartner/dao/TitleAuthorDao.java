package com.example.bookpartner.dao;

import com.example.bookpartner.dto.TitleAuthorDto;
import java.util.Optional;

public interface TitleAuthorDao {
    TitleAuthorDto save(TitleAuthorDto dto);
    // Add findById, delete, etc.
}
