package com.example.bookpartner.service.impl;

import com.example.bookpartner.dto.JobDto;
import com.example.bookpartner.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bookpartner.repository.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Override
    public JobDto saveJob(JobDto dto) {
        return dto; // Refactored out DAO calls
    }
}
