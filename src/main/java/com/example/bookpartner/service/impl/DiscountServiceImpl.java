package com.example.bookpartner.service.impl;

import com.example.bookpartner.dto.DiscountDto;
import com.example.bookpartner.service.DiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bookpartner.repository.DiscountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DiscountServiceImpl implements DiscountService {

    @Autowired
    private DiscountRepository discountRepository;

    @Override
    public DiscountDto saveDiscount(DiscountDto dto) {
        return dto; // Refactored out DAO calls
    }
}
