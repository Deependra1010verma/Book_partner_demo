package com.example.bookpartner.dao;

import com.example.bookpartner.dto.JobDto;
import java.util.Optional;

public interface JobDao {
    JobDto save(JobDto dto);
    // Add findById, delete, etc.
}
