package com.example.bookpartner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TitleAuthorDto {
    private TitleAuthorId id;
    private String authorId;
    private String titleId;
    private Byte auOrd;
    private Integer royaltyPer;
}
