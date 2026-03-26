package com.example.bookpartner.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StoreDto {
    private String storId;
    private String name;
    private String address;
    private String city;
    private String state;
    private String zip;
}
