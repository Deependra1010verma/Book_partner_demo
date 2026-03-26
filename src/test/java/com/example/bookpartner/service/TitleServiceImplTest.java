package com.example.bookpartner.service;

import com.example.bookpartner.repository.TitleRepository;
import com.example.bookpartner.model.Title;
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
    private TitleRepository titleRepository;

    @InjectMocks
    private TitleServiceImpl titleService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetTitleById_Found() {
        Title mockTitle = new Title();
        mockTitle.setTitleId("T001");
        mockTitle.setTitle("Book Name");

        when(titleRepository.findById("T001")).thenReturn(Optional.of(mockTitle));

        TitleDto result = titleService.getTitleById("T001");

        assertNotNull(result);
        assertEquals("T001", result.getTitleId());
        assertEquals("Book Name", result.getTitle());
    }

    @Test
    void testGetTitleById_NotFound_ThrowsException() {
        when(titleRepository.findById("X999")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            titleService.getTitleById("X999");
        });
    }

    @Test
    void testSaveTitle() {
        TitleDto dto = new TitleDto();
        dto.setTitleId("T002");
        dto.setTitle("Test Title");
        
        Title mockEntity = new Title();
        mockEntity.setTitleId("T002");
        mockEntity.setTitle("Test Title");

        when(titleRepository.save(any(Title.class))).thenReturn(mockEntity);

        TitleDto result = titleService.saveTitle(dto);

        assertNotNull(result);
        assertEquals("T002", result.getTitleId());
        verify(titleRepository, times(1)).save(any(Title.class));
    }
}
