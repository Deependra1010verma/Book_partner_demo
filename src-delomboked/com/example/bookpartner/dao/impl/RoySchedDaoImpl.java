package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.RoySchedDao;
import com.example.bookpartner.dto.RoySchedDto;
import com.example.bookpartner.model.RoySched;
import com.example.bookpartner.repository.RoySchedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class RoySchedDaoImpl implements RoySchedDao {

    @Autowired
    private RoySchedRepository repository;

    @Override
    public RoySchedDto save(RoySchedDto dto) {
        // Basic implementation; mapping omitted for brevity
        return dto;
    }
}
