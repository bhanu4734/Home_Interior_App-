package com.interiorhub.interiorhub.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VendorDTO {
    public Long vendorId;
    public String shopName;
    public String category;
    public String city;
    public String phone;
    public String whatsapp;
    public String description;
}
