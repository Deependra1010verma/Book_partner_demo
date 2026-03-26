package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.DiscountDao;
import com.example.bookpartner.dto.DiscountDto;
import com.example.bookpartner.model.Discount;
import com.example.bookpartner.repository.DiscountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class DiscountDaoImpl implements DiscountDao {

    @Autowired
    private DiscountRepository repository;

    @Override
    public DiscountDto save(DiscountDto dto) {
        // Basic implementation; mapping omitted for brevity
        return dto;
    }
}
