package com.example.bookpartner.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_id")
    private Integer jobId;

    @Column(name = "job_desc", nullable = false, length = 50)
    private String description;

    @Column(name = "min_lvl", nullable = false)
    private Integer minLevel;

    @Column(name = "max_lvl", nullable = false)
    private Integer maxLevel;
}
