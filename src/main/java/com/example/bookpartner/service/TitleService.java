package com.example.bookpartner.service;

import com.example.bookpartner.dto.TitleDto;

public interface TitleService {
    TitleDto getTitleById(String titleId);
    TitleDto saveTitle(TitleDto titleDto);
}
