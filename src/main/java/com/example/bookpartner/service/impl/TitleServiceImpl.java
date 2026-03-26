package com.example.bookpartner.service.impl;

import com.example.bookpartner.dto.TitleDto;
import com.example.bookpartner.exception.ResourceNotFoundException;
import com.example.bookpartner.service.TitleService;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.bookpartner.repository.TitleRepository;
import com.example.bookpartner.model.Title;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TitleServiceImpl implements TitleService {

    @Autowired
    private TitleRepository titleRepository;

    @Override
    public TitleDto getTitleById(String titleId) {
        Title title = titleRepository.findById(titleId)
                .orElseThrow(() -> new ResourceNotFoundException("Title not found with id: " + titleId));
        TitleDto dto = new TitleDto();
        dto.setTitleId(title.getTitleId());
        dto.setTitle(title.getTitle());
        dto.setType(title.getType());
        return dto;
    }

    @Override
    public TitleDto saveTitle(TitleDto titleDto) {
        Title title = new Title();
        title.setTitleId(titleDto.getTitleId());
        title.setTitle(titleDto.getTitle());
        title.setType(titleDto.getType());
        titleRepository.save(title);
        return titleDto;
    }
}
