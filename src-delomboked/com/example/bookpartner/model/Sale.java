package com.example.bookpartner.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sales")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // surrogate key for JPA

    @Column(name = "stor_id", length = 4, nullable = false)
    private String storId;

    @Column(name = "ord_num", length = 20, nullable = false)
    private String orderNumber;

    @Column(name = "ord_date", nullable = false)
    private java.time.LocalDateTime orderDate;

    @Column(name = "qty", nullable = false)
    private Short qty;

    @Column(name = "payterms", length = 12, nullable = false)
    private String payTerms;

    @Column(name = "title_id", length = 10, nullable = false)
    private String titleId;

    // Relationships (optional for now)
    @ManyToOne
    @JoinColumn(name = "stor_id", insertable = false, updatable = false)
    private Store store;

    @ManyToOne
    @JoinColumn(name = "title_id", insertable = false, updatable = false)
    private Title title;
}
