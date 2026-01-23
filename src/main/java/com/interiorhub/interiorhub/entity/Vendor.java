package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vendor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vendorId;

    private String shopName;
    private String category;
    private String city;
    private String phone;
    private String whatsapp;
    private Double rating;

    @Column(length = 1000)
    private String description;
}