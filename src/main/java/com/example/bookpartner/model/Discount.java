package com.example.bookpartner.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "discounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Discount {
    @Id
    @Column(name = "discounttype", length = 40)
    private String discountType;

    @Column(name = "stor_id", length = 4)
    private String storeId;

    @Column(name = "lowqty")
    private Short lowQty;

    @Column(name = "highqty")
    private Short highQty;

    @Column(name = "discount", precision = 4, scale = 2, nullable = false)
    private java.math.BigDecimal discount;

    // Optional relationship to Store
    // @ManyToOne
    // @JoinColumn(name = "stor_id", insertable = false, updatable = false)
    // private Store store;
}
