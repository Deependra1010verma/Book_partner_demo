package com.example.bookpartner.service.impl;

import com.example.bookpartner.dto.RoySchedDto;
import com.example.bookpartner.service.RoySchedService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bookpartner.repository.RoySchedRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RoySchedServiceImpl implements RoySchedService {

    @Autowired
    private RoySchedRepository royschedRepository;

    @Override
    public RoySchedDto saveRoySched(RoySchedDto dto) {
        return dto; // Refactored out DAO calls
    }
}
