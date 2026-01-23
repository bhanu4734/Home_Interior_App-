package com.interiorhub.interiorhub.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Design {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long designId;

    private String title;
    private String bhkType;
    private String roomType;
    private String style;
    private Double budgetMin;
    private Double budgetMax;

    @Column(length = 1000)
    private String description;
}