package com.example.bookpartner.service.impl;

import com.example.bookpartner.dao.SaleDao;
import com.example.bookpartner.dto.SaleDto;
import com.example.bookpartner.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SaleServiceImpl implements SaleService {

    @Autowired
    private SaleDao dao;

    @Override
    public SaleDto saveSale(SaleDto dto) {
        return dao.save(dto);
    }
}
