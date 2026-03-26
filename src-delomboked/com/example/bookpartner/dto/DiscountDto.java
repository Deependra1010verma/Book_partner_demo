package com.example.bookpartner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiscountDto {
    private String discountType;
    private String storeId;
    private Short lowQty;
    private Short highQty;
    private String storeId;
}
