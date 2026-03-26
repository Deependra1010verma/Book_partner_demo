package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.JobDao;
import com.example.bookpartner.dto.JobDto;
import com.example.bookpartner.model.Job;
import com.example.bookpartner.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class JobDaoImpl implements JobDao {

    @Autowired
    private JobRepository repository;

    @Override
    public JobDto save(JobDto dto) {
        // Basic implementation; mapping omitted for brevity
        return dto;
    }
}
