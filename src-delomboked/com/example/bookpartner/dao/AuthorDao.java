package com.example.bookpartner.dao;

import com.example.bookpartner.dto.AuthorDto;
import java.util.Optional;

public interface AuthorDao {
    AuthorDto save(AuthorDto dto);
    // Add findById, delete, etc.
}
