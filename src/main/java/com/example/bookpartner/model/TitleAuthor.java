package com.example.bookpartner.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "titleauthor")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TitleAuthor {
    @EmbeddedId
    private TitleAuthorId id;

    @ManyToOne
    @MapsId("auId")
    @JoinColumn(name = "au_id")
    private Author author;

    @ManyToOne
    @MapsId("titleId")
    @JoinColumn(name = "title_id")
    private Title title;

    @Column(name = "au_ord")
    private Byte auOrd;

    @Column(name = "royaltyper")
    private Integer royaltyPer;
}
