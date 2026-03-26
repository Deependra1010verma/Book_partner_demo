package com.example.bookpartner.service.impl;

import com.example.bookpartner.dao.TitleDao;
import com.example.bookpartner.dto.TitleDto;
import com.example.bookpartner.exception.ResourceNotFoundException;
import com.example.bookpartner.service.TitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TitleServiceImpl implements TitleService {

    @Autowired
    private TitleDao titleDao;

    @Override
    public TitleDto getTitleById(String titleId) {
        return titleDao.findById(titleId)
                .orElseThrow(() -> new ResourceNotFoundException("Title not found with id: " + titleId));
    }

    @Override
    public TitleDto saveTitle(TitleDto titleDto) {
        return titleDao.save(titleDto);
    }
}
