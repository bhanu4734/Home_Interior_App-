package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {

    List<Enquiry> findByVendorVendorId(Long vendorId);

    List<Enquiry> findByUserUserId(Long userId);
}
