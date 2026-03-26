package com.example.bookpartner.service.impl;

import com.example.bookpartner.dto.SaleDto;
import com.example.bookpartner.service.SaleService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bookpartner.repository.SaleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SaleServiceImpl implements SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Override
    public SaleDto saveSale(SaleDto dto) {
        return dto; // Refactored out DAO calls
    }
}
