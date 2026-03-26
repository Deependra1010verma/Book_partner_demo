package com.example.bookpartner.dao;

import com.example.bookpartner.dto.PublisherDto;
import java.util.Optional;

public interface PublisherDao {
    PublisherDto save(PublisherDto dto);
    // Add findById, delete, etc.
}
