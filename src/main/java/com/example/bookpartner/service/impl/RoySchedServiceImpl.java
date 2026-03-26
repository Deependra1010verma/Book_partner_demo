package com.example.bookpartner.service.impl;

import com.example.bookpartner.dao.RoySchedDao;
import com.example.bookpartner.dto.RoySchedDto;
import com.example.bookpartner.service.RoySchedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RoySchedServiceImpl implements RoySchedService {

    @Autowired
    private RoySchedDao dao;

    @Override
    public RoySchedDto saveRoySched(RoySchedDto dto) {
        return dao.save(dto);
    }
}
