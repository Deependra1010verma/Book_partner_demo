package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.AuthorDao;
import com.example.bookpartner.dto.AuthorDto;
import com.example.bookpartner.model.Author;
import com.example.bookpartner.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class AuthorDaoImpl implements AuthorDao {

    @Autowired
    private AuthorRepository repository;

    @Override
    public AuthorDto save(AuthorDto dto) {
        // Basic implementation; mapping omitted for brevity
        return dto;
    }
}
