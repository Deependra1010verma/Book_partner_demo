package com.example.bookpartner.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "roysched")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoySched {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roysched_id")
    private Long id;

    @Column(name = "title_id", length = 10)
    private String titleId;

    @Column(name = "lorange")
    private Integer loRange;

    @Column(name = "hirange")
    private Integer hiRange;

    @Column(name = "royalty")
    private Integer royalty;

    @ManyToOne
    @JoinColumn(name = "title_id", insertable = false, updatable = false)
    private Title title;
}
