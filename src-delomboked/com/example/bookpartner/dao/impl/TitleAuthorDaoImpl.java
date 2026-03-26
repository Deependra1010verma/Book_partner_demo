package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.TitleAuthorDao;
import com.example.bookpartner.dto.TitleAuthorDto;
import com.example.bookpartner.model.TitleAuthor;
import com.example.bookpartner.repository.TitleAuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TitleAuthorDaoImpl implements TitleAuthorDao {

    @Autowired
    private TitleAuthorRepository repository;

    @Override
    public TitleAuthorDto save(TitleAuthorDto dto) {
        // Basic implementation; mapping omitted for brevity
        return dto;
    }
}
