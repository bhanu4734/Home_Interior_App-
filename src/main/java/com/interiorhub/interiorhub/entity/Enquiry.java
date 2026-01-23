package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Enquiry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long enquiryId;

    @ManyToOne
    private User user;

    @ManyToOne
    private Vendor vendor;

    @ManyToOne
    private Design design;

    private String message;
    private String status;
}