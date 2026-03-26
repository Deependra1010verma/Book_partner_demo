package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.PublisherDao;
import com.example.bookpartner.dto.PublisherDto;
import com.example.bookpartner.model.Publisher;
import com.example.bookpartner.repository.PublisherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class PublisherDaoImpl implements PublisherDao {

    @Autowired
    private PublisherRepository repository;

    @Override
    public PublisherDto save(PublisherDto dto) {
        // Basic implementation; mapping omitted for brevity
        return dto;
    }
}
