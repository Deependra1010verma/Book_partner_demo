package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.StoreDao;
import com.example.bookpartner.dto.StoreDto;
import com.example.bookpartner.model.Store;
import com.example.bookpartner.repository.StoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class StoreDaoImpl implements StoreDao {

    @Autowired
    private StoreRepository repository;

    @Override
    public StoreDto save(StoreDto dto) {
        // Basic implementation; mapping omitted for brevity
        return dto;
    }
}
