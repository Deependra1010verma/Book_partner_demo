package com.example.bookpartner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoySchedDto {
    private Long id;
    private String titleId;
    private Integer loRange;
    private Integer hiRange;
    private Integer royalty;
    private String titleId;
}
