package com.example.bookpartner.service.impl;

import com.example.bookpartner.dao.JobDao;
import com.example.bookpartner.dto.JobDto;
import com.example.bookpartner.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class JobServiceImpl implements JobService {

    @Autowired
    private JobDao dao;

    @Override
    public JobDto saveJob(JobDto dto) {
        return dao.save(dto);
    }
}
