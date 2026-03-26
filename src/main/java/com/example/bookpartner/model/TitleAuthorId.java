package com.example.bookpartner.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TitleAuthorId {
    @Column(name = "au_id", length = 11)
    private String auId;

    @Column(name = "title_id", length = 10)
    private String titleId;
}
