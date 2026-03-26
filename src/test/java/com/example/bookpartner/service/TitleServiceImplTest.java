package com.example.bookpartner.service;

import com.example.bookpartner.dao.TitleDao;
import com.example.bookpartner.dto.TitleDto;
import com.example.bookpartner.exception.ResourceNotFoundException;
import com.example.bookpartner.service.impl.TitleServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TitleServiceImplTest {

    @Mock
    private TitleDao titleDao;

    @InjectMocks
    private TitleServiceImpl titleService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetTitleById_Found() {
        TitleDto mockDto = new TitleDto();
        mockDto.setTitleId("T001");
        mockDto.setTitle("Book Name");

        when(titleDao.findById("T001")).thenReturn(Optional.of(mockDto));

        TitleDto result = titleService.getTitleById("T001");

        assertNotNull(result);
        assertEquals("T001", result.getTitleId());
        assertEquals("Book Name", result.getTitle());
    }

    @Test
    void testGetTitleById_NotFound_ThrowsException() {
        when(titleDao.findById("X999")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            titleService.getTitleById("X999");
        });
    }

    @Test
    void testSaveTitle() {
        TitleDto dto = new TitleDto();
        dto.setTitleId("T002");
        when(titleDao.save(dto)).thenReturn(dto);

        TitleDto result = titleService.saveTitle(dto);

        assertNotNull(result);
        assertEquals("T002", result.getTitleId());
        verify(titleDao, times(1)).save(dto);
    }
}
