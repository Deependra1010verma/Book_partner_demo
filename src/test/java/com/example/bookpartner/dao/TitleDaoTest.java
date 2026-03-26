package com.example.bookpartner.dao;

import com.example.bookpartner.dto.TitleDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TitleDaoTest {

    @Autowired
    private TitleDao titleDao;

    @Test
    void testSaveAndFind() {
        TitleDto dto = new TitleDto("T001", "Sample Title", "Fiction", null, 19.99, 0.0, 10, 0, "notes", LocalDateTime.now());
        TitleDto saved = titleDao.save(dto);
        assertNotNull(saved.getTitleId());
        Optional<TitleDto> fetched = titleDao.findById(saved.getTitleId());
        assertTrue(fetched.isPresent());
        assertEquals("Sample Title", fetched.get().getTitle());
    }
}
