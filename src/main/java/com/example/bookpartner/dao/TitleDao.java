package com.example.bookpartner.dao;

import com.example.bookpartner.dto.TitleDto;

import java.util.Optional;

public interface TitleDao {
    TitleDto save(TitleDto dto);
    Optional<TitleDto> findById(String titleId);
    // Future CRUD operations can be defined here
}
