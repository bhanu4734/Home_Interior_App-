package com.interiorhub.interiorhub.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnquiryDTO {
    public Long userId;
    public Long vendorId;
    public Long designId;
    public String message;
}