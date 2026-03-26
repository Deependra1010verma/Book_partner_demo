package com.example.bookpartner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class TitleDto {
    private String titleId;
    private String title;
    private String type;
    private String publisherId; // reference by ID
    private Double price;
    private Double advance;
    private Integer royalty;
    private Integer ytdSales;
    private String notes;
    private java.time.LocalDateTime pubdate;

    public TitleDto() {}

    public TitleDto(String titleId, String title, String type, String publisherId, Double price, Double advance, Integer royalty, Integer ytdSales, String notes, java.time.LocalDateTime pubdate) {
        this.titleId = titleId;
        this.title = title;
        this.type = type;
        this.publisherId = publisherId;
        this.price = price;
        this.advance = advance;
        this.royalty = royalty;
        this.ytdSales = ytdSales;
        this.notes = notes;
        this.pubdate = pubdate;
    }
}
