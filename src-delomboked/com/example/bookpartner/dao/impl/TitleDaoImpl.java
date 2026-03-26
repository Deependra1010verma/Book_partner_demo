package com.example.bookpartner.dao.impl;

import com.example.bookpartner.dao.TitleDao;
import com.example.bookpartner.dto.TitleDto;
import com.example.bookpartner.model.Title;
import com.example.bookpartner.repository.TitleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class TitleDaoImpl implements TitleDao {

    @Autowired
    private TitleRepository titleRepository;

    @Override
    public TitleDto save(TitleDto dto) {
        Title entity = toEntity(dto);
        Title saved = titleRepository.save(entity);
        return toDto(saved);
    }

    @Override
    public Optional<TitleDto> findById(String titleId) {
        return titleRepository.findById(titleId).map(this::toDto);
    }

    private Title toEntity(TitleDto dto) {
        Title t = new Title();
        t.setTitleId(dto.getTitleId());
        t.setTitle(dto.getTitle());
        t.setType(dto.getType());
        t.setPrice(dto.getPrice());
        t.setAdvance(dto.getAdvance());
        t.setRoyalty(dto.getRoyalty());
        t.setYtdSales(dto.getYtdSales());
        t.setNotes(dto.getNotes());
        t.setPubdate(dto.getPubdate());
        return t;
    }

    private TitleDto toDto(Title entity) {
        TitleDto dto = new TitleDto();
        dto.setTitleId(entity.getTitleId());
        dto.setTitle(entity.getTitle());
        dto.setType(entity.getType());
        if (entity.getPublisher() != null) {
            dto.setPublisherId(entity.getPublisher().getPubId());
        }
        dto.setPrice(entity.getPrice());
        dto.setAdvance(entity.getAdvance());
        dto.setRoyalty(entity.getRoyalty());
        dto.setYtdSales(entity.getYtdSales());
        dto.setNotes(entity.getNotes());
        dto.setPubdate(entity.getPubdate());
        return dto;
    }
}
