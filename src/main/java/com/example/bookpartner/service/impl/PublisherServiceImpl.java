package com.example.bookpartner.service.impl;

import com.example.bookpartner.dao.PublisherDao;
import com.example.bookpartner.dto.PublisherDto;
import com.example.bookpartner.service.PublisherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PublisherServiceImpl implements PublisherService {

    @Autowired
    private PublisherDao dao;

    @Override
    public PublisherDto savePublisher(PublisherDto dto) {
        return dao.save(dto);
    }
}
