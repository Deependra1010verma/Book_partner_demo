package com.example.bookpartner.service.impl;

import com.example.bookpartner.dto.AuthorDto;
import com.example.bookpartner.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bookpartner.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Override
    public AuthorDto saveAuthor(AuthorDto dto) {
        return dto; // Refactored out DAO calls
    }
}
