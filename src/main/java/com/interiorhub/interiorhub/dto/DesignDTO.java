package com.interiorhub.interiorhub.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DesignDTO {
    public Long designId;
    public String title;
    public String bhkType;
    public String roomType;
    public String style;
    public Double budgetMin;
    public Double budgetMax;
    public String description;
}