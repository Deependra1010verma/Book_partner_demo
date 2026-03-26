package com.example.bookpartner.service.impl;

import com.example.bookpartner.dao.TitleAuthorDao;
import com.example.bookpartner.dto.TitleAuthorDto;
import com.example.bookpartner.service.TitleAuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TitleAuthorServiceImpl implements TitleAuthorService {

    @Autowired
    private TitleAuthorDao dao;

    @Override
    public TitleAuthorDto saveTitleAuthor(TitleAuthorDto dto) {
        return dao.save(dto);
    }
}
