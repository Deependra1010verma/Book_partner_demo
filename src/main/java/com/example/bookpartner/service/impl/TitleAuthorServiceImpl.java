package com.example.bookpartner.service.impl;

import com.example.bookpartner.dto.TitleAuthorDto;
import com.example.bookpartner.service.TitleAuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bookpartner.repository.TitleAuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TitleAuthorServiceImpl implements TitleAuthorService {

    @Autowired
    private TitleAuthorRepository titleauthorRepository;

    @Override
    public TitleAuthorDto saveTitleAuthor(TitleAuthorDto dto) {
        return dto; // Refactored out DAO calls
    }
}
