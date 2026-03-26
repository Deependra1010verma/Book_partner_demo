package com.example.bookpartner.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "authors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Author {
    @Id
    @Column(name = "au_id", length = 11)
    private String auId;

    @Column(name = "au_lname", nullable = false, length = 40)
    private String lastName;

    @Column(name = "au_fname", nullable = false, length = 20)
    private String firstName;

    @Column(name = "phone", nullable = false, length = 12)
    private String phone;

    @Column(name = "address", length = 40)
    private String address;

    @Column(name = "city", length = 20)
    private String city;

    @Column(name = "state", length = 2)
    private String state;

    @Column(name = "zip", length = 5)
    private String zip;

    @Column(name = "contract", nullable = false)
    private int contract;
}
