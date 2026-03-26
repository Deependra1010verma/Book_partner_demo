package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.SaleDao;
import com.example.bookpartner.dto.SaleDto;
import com.example.bookpartner.model.Sale;
import com.example.bookpartner.repository.SaleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class SaleDaoImpl implements SaleDao {

    @Autowired
    private SaleRepository repository;

    @Override
    public SaleDto save(SaleDto dto) {
        // Basic implementation; mapping omitted for brevity
        return dto;
    }
}
