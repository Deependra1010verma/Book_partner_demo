package com.example.bookpartner.service.impl;

import com.example.bookpartner.dao.StoreDao;
import com.example.bookpartner.dto.StoreDto;
import com.example.bookpartner.service.StoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class StoreServiceImpl implements StoreService {

    @Autowired
    private StoreDao dao;

    @Override
    public StoreDto saveStore(StoreDto dto) {
        return dao.save(dto);
    }
}
